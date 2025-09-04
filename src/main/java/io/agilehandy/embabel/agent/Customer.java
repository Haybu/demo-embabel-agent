package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Data
@AllArgsConstructor
@JsonClassDescription("Customer information for home repair services")
public class Customer implements PromptContributor, Comparable<Customer> {

    @JsonPropertyDescription("Customer's full name")
    String name;

    @JsonPropertyDescription("Customer's home address where repairs are needed")
    String address;

    @Email
    @NotEmpty
    @JsonPropertyDescription("Customer's email address")
    String email;

    @Pattern(regexp = "\\d{3}-\\d{3}-\\d{4}")
    @JsonPropertyDescription("Customer's contact phone number")
    String phone;

    @JsonPropertyDescription("Description of the issue")
    String issue;

    @NotNull
    @Override
    public String contribution() {
        return "Customer Information:\nName: " + name + "\nAddress: " + address + "\nPhone Number: " + phone
            + "\nEmail: " + email + "\nissue: " + issue;
    }

    @Override
    public int compareTo(Customer o) {
        return email.compareTo(o.email);
    }
}
