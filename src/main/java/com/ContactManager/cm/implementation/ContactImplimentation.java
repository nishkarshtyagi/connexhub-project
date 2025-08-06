package com.ContactManager.cm.implementation;

import com.ContactManager.cm.entities.Contact;
import com.ContactManager.cm.repository.ContactRepositories;
import com.ContactManager.cm.services.ContactServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ContactImplimentation implements ContactServices {

    @Autowired
    ContactRepositories contactRepositories;

    @Override
    public Contact save(Contact contact) {
        String id= UUID.randomUUID().toString();
        contact.setId(id);
        return contactRepositories.save(contact);
    }

    @Override
    public Contact update(Contact contact) {
        Contact oldcontact=contactRepositories.findById(contact.getId()).orElseThrow(()->new UsernameNotFoundException("user not found"));
        oldcontact.setName(contact.getName());
        oldcontact.setEmail(contact.getEmail());
        oldcontact.setPhoneNumber(contact.getPhoneNumber());
        oldcontact.setAddress(contact.getAddress());
        oldcontact.setDescription(contact.getDescription());
        oldcontact.setSociallink(contact.getSociallink());
        oldcontact.setLinkedin(contact.getLinkedin());
        oldcontact.setFavourite(contact.isFavourite());


        contactRepositories.save(oldcontact);

        return oldcontact;
    }

    @Override
    public List<Contact> getAll() {
        return List.of();
    }

    @Override
    public Contact getById(String id) {
      return contactRepositories.findById(id).orElseThrow(()-> new UsernameNotFoundException("user not found"));
    }

    @Override
    public void delete(String id) {
        contactRepositories.delete(contactRepositories.findById(id).orElseThrow(()->new UsernameNotFoundException("user not found")));
    }

    @Override
    public List<Contact> search(String name, String email, String phonenumber) {
        return List.of();
    }
}
