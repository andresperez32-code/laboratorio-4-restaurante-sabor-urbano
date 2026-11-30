package co.saborurbano.restaurante.service;

import co.saborurbano.restaurante.model.*;
import co.saborurbano.restaurante.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orders; private final ProductRepository products; private final CustomerRepository customers;
    public OrderService(OrderRepository orders, ProductRepository products, CustomerRepository customers){this.orders=orders;this.products=products;this.customers=customers;}
    @Transactional public RestaurantOrder create(Long customerId, Map<Long,Integer> quantities){
        if(customerId==null) throw new IllegalArgumentException("Seleccione un cliente.");
        if(quantities==null || quantities.isEmpty()) throw new IllegalArgumentException("El pedido debe incluir al menos un producto.");
        Customer customer=customers.findById(customerId).orElseThrow(()->new IllegalArgumentException("El cliente seleccionado no existe."));
        RestaurantOrder order=new RestaurantOrder(); order.setCustomer(customer); order.setNumber("PED-"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
        BigDecimal total=BigDecimal.ZERO; int count=0;
        for(var entry:quantities.entrySet()){
            Integer qty=entry.getValue(); if(qty==null||qty==0) continue;
            if(qty<0) throw new IllegalArgumentException("La cantidad de cada producto debe ser mayor que cero.");
            Product product=products.findById(entry.getKey()).orElseThrow(()->new IllegalArgumentException("Uno de los productos no existe."));
            if(!product.isAvailable()||!product.getCategory().isActive()) throw new IllegalArgumentException("El producto "+product.getName()+" no está disponible.");
            if(product.getPrice()==null||product.getPrice().compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("El precio de "+product.getName()+" debe ser mayor que cero.");
            OrderItem item=new OrderItem(); item.setProduct(product); item.setQuantity(qty); item.setUnitPrice(product.getPrice());
            item.setSubtotal(product.getPrice().multiply(BigDecimal.valueOf(qty))); total=total.add(item.getSubtotal()); order.addItem(item); count++;
        }
        if(count==0) throw new IllegalArgumentException("Agregue al menos un producto con cantidad mayor que cero.");
        order.setTotal(total); return orders.save(order);
    }
    @Transactional public RestaurantOrder updateStatus(Long id, OrderStatus status){
        RestaurantOrder order=orders.findById(id).orElseThrow(()->new IllegalArgumentException("Pedido no encontrado.")); order.setStatus(status); return orders.save(order);
    }
}
