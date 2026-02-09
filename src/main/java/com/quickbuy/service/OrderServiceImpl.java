package com.quickbuy.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quickbuy.entity.OrderEntity;
import com.quickbuy.entity.OrderItemEntity;
import com.quickbuy.repo.OrderRepository;
import com.quickbuy.request.OrderItemRequest;
import com.quickbuy.request.OrderRequest;

@Service
public class OrderServiceImpl implements IOrderService {

	@Autowired
	OrderRepository orderRepo;

	@Override
	public void createOrder(OrderRequest orderRequestbody) {

		OrderEntity orderEntity = new OrderEntity();
		orderEntity.setOrderStatus(orderRequestbody.getStatus());

		List<OrderItemRequest> productItems = orderRequestbody.getProductItems();

		List<OrderItemEntity> entityItems = new ArrayList<OrderItemEntity>();

		for (OrderItemRequest oir : productItems) {

			OrderItemEntity entity2 = new OrderItemEntity();
			entity2.setProductName(oir.getProductName());
			entity2.setPrice(oir.getPrice());
			entity2.setQuantity(oir.getQuantity());

			entityItems.add(entity2);
		}

		orderEntity.setProductItems(entityItems);
		orderRepo.save(orderEntity);
	}

	@Override
	public OrderEntity fetchOrder(int id) {
		OrderEntity orderEntity = orderRepo.findById(id).orElseThrow(() -> new RuntimeException());
        List<OrderItemEntity> items = orderEntity.getProductItems();
        for(OrderItemEntity oir : items) {
        	System.out.println(oir.getProductName());
        }
		return orderEntity;
	}

}
