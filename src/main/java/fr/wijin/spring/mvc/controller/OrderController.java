package fr.wijin.spring.mvc.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.wijin.spring.mvc.dto.OrderDto;
import fr.wijin.spring.mvc.form.OrderForm;
import fr.wijin.spring.mvc.service.OrderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/listorders")
    public String getListOrders(Model model, HttpSession session) {
        List<OrderDto> orders = orderService.findAll();
        model.addAttribute("oders", orders);
        return "listOrders";
    }

    @GetMapping("/createOrder")
    public String showForm(OrderForm orderForm, Model model) {
        model.addAttribute("orderForm", new OrderForm());
        return "createOrder";
    }

    @PostMapping("/createOrder")
    public String checkOrderInfo(
            @Valid OrderForm orderForm,
            BindingResult bindingResult,
            Model model,
            HttpSession session) {

        if (!bindingResult.hasErrors()) {
            OrderDto order = new OrderDto();
            order.setAdrEt(orderForm.getAdrEt());
            order.setLabel(orderForm.getLabel());
            order.setNotes(orderForm.getNotes());
            order.setStatus(orderForm.getStatus());
            order.setNumberOfDays(orderForm.getNumberOfDays());
            order.setTva(orderForm.getTva());
            order.setType(orderForm.getType());
            //order.setCustomerDto(orderForm.getCustomer());
            orderService.save(order);

            System.out.println("*** Pas d'erreur : redirection vers /listOrder ***");
            return "redirect:/listOrder";
        } else {
            // Affichage du formulaire avec les erreurs
            System.out.println("*** Erreur : redirection vers /createOrder ***");
            return "createOrder";
        }
    }

    @GetMapping("/deleteOrder")
    public String deleteCustomer(@RequestParam("orderId") Integer id, Model model, HttpSession session) {
        try {
            Optional<OrderDto> customer = orderService.findById(id);
            if (customer.isPresent()) {
                orderService.delete(customer.get());

                session.removeAttribute("error");
            }
        } catch (Exception e) {
            session.setAttribute("error", "Impossible de supprimer la commande!");
        }
        return "redirect:/deleteOrder";
    }
}
