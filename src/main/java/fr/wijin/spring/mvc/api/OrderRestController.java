package fr.wijin.spring.mvc.api;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import fr.wijin.spring.mvc.app.exception.NonTrouve;
import fr.wijin.spring.mvc.dto.CustomerDto;
import fr.wijin.spring.mvc.dto.OrderDto;
import fr.wijin.spring.mvc.service.CustomerService;
import fr.wijin.spring.mvc.service.OrderService;
import jakarta.validation.Valid;

@RestController
public class OrderRestController {

    @Autowired
    OrderService orderService;

    @Autowired
    CustomerService customerService;

    @GetMapping(value = "/orders", produces = { "application/json" })
    public ResponseEntity<List<OrderDto>> getOrders() {

        return ResponseEntity.ok(orderService.findAll());
    }

    @GetMapping(value = "/orders/{id}", produces = { "application/json" })
    public ResponseEntity<OrderDto> getCustomerRest(@PathVariable("id") Integer id) throws NonTrouve { // throws
                                                                                                       // ErreurDeValidation
                                                                                                       // {

        OrderDto orderDto = orderService.findById(id).orElse(null);
        if (null == orderDto) {
            throw new NonTrouve("commande", id);
            // throw new ErreurDeValidation("Recherche de commande par ID",
            // List.of("identifiant inconnu", "identifiant recherché " + id));
            // return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(orderDto);
        }
    }

    @PostMapping("/orders")
    public ResponseEntity<OrderDto> createCustomer(@Valid @RequestBody OrderDto order) {
        CustomerDto cust = customerService.findById(1).orElse(null);
        order.setCustomerDto(cust);
        OrderDto created = orderService.save(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/orders/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable("id") Integer id) {

        OrderDto order = orderService.findById(id).orElse(null);

        if (null == order) {

            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        } else {

            orderService.delete(orderService.findById(id).orElse(null));
            return ResponseEntity.noContent().build();
        }

    }

}
