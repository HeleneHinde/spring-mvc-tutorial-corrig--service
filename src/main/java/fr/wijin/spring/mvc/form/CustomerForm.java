package fr.wijin.spring.mvc.form;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CustomerForm {

	// taille entre 2 et 100 caractères et non null
	@NotNull
	@Size(min = 2, max= 100)
	private String firstname;

	// taille entre 2 et 100 caractères et non null
	@NotNull
	@Size(min = 2, max= 100)
	private String lastname;

	// taille entre 2 et 200 caractères et non null
	@NotNull
	@Size(min = 2, max= 200)
	private String company;

	// taille entre 3 et 255 caractères, non null et email
	@NotNull(/* groups = LightCustomerForm.class */)
	@Size(min=3, max=255/* , groups = LightCustomerForm.class */)
	@Email(/* groups = LightCustomerForm.class */)
	private String mail;

	// taille entre 10 et 15 caractères et non null
	@NotNull
	@Size(min=10, max=15)
	@Pattern(regexp="[0-9- ()+]+", message= "merci de renseigner un vrai numéro de téléphone")
	private String phone;

	// taille entre 10 et 15 caractères, non null
	@NotNull(/* groups = LightCustomerForm.class */)
	@Size(min=10, max=15/* , groups = LightCustomerForm.class */)
	@Pattern(regexp="[0-9- ()+]+", message= "merci de renseigner un vrai numéro de téléphone"/* , groups = LightCustomerForm.class */)
	private String mobile;

	// taille max 255
	@Size(max=255)
	private String notes;

	// non null
	@NotNull
	private Boolean active;

	public String getFirstname() {
		return this.firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public String toString() {
		return "Customer(Firstname: " + this.firstname + ", Lastname: " + this.lastname + ", Company: " + this.company
				+ ", Mail: " + this.mail + ", Phone: " + this.phone + ", Mobile: " + this.mobile + ", Notes: "
				+ this.notes + ", Active : " + this.active + ")";
	}

}
