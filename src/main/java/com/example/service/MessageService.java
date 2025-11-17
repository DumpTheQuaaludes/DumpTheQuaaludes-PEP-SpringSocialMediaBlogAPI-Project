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

    //
    // QUESTION 6
    //
    /*
     * This method will check and see if a message exists if the message exists
     * then delete that message, otherwise, return an empty body
     * 
     * @return 1 (for number of rows changed)
     */
    public Integer deleteMessageById(Integer message_id) {

        if (!messageRepository.existsById(message_id)) {
            return null;
        }

        messageRepository.deleteById(message_id);

        return 1;
    }

    //
    // QUESTION 7
    //
    /*
     * This method will update a message given an ID and a message through
     * RequestBody
     * 
     * @return 1
     */

    public Integer updateMessageById(Integer message_id, Message newMessage) {

        // checks if ID even exists
        Message updatedMessage = messageRepository.findById(message_id).orElseThrow(ClientErrorException::new);

        // checks if the message is within limit
        if (isMessageBeyondLimit(newMessage)) {
            throw new ClientErrorException();
        }

        // checks if message is empty
        if (isMessageEmpty(newMessage)) {
            throw new ClientErrorException();
        }

        updatedMessage.setMessageText(newMessage.getMessageText());

        messageRepository.save(updatedMessage);

        return 1;
    }

    //
    // Question 8
    //
    /* 
     * @param integer
     * @return List<Message>
    */

    public List<Message> getMessagesByUsers(Integer account_id) {
        return messageRepository.findByPostedBy(account_id);
    }
}
