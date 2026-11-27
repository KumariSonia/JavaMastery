package SeniorLevel.ScenarioBased.Questions;

import java.lang.System.Logger;
import java.sql.SQLException;
//import java.sql.SQLException;

class DataAccessException extends RuntimeException {
	public DataAccessException(String message, Throwable cause) {
		super(message, cause);
	}
}

class UsersRepository {
	public String findUserById(int id) throws SQLException {
		// simulating database failure
		throw new SQLException("Database connection failed..");
	}
}

class UsersService {
	private static final Logger logger = LoggerFactory.getLogger(UsersService.class.getName());

	private final UsersRepository repository = new UsersRepository();

	public String getUser(int id) {
		try {
			return repository.findUserById(id);

		} catch (SQLException e) {
			// TODO: handle exception

			// proper logging (in real apps use SLF4J or Log4j)
			logger.error("Database error occured ", e);

			// wrapping and preserving root cause
			
			//converts chceked exception to unchecked exception

			throw new DataAccessException("Unable to fetch user with id: " + id, e);

		}
	}
}

public class ExceptionRootCauseDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		UsersService servive = new UsersService();

		try {
			servive.getUser(1);

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Handled at higher level: " + e.getMessage());

			System.out.println("Original root cause : " + e.getCause());
		}

	}

}
