package fr.wijin.spring.mvc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.DefaultMockMvcBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.databind.ObjectMapper;

import fr.wijin.spring.mvc.config.WebConfig;
import fr.wijin.spring.mvc.dto.CustomerDto;

@ExtendWith(SpringExtension.class)
@WebAppConfiguration
@ContextConfiguration(classes = { WebConfig.class })
public class CustomerRestControllerTest {

    @Autowired
    private WebApplicationContext wac;

    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        DefaultMockMvcBuilder builder = MockMvcBuilders.webAppContextSetup(this.wac);
        this.mockMvc = builder.build();
    }

    @Test
    void getCustomerByIdRest() throws Exception {
        MockHttpServletRequestBuilder getCustomerByIdRequest = MockMvcRequestBuilders.get("/customers/2");

        mockMvc.perform(getCustomerByIdRequest).andExpect(MockMvcResultMatchers.status().is2xxSuccessful());

    }

    @Test
    void getCustomerByIdRest_NOTFOUND() throws Exception {
        MockHttpServletRequestBuilder getCustomerByIdRequest = MockMvcRequestBuilders.get("/customers/20");

        mockMvc.perform(getCustomerByIdRequest).andExpect(MockMvcResultMatchers.status().isNotFound());

    }

    @Test
    void deleteCustomerRest() throws Exception {
        MockHttpServletRequestBuilder deleteCustomerByIdRequest = MockMvcRequestBuilders.delete("/customers/1");
        mockMvc.perform(deleteCustomerByIdRequest).andExpect(MockMvcResultMatchers.status().isNoContent());
    }

    @Test
    void deleteCustomerRest_UNPROCESSABLEENTITY() throws Exception {
        MockHttpServletRequestBuilder deleteCustomerByIdRequest = MockMvcRequestBuilders.delete("/customers/30");
        mockMvc.perform(deleteCustomerByIdRequest).andExpect(MockMvcResultMatchers.status().isUnprocessableEntity());
    }

    @Test
    void createCustomerRest() throws Exception {
        CustomerDto cust = new CustomerDto();
        cust.setFirstname("jane");
        cust.setLastname("dark");
        cust.setActive(true);
        cust.setCompany("company");
        cust.setMail("mail@mail");
        cust.setMobile("0123456789");
        cust.setPhone("0123456789");
        cust.setNotes("notes");

        ObjectMapper mapper = new ObjectMapper();
        String body = mapper.writeValueAsString(cust);

        MockHttpServletRequestBuilder createCustomerRequest = MockMvcRequestBuilders.post("/customers")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(body);
        // .content("""
        // {
        // "firstname": "jane",
        // "lastname": "dscqsc",
        // "company": "Ma Société",
        // "mail": "jean.dupont@example.com",
        // "phone": "0123456789",
        // "mobile": "0612345678",
        // "notes": "Client important",
        // "active": true
        // }
        // """);
        MvcResult result = mockMvc.perform(createCustomerRequest).andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
        .andReturn();

        //Récupérer l'objet json en string
        String responseBody = result.getResponse().getContentAsString();
        System.out.println("=== "+responseBody);

        //Transformer la string en objet DTO
        CustomerDto trouve = mapper.readValue(responseBody, CustomerDto.class);
        System.out.println("=== "+trouve.getFirstname());
        // Assertions.assertEquals(trouve, cust); //Si méthode equals
        Assertions.assertTrue(cust.equalsWithoutId(trouve));
        // Vérifier qu'un ID a été généré en bdd
        Assertions.assertNotNull(trouve.getId());
    }

    @Test
    void createCustomerRest_ISBADREQUEST() throws Exception {
        CustomerDto cust = new CustomerDto();
        cust.setFirstname("j");
        cust.setLastname("dark");
        cust.setActive(true);
        cust.setCompany("company");
        cust.setMail("mail@mail");
        cust.setMobile("0123456789");
        cust.setPhone("0123456789");
        cust.setNotes("notes");

        ObjectMapper mapper = new ObjectMapper();
        String body = mapper.writeValueAsString(cust);

        MockHttpServletRequestBuilder createCustomerRequest = MockMvcRequestBuilders.post("/customers")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(body);
        // .content("""
        // {
        // "firstname": "j",
        // "lastname": "dscqsc",
        // "company": "Ma Société",
        // "mail": "jean.dupont@example.com",
        // "phone": "0123456789",
        // "mobile": "0612345678",
        // "notes": "Client important",
        // "active": true
        // }
        // """);

        mockMvc.perform(createCustomerRequest).andExpect(MockMvcResultMatchers.status().isBadRequest());
    }
}
