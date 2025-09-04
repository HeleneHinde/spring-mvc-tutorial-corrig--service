package fr.wijin.spring.mvc.form;

import fr.wijin.spring.mvc.model.Customer;

public class OrderForm {

    private String label;

    private Double adrEt;

    private Double numberOfDays;

    private Double tva;

    private String status;

    private String notes;

    private Customer customer;

    private String type;

    public OrderForm(String label, Double adrEt, Double numberOfDays, Double tva, String status, String notes,
            Customer customer) {
        this.label = label;
        this.adrEt = adrEt;
        this.numberOfDays = numberOfDays;
        this.tva = tva;
        this.status = status;
        this.notes = notes;
        this.customer = customer;
    }

    public OrderForm() {
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Double getAdrEt() {
        return adrEt;
    }

    public void setAdrEt(Double adrEt) {
        this.adrEt = adrEt;
    }

    public Double getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(Double numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    public Double getTva() {
        return tva;
    }

    public void setTva(Double tva) {
        this.tva = tva;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
