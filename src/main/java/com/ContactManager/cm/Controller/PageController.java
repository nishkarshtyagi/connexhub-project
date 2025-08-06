package com.ContactManager.cm.Controller;

import com.ContactManager.cm.FormObject.UserForm;
import com.ContactManager.cm.entities.User;
import com.ContactManager.cm.implementation.UserImplementation;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class PageController {
@Autowired
private UserImplementation userImplementation;

    @RequestMapping("/")
    public String root()
    {
        return "home";
    }
    @RequestMapping("/public/home")
    public String home()
    {

        return "home";
    }
    @RequestMapping("/public/about")
    public String about()
    {
        return "about";
    }
    @RequestMapping("/public/services")
    public String services()
    {

        return "services";
    }
    @RequestMapping("/public/contact")
    public String contact()
    {
        return "contact";
    }

    @RequestMapping("/public/login")
    public String login()
    {
        return "login";
    }

    @RequestMapping("/public/signup")
    public String signup(Model model)
    {
        UserForm userForm=new UserForm();
        model.addAttribute(userForm);
        return "signup";
    }

    @RequestMapping(value = "/public/do-register",method = RequestMethod.POST)
    public String doRegister(@Valid @ModelAttribute UserForm userForm, BindingResult bindingResult, HttpSession session,Model model)
    {

        if(bindingResult.hasErrors())
        {
            return "signup";
        }
        //save
        User userobject=new User();

        userobject.setUsername(userForm.getName());
        userobject.setEmail(userForm.getEmail());
        userobject.setPhoneNumber(userForm.getPhoneNumber());
        userobject.setPassword(userForm.getPassword());
        userobject.setAbout(userForm.getAbout());

        userImplementation.saveUser(userobject);

        session.setAttribute("meaasage","Registration successful");

        return "redirect:signup";
    }
}
