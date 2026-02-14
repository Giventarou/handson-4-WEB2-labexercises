package com.example.springdilab.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

 private final NotificationService notificationService;

 public OrderService(NotificationService notificationService) {
     this.notificationService = notificationService;
 // Tambahkan ini:
 System.out.println("NotificationService hashCode di OrderService: "
                + notificationService.hashCode());
   }

 public String placeOrder(String customerEmail, String item) {
             System.out.println("Memproses pesanan: " + item);
 String result = notificationService.send(customerEmail,
                "Pesanan " + item + " berhasil diterima!");
return "Order placed: " + item + " | " + result;
         }
}