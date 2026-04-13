package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BuyProductController {
    @Autowired
    private ApplicationContext context;



    @GetMapping("/buyProduct")
    public String buyProduct( @RequestParam("productID") int theId, Model theModel) {
        // initializes teh product service through spring context
        ProductService productService = context.getBean(ProductServiceImpl.class);
        // creating an objec t
        Product product = productService.findById(theId);

        int inventory = product.getInv();

        if (inventory == 0) {
        // return a failure
            return "Failure";
        }
        else {
            // returning sucess

            // here decrement value of inventory by one
            product.setInv(inventory - 1);
            productService.save(product);

            return "Success";
        }


    }

}
