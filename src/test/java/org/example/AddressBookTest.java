package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddressBookTest {
    private AddressBook addressBook;
    private BuddyInfo bud1;
    private BuddyInfo bud2;

    @BeforeEach
    public void setUp() {
        addressBook = new AddressBook();
        bud1 = new BuddyInfo("Homer", "41", "32 Bank st.");
        bud2 = new BuddyInfo();
    }

    @AfterEach
    public void tearDown() {
        addressBook = null;
        bud1 = null;
        bud2 = null;
    }

    @Test
    public void addAddress() {
        assertEquals(0, addressBook.getNumberOfAddresses());

        addressBook.addAddress(bud1);
        assertEquals(1, addressBook.getNumberOfAddresses());

        addressBook.addAddress(bud2);
        assertEquals(2, addressBook.getNumberOfAddresses());
    }

    @Test
    public void removeAddress() {
        addressBook.addAddress(bud1);
        addressBook.addAddress(bud2);

        assertEquals(2, addressBook.getNumberOfAddresses());

        addressBook.removeAddress(bud1);
        assertEquals(1, addressBook.getNumberOfAddresses());

        addressBook.removeAddress(bud2);
        assertEquals(0, addressBook.getNumberOfAddresses());
    }

    @Test
    public void testToString() {
        addressBook.addAddress(bud1);
        addressBook.addAddress(bud2);

        String s = "AddressBook Contains\n" + bud1.toString() + "\n" + bud2.toString();

        assertEquals(s, addressBook.toString());
    }
}
