package fr.wijin.spring.mvc.api;

import java.util.List;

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
public class CustomerRestController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    OrderService orderService;

    @GetMapping(value = "/customers/{id}", produces = { "application/json" })
    public ResponseEntity<CustomerDto> getCustomerRest(@PathVariable("id") Integer id) {

        CustomerDto custDto = customerService.findById(id).orElse(null);
        if (null == custDto) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(custDto);
        }
    }

    @PostMapping(value = "/customers/{id}/orders", consumes = { "application/json" },produces = { "application/json" })
    public ResponseEntity<OrderDto> createOrderToCustomerById(@PathVariable("id") Integer id,
            @Valid @RequestBody OrderDto order) throws NonTrouve {

        CustomerDto custDto = customerService.findById(id).orElse(null);
        if (null == custDto) {
            throw new NonTrouve("Client", id);
        }
        order.setCustomerDto(custDto);

        OrderDto created = orderService.save(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);

    }

    @GetMapping(value = "/customers/{id}/orders", produces = { "application/json" })
    public ResponseEntity<List<OrderDto>> getOrderToCustomerById(@PathVariable("id") Integer id) throws NonTrouve {

        CustomerDto custDto = customerService.findById(id).orElse(null);
        if (null == custDto) {
            throw new NonTrouve("Client", id);
        }

        List<OrderDto> orders = orderService.findByCustomerId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(orders);

    }

    @GetMapping(value = "/customers", produces = { "application/json" })
    public ResponseEntity<List<CustomerDto>> getCustomers() {

        return ResponseEntity.ok(customerService.findAll());
    }

    @PostMapping(value ="/customers" , consumes = { "application/json" },produces = { "application/json" })
    public ResponseEntity<CustomerDto> createCustomer(@Valid @RequestBody CustomerDto customer) {
        CustomerDto created = customerService.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping(value = "/customers/{id}" , produces = { "application/json" })
    public ResponseEntity<Void> deleteCustomer(@PathVariable("id") Integer id) {

        CustomerDto cust = customerService.findById(id).orElse(null);

        if (null == cust) {

            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        } else {

            customerService.delete(customerService.findById(id).orElse(null));
            return ResponseEntity.noContent().build();
        }

    }

    /*
     * // comme pour le formulaire de création à l'origine
     * // Inspérez vous du CustomerForm
     * 
     * @PostMapping(path="/customers", produces = "application/json",
     * consumes = "application/json")
     * ResponseEntity<CustomerDto> createCustomer(
     * //@Validated
     * 
     * @Valid
     * 
     * @RequestBody CustomerDto customer,
     * BindingResult bindingResult
     * ) throws ErreurDeValidation {
     * 
     * if (bindingResult.hasErrors()) {
     * List<String> erreurs = new ArrayList<>();
     * for (var erreur : bindingResult.getFieldErrors()) {
     * String champ = erreur.getField();
     * String message = erreur.getDefaultMessage();
     * String currValue = erreur.getRejectedValue() + "";
     * erreurs.add(champ + " : " + message
     * + " ( " + currValue + ")");
     * }
     * throw new ErreurDeValidation("création d'un client", erreurs);
     * }
     * 
     * CustomerDto created = customerService.save(customer);
     * return ResponseEntity
     * .status(HttpStatus.CREATED)
     * .body(created);
     * }
     */

}
