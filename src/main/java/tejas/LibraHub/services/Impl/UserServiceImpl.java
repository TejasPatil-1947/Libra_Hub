package tejas.LibraHub.services.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tejas.LibraHub.entities.User;
import tejas.LibraHub.repositories.UserRepository;
import tejas.LibraHub.services.UserService;

@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepository userRepository;


    @Override
    public User updateUser(User user,Long id) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("user not found with id: " + id));
        existingUser.setFullName(user.getFullName());
        existingUser.setPassword(user.getPassword());
        existingUser.setEmail(user.getEmail());
        return userRepository.save(existingUser);
    }

    @Override
    public User findByUserId(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("user not found with id: " + id));
    }

    @Override
    public User findByName(String username) {
        return userRepository.findByEmail(username);
    }
}
