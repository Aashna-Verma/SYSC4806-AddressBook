package org.example;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

public interface AddressBookRepository extends CrudRepository<AddressBook,Long> {

}
