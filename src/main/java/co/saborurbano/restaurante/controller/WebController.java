package co.saborurbano.restaurante.controller;

import co.saborurbano.restaurante.model.*;
import co.saborurbano.restaurante.repository.*;
import co.saborurbano.restaurante.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.*;

@Controller
public class WebController {
    private final CategoryRepository categories; private final ProductRepository products; private final CustomerRepository customers; private final OrderRepository orders; private final OrderService orderService;
    public WebController(CategoryRepository c,ProductRepository p,CustomerRepository u,OrderRepository o,OrderService s){categories=c;products=p;customers=u;orders=o;orderService=s;}
    @GetMapping("/") public String home(Model m){m.addAttribute("categoryCount",categories.count());m.addAttribute("productCount",products.count());m.addAttribute("customerCount",customers.count());m.addAttribute("orderCount",orders.count());return "index";}
    @GetMapping("/categorias") public String categories(Model m){m.addAttribute("categories",categories.findAll());return "categories/list";}
    @GetMapping("/categorias/nueva") public String newCategory(Model m){m.addAttribute("category",new Category());return "categories/form";}
    @GetMapping("/categorias/{id}/editar") public String editCategory(@PathVariable Long id,Model m){m.addAttribute("category",categories.findById(id).orElseThrow());return "categories/form";}
    @PostMapping("/categorias/guardar") public String saveCategory(@Valid @ModelAttribute Category category,BindingResult result,RedirectAttributes flash){if(result.hasErrors())return "categories/form";categories.save(category);flash.addFlashAttribute("success","Categoría guardada correctamente.");return "redirect:/categorias";}
    @PostMapping("/categorias/{id}/eliminar") public String deleteCategory(@PathVariable Long id,RedirectAttributes flash){Category c=categories.findById(id).orElseThrow();c.setActive(false);categories.save(c);flash.addFlashAttribute("success","Categoría desactivada.");return "redirect:/categorias";}
    @GetMapping("/productos") public String products(Model m){m.addAttribute("products",products.findAll());return "products/list";}
    @GetMapping("/productos/nuevo") public String newProduct(Model m){m.addAttribute("product",new Product());m.addAttribute("categories",categories.findAll());return "products/form";}
    @GetMapping("/productos/{id}/editar") public String editProduct(@PathVariable Long id,Model m){m.addAttribute("product",products.findById(id).orElseThrow());m.addAttribute("categories",categories.findAll());return "products/form";}
    @PostMapping("/productos/guardar") public String saveProduct(@Valid @ModelAttribute Product product,BindingResult result,Model m,RedirectAttributes flash){if(result.hasErrors()){m.addAttribute("categories",categories.findAll());return "products/form";}products.save(product);flash.addFlashAttribute("success","Producto guardado correctamente.");return "redirect:/productos";}
    @PostMapping("/productos/{id}/eliminar") public String deleteProduct(@PathVariable Long id,RedirectAttributes flash){Product p=products.findById(id).orElseThrow();p.setAvailable(false);products.save(p);flash.addFlashAttribute("success","Producto marcado como no disponible.");return "redirect:/productos";}
    @GetMapping("/clientes") public String customers(Model m){m.addAttribute("customers",customers.findAll());return "customers/list";}
    @GetMapping("/clientes/nuevo") public String newCustomer(Model m){m.addAttribute("customer",new Customer());return "customers/form";}
    @GetMapping("/clientes/{id}/editar") public String editCustomer(@PathVariable Long id,Model m){m.addAttribute("customer",customers.findById(id).orElseThrow());return "customers/form";}
    @PostMapping("/clientes/guardar") public String saveCustomer(@Valid @ModelAttribute Customer customer,BindingResult result,RedirectAttributes flash){if(result.hasErrors())return "customers/form";customers.save(customer);flash.addFlashAttribute("success","Cliente guardado correctamente.");return "redirect:/clientes";}
    @PostMapping("/clientes/{id}/eliminar") public String deleteCustomer(@PathVariable Long id,RedirectAttributes flash){if(orders.findAll().stream().anyMatch(o->o.getCustomer().getId().equals(id))){flash.addFlashAttribute("error","No se puede eliminar: el cliente tiene pedidos asociados.");return "redirect:/clientes";}customers.deleteById(id);flash.addFlashAttribute("success","Cliente eliminado.");return "redirect:/clientes";}
    @GetMapping("/pedidos") public String orders(Model m){m.addAttribute("orders",orders.findAll());m.addAttribute("statuses",OrderStatus.values());return "orders/list";}
    @GetMapping("/pedidos/nuevo") public String newOrder(Model m){m.addAttribute("customers",customers.findAll());m.addAttribute("products",products.findByAvailableTrueAndCategoryActiveTrue());return "orders/form";}
    @PostMapping("/pedidos/guardar") public String saveOrder(@RequestParam(required=false) Long customerId,@RequestParam Map<String,String> params,RedirectAttributes flash){try{Map<Long,Integer> qs=new HashMap<>();for(var e:params.entrySet())if(e.getKey().startsWith("qty_")){String raw=e.getValue();if(raw!=null&&!raw.isBlank()&&!raw.equals("0"))qs.put(Long.valueOf(e.getKey().substring(4)),Integer.valueOf(raw));}RestaurantOrder saved=orderService.create(customerId,qs);flash.addFlashAttribute("success","Pedido "+saved.getNumber()+" registrado correctamente.");}catch(Exception ex){flash.addFlashAttribute("error",ex.getMessage());return "redirect:/pedidos/nuevo";}return "redirect:/pedidos";}
    @PostMapping("/pedidos/{id}/estado") public String updateStatus(@PathVariable Long id,@RequestParam OrderStatus status,RedirectAttributes flash){try{orderService.updateStatus(id,status);flash.addFlashAttribute("success","Estado actualizado.");}catch(Exception ex){flash.addFlashAttribute("error",ex.getMessage());}return "redirect:/pedidos";}
}
