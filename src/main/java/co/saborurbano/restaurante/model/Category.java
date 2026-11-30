package co.saborurbano.restaurante.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity @Table(name="categorias")
public class Category {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max=20) @Column(nullable=false,unique=true,length=20) private String code;
    @NotBlank @Size(max=80) @Column(nullable=false,length=80) private String name;
    @Size(max=250) private String description;
    @Column(nullable=false) private boolean active=true;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getCode(){return code;} public void setCode(String code){this.code=code;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public boolean isActive(){return active;} public void setActive(boolean active){this.active=active;}
}
