package com.ContactManager.cm.repository;

import com.ContactManager.cm.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepositories extends JpaRepository<Contact,String> {

}
