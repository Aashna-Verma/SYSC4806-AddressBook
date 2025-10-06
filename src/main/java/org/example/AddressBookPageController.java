package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/view/address-book")
public class AddressBookPageController {

    private final AddressBookRepository addressBookRepo;

    public AddressBookPageController(AddressBookRepository addressBookRepo) {
        this.addressBookRepo = addressBookRepo;
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model) {
        var book = addressBookRepo.findById(id).orElse(null);
        if (book == null) return "not-found"; // simple 404 page
        model.addAttribute("book", book);
        model.addAttribute("buddies", book.getAddresses());
        return "addressbook";
    }
}
