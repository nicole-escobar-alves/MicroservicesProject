package com.microservices.order_service.infra.persistence.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.microservices.order_service.domain.model.Order;
import com.microservices.order_service.infra.persistence.entity.OrderEntity;


@Component 
public class OrderMapper {

    public List<Order> fromEntityList(List<OrderEntity> orderEntityList)
    {
        if(orderEntityList == null) return null;

        ArrayList<Order> orderList = new ArrayList<Order>();

        for (OrderEntity orderEntity : orderEntityList) {

            Order newOrder = new Order(    
                orderEntity.getUserId(),
                orderEntity.getTotalAmount()      
            );

            newOrder.setId(orderEntity.getId());
            newOrder.setStatus(orderEntity.getStatus());
            newOrder.setCreatedDataTime(orderEntity.getCreationDateTime());

            orderList.add(newOrder);
        }

        return orderList;
    }

    public Order fromEntity(OrderEntity orderEntity)
    {
        if(orderEntity == null) return null;

        Order order = new Order(    
            orderEntity.getUserId(),
            orderEntity.getTotalAmount()
        );

        order.setId(orderEntity.getId());
        order.setStatus(orderEntity.getStatus());
        order.setCreatedDataTime(orderEntity.getCreationDateTime());

        return order;
    }

    public OrderEntity toEntity(Order order)
    {
        OrderEntity orderEntity = new OrderEntity();
            orderEntity.setUserId(order.getUserId());
            orderEntity.setTotalAmount(order.getTotalAmount());
            orderEntity.setStatus(order.getStatus());

        return orderEntity;
    }

    public List<OrderEntity> toEntityList(List<Order> orderList)
    {

        ArrayList<OrderEntity> orderEntityList = new ArrayList<OrderEntity>();

        for (Order order : orderList) {
            OrderEntity orderEntity = new OrderEntity();
            orderEntity.setUserId(order.getUserId());
            orderEntity.setTotalAmount(order.getTotalAmount());
            orderEntity.setStatus(order.getStatus());

            orderEntityList.add(orderEntity);
        };



        return orderEntityList;
    }
    
}
