package com.jspiders.services;

import com.jspiders.data.entities.OrdersEntity;
import com.jspiders.data.entities.ShippingAddressEntity;
import com.jspiders.data.repository.OrdersRepository;
import com.jspiders.data.util.HibernateUtils;

public class OrdersService {
    private OrdersRepository ordersRepository=new OrdersRepository();

    public void createOrder(){
        ShippingAddressEntity shippingAddressEntity=new ShippingAddressEntity();
        shippingAddressEntity.setArea("KR Puram");
        shippingAddressEntity.setCity("Bangalore");
        shippingAddressEntity.setType("Office");
        shippingAddressEntity.setPinCode(560049);

        OrdersEntity orders=new OrdersEntity();
        orders.setPrice(2000);
        orders.setQuantity(3);

        orders.setShippingAddress(shippingAddressEntity);
        shippingAddressEntity.setOrders(orders);

        ordersRepository.createOrder(orders);

    }
    public void findOrderById(long id){
        OrdersEntity orders=ordersRepository.findOrderById(1);
        System.out.println(orders);

    }

    public void disconnect(){
        ordersRepository.disconnect();
    }


     }
