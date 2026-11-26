package com.luminar.bloomdirect.controller;

import com.luminar.bloomdirect.entity.*;
import com.luminar.bloomdirect.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.*;

@Controller
public class CustomerController {
    private final FlowerService flowerService; private final OrderService orderService;
    public CustomerController(FlowerService f,OrderService o){flowerService=f;orderService=o;}

    @GetMapping({"/","/home"}) public String home(Model model){
        model.addAttribute("flowers",flowerService.getAvailableFlowers()); return "customer/home";
    }
    @GetMapping("/shop") public String shop(@RequestParam(required=false) String search,
            @RequestParam(required=false) String category,Model model){
        model.addAttribute("flowers",category!=null&&!category.isBlank()?flowerService.byCategory(category):flowerService.search(search));
        model.addAttribute("search",search); model.addAttribute("category",category); return "customer/shop";
    }
    @GetMapping("/flower/{id}") public String detail(@PathVariable Long id,Model model){
        model.addAttribute("flower",flowerService.get(id)); return "customer/detail";
    }
    @PostMapping("/cart/add/{id}") public String addToCart(@PathVariable Long id,
            @RequestParam(defaultValue="1") Integer quantity,HttpSession session){
        Flower f=flowerService.get(id);
        if(quantity<1 || quantity>f.getStock()) return "redirect:/flower/"+id+"?error=stock";
        Map<Long,Integer> cart=cart(session); cart.merge(id,quantity,Integer::sum);
        return "redirect:/cart";
    }
    @GetMapping("/cart") public String cart(HttpSession session,Model model){
        Map<Long,Integer> cart=cart(session); List<Map<String,Object>> lines=new ArrayList<>();
        java.math.BigDecimal total=java.math.BigDecimal.ZERO;
        for(var e:cart.entrySet()){
            Flower f=flowerService.get(e.getKey());
            java.math.BigDecimal line=f.getPrice().multiply(java.math.BigDecimal.valueOf(e.getValue()));
            total=total.add(line); lines.add(Map.of("flower",f,"quantity",e.getValue(),"lineTotal",line));
        }
        model.addAttribute("lines",lines);model.addAttribute("total",total);return "customer/cart";
    }
    @PostMapping("/cart/update") public String update(@RequestParam Long flowerId,@RequestParam Integer quantity,HttpSession session){
        Map<Long,Integer> cart=cart(session);
        if(quantity<=0)cart.remove(flowerId);else cart.put(flowerId,quantity);
        return "redirect:/cart";
    }
    @GetMapping("/checkout") public String checkout(HttpSession session,Model model){
        if(cart(session).isEmpty())return "redirect:/cart";
        model.addAttribute("order",new CustomerOrder());return "customer/checkout";
    }
    @PostMapping("/checkout") public String placeOrder(@ModelAttribute CustomerOrder order,HttpSession session,Model model){
        try{
            CustomerOrder saved=orderService.placeOrder(order,cart(session));session.removeAttribute("cart");
            model.addAttribute("order",saved);return "customer/order-success";
        }catch(Exception ex){model.addAttribute("error",ex.getMessage());model.addAttribute("order",order);return "customer/checkout";}
    }
    @GetMapping("/track") public String trackPage(){return "customer/track";}
    @PostMapping("/track") public String track(@RequestParam Long orderId,@RequestParam String phone,Model model){
        model.addAttribute("result",orderService.track(orderId,phone).orElse(null));model.addAttribute("searched",true);return "customer/track";
    }
    @SuppressWarnings("unchecked")
    private Map<Long,Integer> cart(HttpSession session){
        Map<Long,Integer> c=(Map<Long,Integer>)session.getAttribute("cart");
        if(c==null){c=new LinkedHashMap<>();session.setAttribute("cart",c);}return c;
    }
}
