package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderServiceTest {

    @Test
    public void testPlaceOrder() {

        OrderService service = new OrderService();

        String result = service.placeOrder(1);

        Assert.assertEquals(
                result,
                "Order placed successfully for John");
    }
}