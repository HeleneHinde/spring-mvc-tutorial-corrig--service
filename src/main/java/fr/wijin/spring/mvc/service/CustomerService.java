package fr.wijin.spring.mvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.wijin.spring.mvc.dto.CustomerDto;
import fr.wijin.spring.mvc.mapper.CustomerMapper;
import fr.wijin.spring.mvc.model.Customer;
import fr.wijin.spring.mvc.repository.CustomerRepository;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class CustomerService {

	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private CustomerMapper customerMapper;
	
	public List<CustomerDto> findAll() {
		return customerRepository
				.findAll()
				.stream()
				.map(customerMapper::mapCustomerToCustomerDto)
				.toList();
	}

	public Optional<CustomerDto> findById(Integer id) {
		Customer cust = customerRepository.findById(id)
					.orElse(null);
		if (cust == null) {
			return Optional.ofNullable( (CustomerDto) null);
		}
		return Optional.of(
				customerMapper.mapCustomerToCustomerDto(cust));
	}

	public void delete(CustomerDto customer) {
		this.customerRepository.deleteById(customer.getId());
	}

	public CustomerDto save(CustomerDto customer) {
		return customerMapper.mapCustomerToCustomerDto(this.customerRepository.save(
				customerMapper.mapCustomerDtoToCustomer(customer)));
	}

	

}
