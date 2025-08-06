package com.ContactManager.cm.services;

import com.ContactManager.cm.entities.Contact;

import java.util.List;

public interface ContactServices {
    Contact save(Contact contact);

    Contact update(Contact contact);

    List<Contact> getAll();

    Contact getById(String id);

    void delete(String id);

    List<Contact> search(String name,String email,String phonenumber);


}
