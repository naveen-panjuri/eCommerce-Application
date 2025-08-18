package com.jspiders;

import com.jspiders.data.util.HibernateUtils;
import com.jspiders.services.OrdersService;
import org.hibernate.Session;

public class Main {
    public static void main(String[] args) {
        System.out.println("program starts....");
        OrdersService ordersService=new OrdersService();
        ordersService.createOrder();

        ordersService.findOrderById(1);
        ordersService.disconnect();
        System.out.println("program ends....");

    }
}