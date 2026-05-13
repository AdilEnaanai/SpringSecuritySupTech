package sup.tech.springsecuritysuptech.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sup.tech.springsecuritysuptech.model.User;

public interface UserRepository extends JpaRepository<User,String> {
}
