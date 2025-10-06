package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

//    @Bean
//    public CommandLineRunner demo(AddressBookRepository addressBookRepository, BuddyInfoRepository buddyInfoRepository) {
//        return (args) -> {
//            AddressBook addressBook = new AddressBook();
//
//            BuddyInfo bud1 = new BuddyInfo("Homer", "41", "32 Bank st.");
//            BuddyInfo bud2 = new BuddyInfo();
//
//            addressBook.addAddress(bud1);
//            addressBook.addAddress(bud2);
//
//            addressBookRepository.save(addressBook);
//
//            log.info("All Buddies:");
//            log.info("-------------------------------");
//            buddyInfoRepository.findAll().forEach(b -> log.info(b.toString()));
//
//            log.info("All AddressBooks:");
//            log.info("-------------------------------");
//            addressBookRepository.findAll().forEach(b -> log.info(b.toString()));
//        };
//    }
}