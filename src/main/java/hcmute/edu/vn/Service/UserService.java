package hcmute.edu.vn.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import hcmute.edu.vn.Entity.User;

public interface UserService {
	User createUser(User user);
    User updateUser(User user);
    void deleteUserById(int userId);
    Optional<User> findById(int userId);
    List<User> findAll();
    
    Optional<User> findByEmail(String email);
    Optional<User> findByUserName(String userName);
    List<User> findByRoleId(int roleId);
    List<User> findByCreatedDateAfter(Date date);
    Optional<User> findByResetToken(String resetToken);
}
