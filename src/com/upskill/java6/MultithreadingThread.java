package com.upskill.java6;

public class MultithreadingThread extends Thread{

	@Override
	public void run() {
		try{
			System.out.println("Thread Number # " + 
				Thread.currentThread().getId() + " is Running");
		} catch (Exception e){
			e.printStackTrace();
		}
	}
}
