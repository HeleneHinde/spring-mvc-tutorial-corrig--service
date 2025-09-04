package fr.wijin.spring.mvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.wijin.spring.mvc.dto.OrderDto;
import fr.wijin.spring.mvc.mapper.OrderMapper;
import fr.wijin.spring.mvc.model.Order;
import fr.wijin.spring.mvc.repository.OrderRepository;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private OrderMapper orderMapper;

	@Transactional
	public List<OrderDto> findAll() {
		return orderRepository
				.findAll()
				.stream()
				.map(orderMapper::mapOrderToOrderDto)
				.toList();
	}

	public Optional<OrderDto> findById(Integer id) {
		Order order = orderRepository.findById(id)
				.orElse(null);
		if (order == null) {
			return Optional.ofNullable((OrderDto) null);
		}
		return Optional.of(
				orderMapper.mapOrderToOrderDto(order));
	}

	public void delete(OrderDto order) {
		this.orderRepository.deleteById(order.getId());
	}

	public OrderDto save(OrderDto order) {
		return orderMapper.mapOrderToOrderDto(this.orderRepository.save(
				orderMapper.mapOrderDtoToOrder(order)));
	}

	public List<OrderDto> findByCustomerId(Integer id) {
		List<OrderDto> orders = orderRepository.findByCustomerId(id).stream()
				.map(orderMapper::mapOrderToOrderDto)
				.toList();

		return orders;
	}
}
