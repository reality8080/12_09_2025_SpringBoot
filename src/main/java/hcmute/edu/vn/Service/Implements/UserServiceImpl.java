package hcmute.edu.vn.Service.Implements;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hcmute.edu.vn.Entity.User;
import hcmute.edu.vn.Repository.UserRepository;
import hcmute.edu.vn.Service.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;

	@Override
	public User createUser(User user) {
		// TODO Auto-generated method stub
		return userRepository.save(user);
	}

	@Override
	public User updateUser(User user) {
		// TODO Auto-generated method stub
		try {
			Optional<User> existingUserOpt = userRepository.findById(user.getId());
			if(existingUserOpt.isPresent()) {
				User existingUser = existingUserOpt.get();
				existingUser.setUserName((user.getUserName()));
				existingUser.setEmail(user.getEmail());
				existingUser.setPhone(user.getPhone());
				existingUser.setPassword(user.getPassword());
				existingUser.setFullName(user.getFullName());
				return userRepository.save(existingUser);
			}
		} catch (Exception e) {
			// TODO: handle exception
			throw new RuntimeException("User not found with id " + user.getId());
		}
		return null;
	}

	@Override
	public void deleteUserById(int userId) {
		// TODO Auto-generated method stub
		userRepository.deleteById(userId);
	}

	@Override
	public Optional<User> findById(int userId) {
		// TODO Auto-generated method stub
		return userRepository.findById(userId);
	}

	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	@Override
	public Optional<User> findByEmail(String email) {
		// TODO Auto-generated method stub
		return userRepository.findByEmail(email);
	}

	@Override
	public Optional<User> findByUserName(String userName) {
		// TODO Auto-generated method stub
		return userRepository.findByUserName(userName);
	}

	@Override
	public List<User> findByRoleId(int roleId) {
		// TODO Auto-generated method stub
		return userRepository.findByRoleid(roleId);
	}

	@Override
	public List<User> findByCreatedDateAfter(Date date) {
		// TODO Auto-generated method stub
		return userRepository.findByCreatedDateAfter(date);
	}

	@Override
	public Optional<User> findByResetToken(String resetToken) {
		// TODO Auto-generated method stub
		return userRepository.findByResetToken(resetToken);
	}
}
