package fr.wijin.spring.mvc.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.wijin.spring.mvc.dto.CustomerDto;
import fr.wijin.spring.mvc.form.CustomerForm;
import fr.wijin.spring.mvc.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class CustomerController {

	@Autowired
	// private CustomerRepository customerRepository;
	private CustomerService customerService;

	public static final String SESSION_CUSTOMERS = "customers";

	@GetMapping({ "/listCustomers", "/casper" })
	// @RequestMapping(value="/listCustomers", method = RequestMethod.GET)
	public String showForm(Model model, HttpSession session) {
		/*
		 * Si la Map des clients n'existe pas en session, alors l'utilisateur se
		 * connecte pour la première fois et il faut charger en session les informations
		 * contenues dans la BDD
		 */
		// if (session.getAttribute(SESSION_CUSTOMERS) == null) {
		// Récupération de la liste des clients existants et enregistrement en session
		List<CustomerDto> customersList = customerService.findAll();
		// Map<Integer, CustomerDto> clientsMap = new HashMap<>();
		// for (CustomerDto customer : customersList) {
		// clientsMap.put(customer.getId(), customer);
		// }
		// session.setAttribute(SESSION_CUSTOMERS, clientsMap);
		// }
		SecurityContext securityContext = SecurityContextHolder.getContext();
		if (securityContext != null && securityContext.getAuthentication() != null) {
			boolean isAdmin = securityContext.getAuthentication().getAuthorities().stream()
					.filter(grant -> grant.getAuthority().equals("ROLE_ADMIN")).count() > 0;
			model.addAttribute(SESSION_CUSTOMERS, customersList);
			session.setAttribute("isAdmin", isAdmin);
		}

		return "listCustomers";
	}

	@PreAuthorize("hasRole('ADMIN')")
	// == @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	@GetMapping("/createCustomer")
	public String showForm(CustomerForm customerForm, Model model) {
		model.addAttribute("customerForm", new CustomerForm());
		return "createCustomer";
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/createCustomer")
	public String checkCustomerInfo(
			// @Validated(LightCustomerForm.class) CustomerForm customerForm,
			@Valid CustomerForm customerForm,
			BindingResult bindingResult,
			Model model,
			HttpSession session) {

		if (!bindingResult.hasErrors()) {
			CustomerDto customer = new CustomerDto();
			customer.setFirstname(customerForm.getFirstname());
			customer.setLastname(customerForm.getLastname());
			customer.setCompany(customerForm.getCompany());
			customer.setMail(customerForm.getMail());
			customer.setPhone(customerForm.getPhone());
			customer.setMobile(customerForm.getMobile());
			customer.setNotes(customerForm.getNotes());
			customer.setActive(customerForm.getActive());
			customerService.save(customer);

			// Ajout du bean Customer et de l'objet métier form à la requête
			// model.addAttribute("customer", customer);

			System.out.println("*** Pas d'erreur : redirection vers /listCustomers ***");
			return "redirect:/listCustomers";
		} else {
			// Affichage du formulaire avec les erreurs
			System.out.println("*** Erreur : redirection vers /createCustomers ***");
			return "createCustomer";
		}
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/deleteCustomer")
	public String deleteCustomer(@RequestParam("customerId") Integer id, Model model, HttpSession session) {
		try {
			Optional<CustomerDto> customer = customerService.findById(id);
			if (customer.isPresent()) {
				customerService.delete(customer.get());

				// Map<Integer, Customer> customers = (HashMap<Integer, Customer>)
				// session.getAttribute(SESSION_CUSTOMERS);
				// Suppression du client de la Map
				// customers.remove(id);
				session.removeAttribute("error");
			}
		} catch (Exception e) {
			session.setAttribute("error", "Impossible de supprimer le client!");
		}
		// redirection vers /listCustomers
		return "redirect:/listCustomers";
	}

}
