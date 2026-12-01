package soa.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import soa.model.OrderItems;
import soa.model.Orders;
import soa.repository.OrdersRepository;

@Service
public class OrdersService {
	
	OrdersRepository OR;
	public OrdersService(OrdersRepository OR) {
		this.OR=OR;
	}
	
	//Place an order
	public Object placeOrder(Orders orders) 
	{
		Map<String, Object> response=new HashMap<>();
		try {
		for(OrderItems item : orders.getItems())
			item.setOrders(orders); // Set parent reference
		
		OR.save(orders); //Insert Operation
		response.put("orderId", orders.getOrderId());
		response.put("status", "Order Placed Successfully");
		}catch(Exception e)
		{
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response; 
	}

}
