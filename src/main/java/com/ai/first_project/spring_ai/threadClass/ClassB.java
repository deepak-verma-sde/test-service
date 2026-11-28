package com.ai.first_project.spring_ai.threadClass;

import org.springframework.stereotype.Component;

import io.micrometer.core.instrument.distribution.CountAtBucket;

@Component
public class ClassB implements Runnable {
	
	private int count;

	@Override
	public void run() {
		
		for (int i = 0; i < 1000; i++) {
//			System.out.println("Thread B :" + count);
			count++;
		}
		// TODO Auto-generated method stub
	}

	public int getCount() {
		return count;
	}

}
