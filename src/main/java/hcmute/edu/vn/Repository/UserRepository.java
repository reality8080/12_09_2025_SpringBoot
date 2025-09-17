package hcmute.edu.vn.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hcmute.edu.vn.Entity.User;
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
//	    List<User> findAllUsers();

	    Optional<User> findByEmail(String email);

	    Optional<User> findByUserName(String userName);

	    List<User> findByRoleid(int roleid);

	    List<User> findByCreatedDateAfter(Date date);

	    Optional<User> findByResetToken(String resetToken);
}
