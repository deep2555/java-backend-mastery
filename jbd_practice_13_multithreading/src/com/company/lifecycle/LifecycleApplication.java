package com.company.lifecycle;

public class LifecycleApplication {
	
	public static void main(String[] args) {
		
		StatementTask task = new StatementTask();
		
		Thread t1 = new Thread(task, "Statement-Worker");
		
		System.out.println(" thread state is : " + t1.getState());
		
		t1.start();
		
		try {
			Thread.sleep(1000);
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(" thread state is : " + t1.getState());

		try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(" thread state is : " + t1.getState());

		System.out.println(" is thread alive "+t1.isAlive());
	}


	
}
