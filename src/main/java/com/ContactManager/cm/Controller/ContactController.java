package com.ContactManager.cm.Controller;

import com.ContactManager.cm.FormObject.ContactForm;
import com.ContactManager.cm.entities.Contact;
import com.ContactManager.cm.entities.User;
import com.ContactManager.cm.helpers.getEmailOfLoggedInUser;
import com.ContactManager.cm.implementation.ContactImplimentation;
import com.ContactManager.cm.services.Userservices;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping(value = "/user/contact")
public class ContactController {

    @Autowired
    Userservices userservices;
    @Autowired
    ContactImplimentation contactImplimentation;

    @Autowired
    getEmailOfLoggedInUser loggedin;
    //add contact page
    @RequestMapping(value = "/add")
    public String addContact(Model model)
    {
        ContactForm contactform=new ContactForm();
        contactform.setFavourite(true);
        model.addAttribute("contactform",contactform);
        return "user/addcontact";
    }

    @RequestMapping(value = "/save",method = RequestMethod.POST)
    public String saveContact(@Valid @ModelAttribute ContactForm contactForm, BindingResult bindingResult, HttpSession session, Authentication authentication,Model model)
    {
        String email = loggedin.getEmail(authentication);

        User byEmail = userservices.findByEmail(email);
        if(bindingResult.hasErrors())
        {
            return "user/contact/add";
        }
        Contact contact=new Contact();
        contact.setName(contactForm.getName());
        contact.setEmail(contactForm.getEmail());
        contact.setPhoneNumber(contactForm.getPhoneNumber());
        contact.setAddress(contactForm.getAddress());
        contact.setDescription(contactForm.getDescription());
        contact.setSociallink(contactForm.getSociallink());
        contact.setLinkedin(contactForm.getLinkedin());
//        contact.setProfilePic(contactForm.getProfileimage());
        contact.setFavourite(contactForm.isFavourite());

        contact.setUser(byEmail);

        contactImplimentation.save(contact);
        return "redirect:/user/contact/add";

    }
}
