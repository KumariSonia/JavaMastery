package DesignPatterns;

abstract class Loggers {
	public static int INFO = 1;
	public static int DEBUG = 2;
	public static int ERROR = 3;

	protected int level;
	protected Loggers next;

	public void setNext(Loggers next) {
		this.next = next;
	}

	public void logMessage(int level, String message) {
		if (this.level == level) {
			write(message);
		} else if (next != null) {
			next.logMessage(level, message);
		}
	}

	protected abstract void write(String message);
}

class InfoLogger extends Loggers {

	public InfoLogger(int level) {
		this.level = level;
	}

	@Override
	protected void write(String message) {
		// TODO Auto-generated method stub
		System.out.println("INFO: " + message);
	}

}

class DebugLoader extends Loggers {

	public DebugLoader(int level) {
		this.level = level;
	}

	@Override
	protected void write(String message) {
		// TODO Auto-generated method stub
		System.out.println("DEBUG: " + message);
	}

}

class ErrorLogger extends Loggers {
	public ErrorLogger(int level) {
		this.level = level;
	}

	@Override
	protected void write(String message) {
		// TODO Auto-generated method stub
		System.out.println("ERROR: " + message);
	}
}

public class ChainOfRespondsibilityPatternDemo {

	private static Loggers buildChain() {
		Loggers l1 = new ErrorLogger(Loggers.ERROR);
		Loggers l2 = new DebugLoader(Loggers.DEBUG);
		Loggers l3 = new InfoLogger(Loggers.INFO);
		l1.setNext(l2);
		l2.setNext(l3);
		return l1;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Loggers LOGGER = buildChain();

		LOGGER.logMessage(Loggers.INFO, "Application Started.");
		LOGGER.logMessage(Loggers.DEBUG, "Loading Configuration.");
		LOGGER.logMessage(Loggers.ERROR, "Something went wrong.");
	}

}
