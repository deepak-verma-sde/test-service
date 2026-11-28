package com.ai.first_project.spring_ai.threadClass;

import java.util.concurrent.atomic.AtomicReference;

import org.springframework.stereotype.Component;

@Component
public class LikeCounter {
	AtomicReference<Integer> count = new AtomicReference<>(0);

	public void like() {
		Integer currentCount;
		Integer finalCount;
		while (true) {
			currentCount = count.get();
			finalCount = currentCount + 1;

			if (count.compareAndSet(currentCount, finalCount)) {
				return;
			}
		}
	}
	
	public int getLike() {
		return count.get();
		
	}

}
