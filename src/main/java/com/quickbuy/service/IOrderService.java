package com.quickbuy.service;

import com.quickbuy.entity.OrderEntity;
import com.quickbuy.request.OrderRequest;

public interface IOrderService {

	public void createOrder(OrderRequest OrderRequest);

	public OrderEntity fetchOrder(int id);
	
	
}
