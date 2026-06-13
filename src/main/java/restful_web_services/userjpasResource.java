package restful_web_services;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;
import restful_web_services.jpa.PostRepository;
import restful_web_services.jpa.UserRepository;


	

	@RestController
	public class userjpasResource {

		 @Autowired
		private userDaoservice service;
		 @Autowired
		private UserRepository Userrepository;

		private PostRepository postRepository;

        
		public  userjpasResource(userDaoservice service,  UserRepository Userrepository, PostRepository postRepository) {
			
			this.service = service;
			this.Userrepository = Userrepository;
			this.postRepository = postRepository;
			
		}
		
		@GetMapping("/jpa/users")
		public List<user> retrieveAllusers() {
			//return service.findAll(); -> service
			return Userrepository.findAll();// repository
			
		}
		
		
		
		//http://localhost:8080/users
		//EntityModel
		//WebMvcLinkBuilder
		
		@GetMapping("/jpa/users/{id}")
		public EntityModel<user>retriveuser(@PathVariable int id) {
			//user user = service.findOne(id); -> using service
			
			Optional<user> user = Userrepository.findById(id);
			
			if (user.isEmpty())
				throw new userNotFoundException("id: " + id);
			
			EntityModel<user> entityModel = EntityModel.of(user.get());
			
		    WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveAllusers());
		    
		    entityModel.add(link.withRel("all-users"));
			return  entityModel;
			
		}

		
		@DeleteMapping("/jpa/users/{id}")
		public void deleteuser(@PathVariable int id) {
			// service.deleteById(id);
		
			Userrepository.deleteById(id);
			
			
		}
		
		@GetMapping("/jpa/users/{id}/posts")
		public List<Post> retrivePostsForUser(@PathVariable int id) {
		 
			Optional<user> user = Userrepository.findById(id);
			if (user.isEmpty())
				throw new userNotFoundException("id: " + id);
			return user.get().getPosts();

		
		
			
		}
		
		
		
		@PostMapping("/jpa/users/{id}/post")
		public ResponseEntity<Object> createPostsForUser(
		        @PathVariable int id,
		        @Valid @RequestBody Post post) {

		    Optional<user> user = Userrepository.findById(id);

		    if (user.isEmpty())
		        throw new userNotFoundException("id: " + id);

		    post.setUser(user.get());
		    Post savedPost = postRepository.save(post);

		    URI location = ServletUriComponentsBuilder
		            .fromCurrentRequest()
		            .path("/{id}")
		            .buildAndExpand(savedPost.getId())
		            .toUri();

		    return ResponseEntity.created(location).build();
		}
		
		
		
		
		@PostMapping("/jpa/users")
		public ResponseEntity<user> createuser(@Valid @RequestBody user user) {
			
			//user saveduser = service.save(user);
			user saveduser = Userrepository.save(user);
			URI location = ServletUriComponentsBuilder.fromCurrentRequest().path
					("/{id}").buildAndExpand(saveduser.getId()).toUri();
			return ResponseEntity.created(location).build();
			
		}
		

	}


