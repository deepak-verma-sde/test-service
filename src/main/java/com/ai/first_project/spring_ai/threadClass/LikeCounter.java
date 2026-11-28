package com.ai.first_project.spring_ai.threadClass;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import org.springframework.stereotype.Component;

@Component
public class LikeCounter {
//	AtomicReference<Integer> count = new AtomicReference<>(0);
//
//	public void like() {
//		Integer currentCount;
//		Integer finalCount;
//		while (true) {
//			currentCount = count.get();
//			finalCount = currentCount + 1;
//
//			if (count.compareAndSet(currentCount, finalCount)) {
//				return;
//			}
//		}
//	}

	AtomicInteger count = new AtomicInteger(0);

	public void like() {

		count.incrementAndGet();
	}

	public int getLike() {
		return count.get();

	}

}
