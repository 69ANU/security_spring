package restful_web_services.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import restful_web_services.user; // import your User entity

public interface UserRepository extends JpaRepository<user, Integer> {

}