package com.sample.app;

import com.sample.model.Message;
import com.sample.service.Service;

public class Main {
    public static void main(String[] args) {
        Service service = new Service();
        service.execute();

        Message message = new Message();
        System.out.println(message.getMessage());
    }
}
