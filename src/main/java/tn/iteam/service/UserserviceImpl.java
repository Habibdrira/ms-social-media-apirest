package tn.iteam.service;

import ch.qos.logback.core.joran.conditional.ElseAction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import tn.iteam.exceptions.UserNotFoundException;
import tn.iteam.models.UserDetails;
import tn.iteam.repos.UserRepository;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;

@Service
@Primary
public class UserserviceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDetails> retriveAllusers() throws UserNotFoundException {
        List<UserDetails> userDetails = userRepository.findAll();


        if(!userDetails.isEmpty())
        {
            throw new UserNotFoundException(" no user in databas ! ") ;

        }
        return  userDetails;
    }

    @Override
    public UserDetails retrieveOneUser(Integer id) {

        UserDetails user = userRepository.findById(id).orElse(null);
        if (user == null) {
            throw new UserNotFoundException(" user  with id " + id + " not found");
        }

        return user ;
    }


    @Override
    public UserDetails createUser(UserDetails user) {
        return null;
    }
}
