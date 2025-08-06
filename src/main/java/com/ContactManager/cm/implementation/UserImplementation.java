package com.ContactManager.cm.implementation;

import com.ContactManager.cm.entities.Providers;
import com.ContactManager.cm.entities.User;
import com.ContactManager.cm.helpers.ResourceNotFound;
import com.ContactManager.cm.repository.UserRepositories;
import com.ContactManager.cm.services.Userservices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserImplementation implements Userservices {

    @Autowired
    UserRepositories userRepositories;

    @Override
    public User findByUsername(String name) {
        return userRepositories.findByUsername(name).orElseThrow(()->new ResourceNotFound("user not found"));
    }

    @Override
    public User findByEmail(String name) {
        return userRepositories.findByEmail(name).orElseThrow(()->new ResourceNotFound("User not found"));
    }

    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    @Override
    public User saveUser(User user) {

        user.setId(UUID.randomUUID().toString());
        user.setProfilePic("https://www.google.com/url?sa=i&url=https%3A%2F%2Fpixabay.com%2Fvectors%2Fblank-profile-picture-mystery-man-973460%2F&psig=AOvVaw21DYft-QMd5MlWhiz-gFsA&ust=1753340689050000&source=images&cd=vfe&opi=89978449&ved=0CBIQjRxqFwoTCIjd6pi10o4DFQAAAAAdAAAAABAE");
        user.setPassword(encoder.encode(user.getPassword()));

        User save = userRepositories.save(user);
        user.setEnabled(true);
        return save;
    }

    @Override
    public User getUserById(String id) {
        return userRepositories.findById(id).orElseThrow(()->new ResourceNotFound("user not found"));


    }

    @Override
    public User updateUser(User user) {
        User user2 = userRepositories.findById(user.getId()).orElseThrow(() -> new ResourceNotFound("user not found"));
        user2.setAbout(user.getAbout());
        user2.setContacts(user.getContacts());
        user2.setEmail(user.getEmail());
        user2.setPassword(user.getPassword());
        user2.setUsername(user.getUsername());
        user2.setPhoneNumber(user.getPhoneNumber());
        user2.setProvider(Providers.SELF);
        user2.setProfilePic(user.getProfilePic());

        user2.setEmailVerified(user.isEmailVerified());
        user2.setPhonenumberVerified(user.isPhonenumberVerified());
        user2.setProvider(user.getProvider());

        userRepositories.save(user2);

        return user2;
    }

    @Override
    public boolean isUserExists(String id) {
        User byId = userRepositories.findById(id).orElseThrow(()-> new ResourceNotFound("user not found"));
        return true;
    }

    @Override
    public void deleteUser(String id) {
        userRepositories.findById(id).orElseThrow(()->new ResourceNotFound("user not found"));
        userRepositories.deleteById(id);

    }

    @Override
    public boolean isUserExistsByEnail(String email) {
        User byEmail = userRepositories.findByEmail(email).orElseThrow(()-> new ResourceNotFound("user not found"));

        return true;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepositories.findAll();
    }
}
