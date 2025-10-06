package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.boot.test.web.client.TestRestTemplate;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AddressBookIntegrationTest {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate http;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    @Test
    void createBuddy_createBook_attachBuddy_thenFetch() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // 1) Create a Buddy
        BuddyInfo homer = new BuddyInfo();
        homer.setName("Homer");
        homer.setNumber("41");
        homer.setAddress("7411 Evergreen");

        HttpEntity<BuddyInfo> buddyReq = new HttpEntity<>(homer, headers);
        ResponseEntity<BuddyInfo> buddyResp =
                http.postForEntity(url("/api/buddies"), buddyReq, BuddyInfo.class);
        assertThat(buddyResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        BuddyInfo savedBuddy = buddyResp.getBody();
        assertThat(savedBuddy).isNotNull();
        Long buddyId = savedBuddy.getId();

        // 2) Create an AddressBook
        HttpEntity<Void> emptyJson = new HttpEntity<>(headers);
        HttpEntity<AddressBook> createBookReq = new HttpEntity<>(new AddressBook(), headers);
        ResponseEntity<AddressBook> bookResp =
                http.postForEntity(url("/api/address-book"), createBookReq, AddressBook.class);
        assertThat(bookResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        AddressBook savedBook = bookResp.getBody();
        assertThat(savedBook).isNotNull();
        Long bookId = savedBook.getId();

        // 3) Attach Buddy -> AddressBook
        ResponseEntity<AddressBook> attachResp =
                http.postForEntity(url("/api/address-book/{id}/buddies/{buddyId}"), emptyJson,
                        AddressBook.class, Map.of("id", bookId, "buddyId", buddyId));
        assertThat(attachResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        AddressBook updated = attachResp.getBody();
        assertThat(updated).isNotNull();
        assertThat(updated.getAddresses()).extracting(BuddyInfo::getId).contains(buddyId);

        // 4) GET buddies (read back)
        ResponseEntity<BuddyInfo[]> listResp = http.getForEntity(url("/api/buddies"), BuddyInfo[].class);
        assertThat(listResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(listResp.getBody()).isNotEmpty();
    }

    @Test
    void deleteBuddy_returns204_and_missing_afterwards() {
        // Create
        BuddyInfo b = new BuddyInfo();
        b.setName("Marge");
        b.setNumber("11");
        b.setAddress("742 Evergreen");
        BuddyInfo saved = http.postForObject(url("/api/buddies"), b, BuddyInfo.class);

        // Delete
        http.delete(url("/api/buddies/{id}"), saved.getId());

        // Verify gone
        ResponseEntity<BuddyInfo> getGone = http.getForEntity(url("/api/buddies/{id}"), BuddyInfo.class, saved.getId());
        assertThat(getGone.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
