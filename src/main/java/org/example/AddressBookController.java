package org.example;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/address-book")
public class AddressBookController {
    private final AddressBookRepository repo;
    private final BuddyInfoRepository buddyRepo;

    public AddressBookController(AddressBookRepository repo, BuddyInfoRepository buddyRepo) {
        this.repo = repo;
        this.buddyRepo = buddyRepo;
    }

    @GetMapping
    public Iterable<AddressBook> findAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressBook> one(@PathVariable long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public AddressBook create(@RequestBody AddressBook a) {
        return repo.save(a);
    }

    @PostMapping("/{id}/buddies/{buddyId}")
    public ResponseEntity<AddressBook> addBuddyToAddressBook(@PathVariable Long id, @PathVariable Long buddyId) {
        Optional<AddressBook> bookOpt = repo.findById(id);
        Optional<BuddyInfo> buddyOpt = buddyRepo.findById(buddyId);

        if (bookOpt.isPresent() && buddyOpt.isPresent()) {
            AddressBook book = bookOpt.get();
            book.addAddress(buddyOpt.get());
            repo.save(book);
            return ResponseEntity.ok(book);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
