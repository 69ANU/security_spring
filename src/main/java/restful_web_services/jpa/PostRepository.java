package restful_web_services.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import restful_web_services.Post;

public interface PostRepository extends JpaRepository<Post, Integer> {

}