package SeniorLevel.ScenarioBased.Questions;

final class HolderSingleton {
	private HolderSingleton() {

	}

	private static class Holder {
		private static final HolderSingleton INSTANCE = new HolderSingleton();
	}

	public static HolderSingleton getInstance() {
		return Holder.INSTANCE;
	}

	public void doWork() {
		System.out.println("HolderSingleton is  working ..");
	}
}

enum EnumSingleton {
	INSTANCE;

	public void doWork() {
		System.out.println("EnumSingleton is working ....");
	}
}

public class SingletonCorrectDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		Runnable holderTask = () -> System.out
				.println("HolderSingleTon Hashcode: " + HolderSingleton.getInstance().hashCode());

		Thread t1 = new Thread(holderTask);
		Thread t2 = new Thread(holderTask);
		Thread t3 = new Thread(holderTask);

		t1.start();
		t2.start();
		t3.start();

		t1.join();
		t2.join();
		t3.join();

		System.out.println("------------");

		Runnable enumTask = () -> System.out.println("EnumSingleton hashcode: " + EnumSingleton.INSTANCE.hashCode());

		Thread e1 = new Thread(enumTask);
		Thread e2 = new Thread(enumTask);
		Thread e3 = new Thread(enumTask);

		e1.start();
		e2.start();
		e3.start();

		e1.join();
		e2.join();
		e3.join();

		System.out.println("--------------");

		HolderSingleton.getInstance().doWork();
		EnumSingleton.INSTANCE.doWork();

	}

}
