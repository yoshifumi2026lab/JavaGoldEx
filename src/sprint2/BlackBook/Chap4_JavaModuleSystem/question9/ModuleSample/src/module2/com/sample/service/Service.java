package com.sample.service;

import com.sample.model.Message;

public class Service {
    public void execute() {
        Message message = new Message();
        System.out.println(message.getMessage());
    }
}
