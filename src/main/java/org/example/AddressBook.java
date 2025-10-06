package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class AddressBook {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;

    @OneToMany(mappedBy = "addressBook", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<BuddyInfo> addresses = new ArrayList<>();

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void addAddress(BuddyInfo info){
        if (info != null) {
            addresses.add(info);
            info.setAddressBook(this);
        }
    }

    public void removeAddress(BuddyInfo info){
        addresses.remove(info);
    }

    @Transient
    public int getNumberOfAddresses(){
        return addresses.size();
    }

    public List<BuddyInfo> getAddresses(){
        return addresses;
    }

    public void setAddresses(List<BuddyInfo> addresses) { this.addresses = addresses; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("AddressBook Contains\n");
        for (int i = 0; i < addresses.size(); i++) {
            sb.append(addresses.get(i).toString());
            if (i < addresses.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        BuddyInfo bud1 = new BuddyInfo("Homer", "41", "32 Bank st.");
        BuddyInfo bud2 = new BuddyInfo();

        AddressBook addressBook = new AddressBook();
        addressBook.addAddress(bud1);
        addressBook.addAddress(bud2);

        System.out.println(addressBook);
    }

}
