package co.saborurbano.restaurante.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity @Table(name="clientes")
public class Customer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max=30) @Column(nullable=false,unique=true,length=30) private String identification;
    @NotBlank @Size(max=100) @Column(nullable=false,length=100) private String name;
    @NotBlank @Size(max=30) @Column(nullable=false,length=30) private String phone;
    @NotBlank @Email @Size(max=120) @Column(nullable=false,length=120) private String email;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getIdentification(){return identification;} public void setIdentification(String identification){this.identification=identification;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
}
