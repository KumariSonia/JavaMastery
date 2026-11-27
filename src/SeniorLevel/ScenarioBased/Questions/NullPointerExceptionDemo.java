package SeniorLevel.ScenarioBased.Questions;

import java.util.Optional;

class User {
	String name;

	public User(String name) {
		super();
		this.name = name;
	}

	public Optional<User> map(Object object) {
		// TODO Auto-generated method stub
		return null;
	}

}

class UserNotFoundException extends RuntimeException {
	public UserNotFoundException(String message) {
		super(message);
	}
}

class UserRepository {
	public User findById(int id) {

		// simulatinmg database
		if (id == 1) {
			return new User("Ramesh");
		}

		return null; // user not found
	}
}

class UserService {
	private final UserRepository repository = new UserRepository();

	public String getUserName(int id) {
		User user = repository.findById(id);
		return user.name; // will throw nullpointer exception if user is null
	}
}

class NullHandledUserRepository {
	public Optional<User> findById(int id) {

		// simulatinmg database
		if (id == 1) {
			return Optional.of(new User("Ramesh"));
		}

		return Optional.empty(); // user not found
	}
}

class NullHandledUserService {
	private final NullHandledUserRepository repository = new NullHandledUserRepository();

	public String getUserName(int id) {

		return repository.findById(id).map(user -> user.name)
				.orElseThrow(() -> new UserNotFoundException("User not found with id " + id));

	}
}

public class NullPointerExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		UserService servive = new UserService();
//		servive.getUserName(2);

		NullHandledUserService service = new NullHandledUserService();
		service.getUserName(2);

	}

}
