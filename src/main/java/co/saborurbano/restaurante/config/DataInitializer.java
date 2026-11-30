package co.saborurbano.restaurante.config;

import co.saborurbano.restaurante.model.*;
import co.saborurbano.restaurante.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;

@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seed(CategoryRepository categories,ProductRepository products,CustomerRepository customers){return args->{
        if(categories.count()==0){
            Category entradas=category(categories,"CAT-01","Entradas","Para comenzar");
            Category fuertes=category(categories,"CAT-02","Platos fuertes","Platos principales");
            Category bebidas=category(categories,"CAT-03","Bebidas","Bebidas frías y calientes");
            category(categories,"CAT-04","Postres","Dulces de la casa");
            product(products,"PRO-01","Arepa de choclo","Con queso campesino",entradas,"12000");
            product(products,"PRO-02","Bandeja urbana","Carne, arroz, fríjol y plátano",fuertes,"28000");
            product(products,"PRO-03","Limonada natural","Vaso de 400 ml",bebidas,"7000");
        }
        if(customers.count()==0){Customer c=new Customer();c.setIdentification("1000000001");c.setName("Cliente de demostración");c.setPhone("3000000000");c.setEmail("demo@saborurbano.co");customers.save(c);}
    };}
    private static Category category(CategoryRepository r,String code,String name,String description){Category c=new Category();c.setCode(code);c.setName(name);c.setDescription(description);return r.save(c);}
    private static void product(ProductRepository r,String code,String name,String description,Category category,String price){Product p=new Product();p.setCode(code);p.setName(name);p.setDescription(description);p.setCategory(category);p.setPrice(new BigDecimal(price));r.save(p);}
}
