package DesignPatterns;

//Eager initialiozation
class Logger {
	// Eager initialiazation
	private static Logger INSTANCE = new Logger();

	private Logger() {
		System.out.println("Logger Instance created..");
	}

	public static Logger getInstance() {
		return INSTANCE;
	}

	public void log(String message) {

		System.out.println("Log: " + message);

	}
}

//Lazy initialization
class SingleTon {
	private static SingleTon INSTANCE;

	private SingleTon() {
	}

	// not thread safe
	public static SingleTon getInstance() {

		if (INSTANCE == null) {
			INSTANCE = new SingleTon();
		}
		return INSTANCE;
	}

	// thread safe
	public static synchronized SingleTon getInstance1() {

		if (INSTANCE == null) {
			INSTANCE = new SingleTon();
		}
		return INSTANCE;
	}
}

public class SingletonDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Logger l1 = Logger.getInstance();
		Logger l2 = Logger.getInstance();

		l1.log("First message");
		l2.log("second message");

		System.out.println("is both object same ? " + (l1 == l2));

	}

}
