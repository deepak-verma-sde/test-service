package com.ai.first_project.spring_ai.controllers;

import com.ai.first_project.spring_ai.threadClass.LikeCounter;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/test")
public class ChatController {
	
	private ChatClient chatClient;
	
	@Autowired
	LikeCounter likeCounter;
	
	
	public ChatController(ChatClient.Builder builder) {
		this.chatClient = builder.build();
	}
//	
//	@GetMapping("/like")
//	public ResponseEntity<Object> chat(@RequestParam("q") String question) throws InterruptedException {
//		
////		var result = chatClient.prompt(question).call().content();
//		
//		likeCounter.like();
//				
//		return ResponseEntity.ok("Success");
//		
//	}
	
	
	
	@GetMapping("/like")
	public ResponseEntity<Object> chat() throws InterruptedException {
		
		likeCounter.like();
				
		return ResponseEntity.ok(likeCounter.getLike());
		
	}


}
