package co.saborurbano.restaurante.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity @Table(name="productos")
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max=20) @Column(nullable=false,unique=true,length=20) private String code;
    @NotBlank @Size(max=100) @Column(nullable=false,length=100) private String name;
    @Size(max=250) private String description;
    @NotNull @ManyToOne(optional=false) @JoinColumn(name="category_id",nullable=false) private Category category;
    @NotNull @DecimalMin(value="0.01") @Digits(integer=10,fraction=2) @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
    @Column(nullable=false) private boolean available=true;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getCode(){return code;} public void setCode(String code){this.code=code;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public Category getCategory(){return category;} public void setCategory(Category category){this.category=category;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal price){this.price=price;}
    public boolean isAvailable(){return available;} public void setAvailable(boolean available){this.available=available;}
}
