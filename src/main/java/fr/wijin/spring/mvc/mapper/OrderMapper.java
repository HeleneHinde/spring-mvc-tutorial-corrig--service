package fr.wijin.spring.mvc.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import fr.wijin.spring.mvc.dto.OrderDto;
import fr.wijin.spring.mvc.model.Order;

@Component
public class OrderMapper {

	@Autowired
	private CustomerMapper customerMapper;

	public OrderDto mapOrderToOrderDto(Order order) {
		OrderDto orderDto = new OrderDto();
		orderDto.setId(order.getId());
		orderDto.setLabel(order.getLabel());
		orderDto.setAdrEt(order.getAdrEt());
		orderDto.setNumberOfDays(order.getNumberOfDays());
		orderDto.setTva(order.getTva());
		orderDto.setStatus(order.getStatus());
		orderDto.setType(order.getType());
		orderDto.setNotes(order.getNotes());
		orderDto.setCustomerDto(customerMapper.mapCustomerToCustomerDto(order.getCustomer()));

		return orderDto;
	}

	public Order mapOrderDtoToOrder(OrderDto orderDto) {
		Order order = new Order();
		order.setId(orderDto.getId());
		order.setLabel(orderDto.getLabel());
		order.setAdrEt(orderDto.getAdret());
		order.setNumberOfDays(orderDto.getNumberOfDays());
		order.setTva(orderDto.getTva());
		order.setStatus(orderDto.getStatus());
		order.setType(orderDto.getType());
		order.setNotes(orderDto.getNotes());
		order.setCustomer(customerMapper.mapCustomerDtoToCustomer(orderDto.getCustomerDto()));

		return order;
	}

}
