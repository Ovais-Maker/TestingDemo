package com.example;

public class OrderService {

    UserService userService = new UserService();

    public String placeOrder(int userId) {
        String user = userService.getUserName(userId);
        return "Order placed successfully for " + user;
    }
}