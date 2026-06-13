package restful_web_services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

@Component
public class userDaoservice {
	
	private static List<user> users = new ArrayList<>();
	
	 private static int  usersCount = 0;
	 
 static {
	 users.add(new user(++usersCount, "Adam",LocalDate.now().minusYears(30) ));
	 users.add(new user(++usersCount, "Anu",LocalDate.now().minusYears(23) ));
	 users.add(new user(++usersCount, "Anil",LocalDate.now().minusYears(25) ));
 }
 
 
 
 public List<user> findAll() {
	 return users;
 }
 
 public user save(user user) {
	 user.setId(++usersCount);
	 users.add(user);
	 return user;
 }
 public user findOne(int id) {
	 
	 Predicate<? super user> predicate = user -> user.getId().equals(id);
	return users.stream().filter(predicate).findFirst().orElse(null);
	 
 }
 
public void deleteById(int id) {
	 
	 Predicate<? super user> predicate = user -> user.getId().equals(id);
	 users.removeIf(predicate);

	 
 }
}
