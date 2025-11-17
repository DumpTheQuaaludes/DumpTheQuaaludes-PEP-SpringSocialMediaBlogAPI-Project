package com.example.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Message;
import com.example.entity.Account;
import java.util.List;

import com.example.exception.ClientErrorException;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;

@Service
@Transactional
public class MessageService {
    AccountRepository accountRepository;
    MessageRepository messageRepository;

    @Autowired
    public MessageService(MessageRepository messageRepository, AccountRepository accountRepository) {
        this.messageRepository = messageRepository;
        this.accountRepository = accountRepository;
    }

    /*
     * This function will see if the incoming string is greater than the 255
     * char limit
     * 
     * @return true if the string is greater than message limit
     */
    public boolean isMessageBeyondLimit(Message message) {
        if (message.getMessageText().length() > 255) {
            return true;
        }

        return false;
    }

    /*
     * This function will see if the incoming message is empty
     * 
     * @return true if empty
     */
    public boolean isMessageEmpty(Message message) {
        if (message.getMessageText().length() <= 0 || message.getMessageText().trim().isEmpty()) {
            return true;
        }

        return false;
    }

    //
    // QUESTION 3
    //
    public Message createMessage(Message message) {
        if (isMessageBeyondLimit(message)) {
            throw new ClientErrorException(); // throw 400
        }

        // check if the message is blank
        if (isMessageEmpty(message)) {
            throw new ClientErrorException(); // throw 400
        }

        // check if the username does NOT exist
        // return false 400
        Account user = accountRepository.findById(message.getPostedBy()).orElse(null);
        if (user == null) {
            throw new ClientErrorException(); // throw 400
        }

        return messageRepository.save(message); // should return with 200
    }

    //
    // QUESTION 4
    //
    /*
     * This method will get all messages from the database
     * return List<Message>
     */
    public List<Message> getAllMessages() {

        return messageRepository.findAll();
    }

    //
    // QUESTION 5
    //
    /*
     * This method will return a message given that message's ID value
     * 
     * @return message
     */
    public Message getMessageByID(Integer message_id) {

        return messageRepository.findById(message_id).orElse(null);
    }

    public Integer deletMessageById(int message_id) {

        if (!messageRepository.existsById(message_id)) {
            return null;
        }

        messageRepository.deleteById(message_id);

        return 1;
    }
}
