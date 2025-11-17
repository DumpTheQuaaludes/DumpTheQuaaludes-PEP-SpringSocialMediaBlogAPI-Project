package com.example.controller;

import com.example.entity.Account;
import com.example.entity.Message;
import java.util.List;

//import javax.websocket.server.PathParam;

// Services
import com.example.service.AccountService;
import com.example.service.MessageService;

//import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * TODO: You will need to write your own endpoints and handlers for your
 * controller using Spring. The endpoints you will need can be
 * found in readme.md as well as the test cases. You be required to use
 * the @GET/POST/PUT/DELETE/etc Mapping annotations
 * where applicable as well as the @ResponseBody and @PathVariable annotations.
 * You should
 * refer to prior mini-project labs and lecture materials for guidance on how a
 * controller may be built.
 */
@RestController
public class SocialMediaController {
    private final AccountService accountService;
    private final MessageService messageService;

    public SocialMediaController(AccountService accountService, MessageService messageService) {
        this.accountService = accountService;
        this.messageService = messageService;
    }

    // Question 1
    @PostMapping("/register")
    public Account postRegister(@RequestBody Account account) {
        return accountService.registerUser(account);
    }

    // Question 2
    @PostMapping("/login")
    public Account postLogin(@RequestBody Account account) {
        return accountService.loginUser(account);
    }

    // Question 3
    @PostMapping("/messages")
    public Message postMessage(@RequestBody Message message) {
        return messageService.createMessage(message);
    }

    // Question 4
    @GetMapping("/messages")
    public List<Message> getAllMessages() {
        return messageService.getAllMessages();
    }

    // Question 5
    @GetMapping("/messages/{message_id}")
    public Message getMessageById(@PathVariable Integer message_id) {
        return messageService.getMessageByID(message_id);
    }

    // Question 6
    @DeleteMapping("/messages/{message_id}")
    public Integer deleteMessageById(@PathVariable Integer message_id) {
        return messageService.deleteMessageById(message_id);
    }

    // Question 7
    @PatchMapping("/messages/{message_id}")
    public Integer updateMessage(@PathVariable Integer message_id, @RequestBody Message newMessage) {
        return messageService.updateMessageById(message_id, newMessage);
    }

    // Question 8
    @GetMapping("/accounts/{account_id}/messages")
    public List<Message> getMessagesByUsers(@PathVariable Integer account_id) {
        return messageService.getMessagesByUsers(account_id);
    }
}
