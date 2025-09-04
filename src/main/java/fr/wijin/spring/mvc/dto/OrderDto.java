package fr.wijin.spring.mvc.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderDto {

	private Integer id;

	private String label;

	private Double adrEt;

	private Double numberOfDays;

	private Double tva;

	private String status;

	private String type;

	private String notes;

	private CustomerDto customerDto;

	public OrderDto(Integer id, String label, Double adrEt, String status, String type, String notes,
			Double numberOfDays, CustomerDto customerDto, Double tva) {
		super();
		this.id = id;
		this.label = label;
		this.adrEt = adrEt;
		this.status = status;
		this.type = type;
		this.notes = notes;
		this.numberOfDays = numberOfDays;
		this.customerDto = customerDto;
		this.tva = tva;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public Double getAdret() {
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public CustomerDto getCustomerDto() {
		return customerDto;
	}

	public void setCustomerDto(CustomerDto customerDto) {
		this.customerDto = customerDto;
	}

	public OrderDto() {
	}

}
