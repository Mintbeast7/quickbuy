package com.quickbuy.request;

import java.util.List;

public class OrderRequest {

	private int id;
	private String status;

	private List<OrderItemRequest> productItems;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<OrderItemRequest> getProductItems() {
		return productItems;
	}

	public void setProductItems(List<OrderItemRequest> productItems) {
		this.productItems = productItems;
	}

}
