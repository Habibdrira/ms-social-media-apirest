package tn.iteam.service;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import tn.iteam.exceptions.UserNotFoundException;
import tn.iteam.models.UserDetails;

import java.util.List;


public interface UserService {

    public List<UserDetails> retriveAllusers() throws UserNotFoundException;
    public  UserDetails retrieveOneUser(@PathVariable Integer id );
    public UserDetails createUser (@RequestBody UserDetails user);
}
