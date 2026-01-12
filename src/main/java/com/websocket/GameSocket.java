package com.websocket;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class GameSocket {
	
	@MessageMapping("/move")
	@SendTo("/topic/moves")
	public String sendmove(String move) {
		return move;
		
	}

}
