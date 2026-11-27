package LearningUdemy;

class NumberTask extends Thread {
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println("Number: " + i);
		}
	}
}

class LetterTask implements Runnable {
	public void run() {
		for (char c = 'A'; c <= 'E'; c++) {
			System.out.println("Letter : " + c);
		}
	}
}


class Counter{
	
	private int count =0;
	
	public void incrementUnsafe() {
		int temp=count;
		try {
			
			Thread.sleep(1);
		} catch (InterruptedException e) {
			// TODO: handle exception
		}
		count=temp+1;
	}
	
	public synchronized void  incrementSafe() {
		int temp=count;
		try {
			
			Thread.sleep(1);
		} catch (InterruptedException e) {
			// TODO: handle exception
		}
		count=temp+1;
	}

	public int getCount() {
		return count;
	}
	
}

public class ThreadDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		Thread t1 = new NumberTask();
//		Thread t2= new Thread(new LetterTask());
//		
//		t1.start();
//		t1.start();
//		t2.start();

		
		Counter counter = new Counter();
		
		Thread t1=new Thread(
				()->{
					for(int i=1;i<=1000;i++) {
						counter.incrementUnsafe();
					}
				}
				);
		
		Thread t2=new Thread(
				()->{
					for(int i=1;i<=1000;i++) {
						counter.incrementUnsafe();
					}
				}
				);
		
		Thread t3=new Thread(
				()->{
					for(int i=1;i<=1000;i++) {
						counter.incrementSafe();
					}
				}
				);
		
		Thread t4=new Thread(
				()->{
					for(int i=1;i<=1000;i++) {
						counter.incrementSafe();
					}
				}
				);
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("unafe count "+counter.getCount());
		
		t3.start();
		t4.start();
		
		t3.join();
		t4.join();
		
		System.out.println("safe count "+counter.getCount());
		
		
	}

}
