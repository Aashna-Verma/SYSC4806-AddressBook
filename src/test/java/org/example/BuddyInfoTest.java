package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BuddyInfoTest {
    private BuddyInfo bud1;
    private BuddyInfo bud2;

    @BeforeEach
    public void setUp() throws Exception {
        bud1 = new BuddyInfo("Homer", "41", "32 Bank st.");
        bud2 = new BuddyInfo();
    }

    @AfterEach
    public void tearDown() throws Exception {
        bud1 = null;
        bud2 = null;
    }

    @Test
    public void getName() {
        assertEquals("Homer", bud1.getName());
        assertEquals("Bob", bud2.getName());
    }

    @Test
    public void getNumber() {
        assertEquals("41", bud1.getNumber());
        assertEquals("65", bud2.getNumber());

    }

    @Test
    public void getAddress() {
        assertEquals("32 Bank st.", bud1.getAddress());
        assertEquals("2 Fitz rd.", bud2.getAddress());
    }

    @Test
    public void testToString() {
        String s1 = "BuddyInfo{name=\'Homer\', number=\'41\', address=\'32 Bank st.\'}";
        String s2 = "BuddyInfo{name=\'Bob\', number=\'65\', address=\'2 Fitz rd.\'}";

        assertEquals(s1, bud1.toString());
        assertEquals(s2, bud2.toString());
    }
}