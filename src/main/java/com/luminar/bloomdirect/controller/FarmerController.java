package com.luminar.bloomdirect.controller;

import com.luminar.bloomdirect.entity.*;
import com.luminar.bloomdirect.repository.*;
import com.luminar.bloomdirect.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequestMapping("/farmer")
public class FarmerController {
    private final FarmerRepository farmerRepository;
    private final FlowerService flowerService;
    private final OrderService orderService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public FarmerController(FarmerRepository f, FlowerService fs, OrderService os) {
        farmerRepository = f;
        flowerService = fs;
        orderService = os;
    }

    @GetMapping("/login")
    public String login() { return "farmer/login"; }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("farmer", new Farmer());
        return "farmer/register";
    }

    @PostMapping("/register")
    public String doRegister(@ModelAttribute Farmer farmer,
                             @RequestParam("confirmPassword") String confirmPassword,
                             Model model) {
        String name = farmer.getName() == null ? "" : farmer.getName().trim();
        String email = farmer.getEmail() == null ? "" : farmer.getEmail().trim().toLowerCase();
        String password = farmer.getPassword() == null ? "" : farmer.getPassword();
        farmer.setName(name);
        farmer.setEmail(email);

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            model.addAttribute("error", "Please fill in all required fields.");
            return "farmer/register";
        }
        if (password.length() < 8) {
            model.addAttribute("error", "Password must contain at least 8 characters.");
            return "farmer/register";
        }
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "farmer/register";
        }
        if (farmerRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error", "An account with this email already exists.");
            return "farmer/register";
        }

        farmer.setPassword(passwordEncoder.encode(password));
        farmerRepository.save(farmer);
        return "redirect:/farmer/login?registered";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String email, @RequestParam String password,
                          HttpSession session, Model model) {
        Farmer farmer = farmerRepository.findByEmail(email.trim().toLowerCase()).orElse(null);
        boolean valid = false;
        if (farmer != null && farmer.getPassword() != null) {
            String stored = farmer.getPassword();
            if (stored.startsWith("$2a$") || stored.startsWith("$2b$") || stored.startsWith("$2y$")) {
                valid = passwordEncoder.matches(password, stored);
            } else if (stored.equals(password)) {
                // Upgrade existing demo accounts from plain text to BCrypt after successful login.
                farmer.setPassword(passwordEncoder.encode(password));
                farmerRepository.save(farmer);
                valid = true;
            }
        }
        if (!valid) {
            model.addAttribute("error", "Invalid email or password");
            return "farmer/login";
        }
        session.setAttribute("farmerId", farmer.getFarmerId());
        session.setAttribute("farmerName", farmer.getName());
        return "redirect:/farmer/inventory";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("farmerId");
        session.removeAttribute("farmerName");
        return "redirect:/farmer/login";
    }

    @GetMapping("/inventory")
    public String inventory(HttpSession session, Model model) {
        Long id = (Long) session.getAttribute("farmerId");
        if (id == null) return "redirect:/farmer/login";
        model.addAttribute("flowers", flowerService.farmerFlowers(id));
        model.addAttribute("farmerName", session.getAttribute("farmerName"));
        return "farmer/inventory";
    }

    @GetMapping("/flower/add")
    public String addForm(HttpSession session, Model model) {
        if (session.getAttribute("farmerId") == null) return "redirect:/farmer/login";
        model.addAttribute("flower", new Flower());
        return "farmer/add-flower";
    }

    @PostMapping("/flower/save")
    public String save(@ModelAttribute Flower flower, HttpSession session) {
        Long id = (Long) session.getAttribute("farmerId");
        if (id == null) return "redirect:/farmer/login";
        Farmer farmer = farmerRepository.findById(id).orElseThrow();
        flower.setFarmer(farmer);
        if (flower.getStock() == null) flower.setStock(0);
        if (flower.getPrice() == null) flower.setPrice(BigDecimal.ZERO);
        flower.setStatus(flower.getStock() > 0 ? "AVAILABLE" : "OUT_OF_STOCK");
        flowerService.save(flower);
        return "redirect:/farmer/inventory";
    }

    @GetMapping("/orders")
    public String orders(HttpSession session, Model model) {
        if (session.getAttribute("farmerId") == null) return "redirect:/farmer/login";
        model.addAttribute("orders", orderService.allOrders());
        return "farmer/orders";
    }

    @PostMapping("/orders/status")
    public String updateStatus(@RequestParam Long orderId, @RequestParam String status, HttpSession session) {
        if (session.getAttribute("farmerId") == null) return "redirect:/farmer/login";
        orderService.updateStatus(orderId, status);
        return "redirect:/farmer/orders";
    }
}
