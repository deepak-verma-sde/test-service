package com.ai.first_project.spring_ai.threadClass;

import org.springframework.stereotype.Component;

public class ClassA {
	
	private int count;
	
	// solved the race condition
//	public void increment() {
//		
//		synchronized (ClassA.class) {
//			count++;
//		}
//		
//	}
	
	
	public void increment() {
			count++;
		
	}
	
	public int getCount() {
		return count;
	}

}
