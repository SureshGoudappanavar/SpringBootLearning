package com.telusko.simpleWebApp.service;

import com.telusko.simpleWebApp.model.Product;
import com.telusko.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<Product> products= new ArrayList<>(Arrays.asList(new Product(101,"Iphone",50000),
//            new Product(102,"Android",70000)));
    public List<Product> getProducts(){

   return repo.findAll();
    }

//    public Product getProductById(int prodId) {
//       return products.stream().filter(p -> p.getProdId()==prodId).findFirst().get();
//    }
public Product getProductById(int prodId) {
 return repo.findById(prodId).orElse(new Product(0,null,0));
}

    public void addProducts(Product prod) {
       repo.save(prod);
    }

    public void updateProducts(Product prod) {
       repo.save(prod);
    }

    public void deleteProducts(int prodId) {
       repo.deleteById(prodId);

    }
}
