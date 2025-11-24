package tejas.LibraHub.services;

import tejas.LibraHub.entities.User;

public interface UserService {

    User updateUser(User user,Long id);

    User findByUserId(Long id);

    User findByName(String username);
}
