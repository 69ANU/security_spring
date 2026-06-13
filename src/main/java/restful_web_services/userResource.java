package restful_web_services;


import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import java.net.URI;
import java.util.List;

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

@RestController
public class userResource {
	private userDaoservice service;
	
	public userResource(userDaoservice service) {
		this.service = service;
		
	}
	
	@GetMapping("/users")
	public List<user> retrieveAllusers() {
		
		return service.findAll();
		
	}
	
	
	
	//http://localhost:8080/users
	//EntityModel
	//WebMvcLinkBuilder
	
	@GetMapping("/users/{id}")
	public EntityModel<user>retriveuser(@PathVariable int id) {
		user user = service.findOne(id);
		
		if (user == null)
			throw new userNotFoundException("id: " + id);
		
		EntityModel<user> entityModel = EntityModel.of(user);
		
	    WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveAllusers());
	    
	    entityModel.add(link.withRel("all-users"));
		return  entityModel;
		
	}

	
	@DeleteMapping("/users/{id}")
	public void deleteuser(@PathVariable int id) {
		 service.deleteById(id);
	
		
		
		
	}
	
	@PostMapping("/users")
	public ResponseEntity<user> createuser(@Valid @RequestBody user user) {
		
		user saveduser = service.save(user);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path
				("/{id}").buildAndExpand(saveduser.getId()).toUri();
		return ResponseEntity.created(location).build();
		
	}
	

}
