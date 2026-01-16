package com.AnimalPaintings.AnimalPaintings.Controllers;

import com.AnimalPaintings.AnimalPaintings.Entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
public class ApiEndpoint {

    private HashMap<Integer, Product> database;
    private HashMap<Integer, Product> cart;

    @Autowired
    public ApiEndpoint(){
        this.database = new HashMap<>();
        this.cart = new HashMap<>();
    }

    @GetMapping("/")
    public String mainEndpoint(){
        System.out.println("request received");
        return "this is the main page";
    }

    @GetMapping("/products")
    public List<Product> getProducts(){
        return this.database.values().stream().toList();
    }

    @GetMapping("/cart")
    public List<Product> getCart(){
        return this.cart.values().stream().toList();
    }

    @PostMapping("/cart/{id}")
    public ResponseEntity<Product> addToCart(@PathVariable int id){
        if(this.database.containsKey(id)){
            Product p = null;
            if(!this.cart.containsKey(id)){
                p = this.database.get(id);
                cart.put(id, p);
            }
            return ResponseEntity.ok().body(null);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/uploadProducts")
    public ResponseEntity<String> uploadProducts(@RequestBody List<Product> products){
        for(Product p : products){
            database.put(p.getId(), p);
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/cart")
    public ResponseEntity<List<Product>> emptyCart(){
        List<Product> output = this.cart.values().stream().toList();
        this.cart.clear();
        return ResponseEntity.ok().body(output);
    }

    @DeleteMapping("/cart/{id}")
    public ResponseEntity<Product> removeItem(@PathVariable int id){
        if(this.cart.containsKey(id)){
            Product output = this.cart.get(id);
            this.cart.remove(id);
            return ResponseEntity.ok().body(output);
        }
        return ResponseEntity.notFound().build();
    }

}
