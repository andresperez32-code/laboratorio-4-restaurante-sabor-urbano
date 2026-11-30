package co.saborurbano.restaurante.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="pedidos")
public class RestaurantOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true) private String number;
    @ManyToOne(optional=false) @JoinColumn(name="customer_id",nullable=false) private Customer customer;
    @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=25) private OrderStatus status=OrderStatus.PENDIENTE;
    @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderItem> items=new ArrayList<>();
    @Column(nullable=false,precision=12,scale=2) private BigDecimal total=BigDecimal.ZERO;
    public void addItem(OrderItem item){items.add(item);item.setOrder(this);}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNumber(){return number;} public void setNumber(String number){this.number=number;}
    public Customer getCustomer(){return customer;} public void setCustomer(Customer customer){this.customer=customer;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
    public OrderStatus getStatus(){return status;} public void setStatus(OrderStatus status){this.status=status;}
    public List<OrderItem> getItems(){return items;} public void setItems(List<OrderItem> items){this.items=items;}
    public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal total){this.total=total;}
}
