package com.SpringBoot_Mini_Project.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import com.SpringBoot_Mini_Project.model.Product;
import com.SpringBoot_Mini_Project.service.ProductService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class Product_controller {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getall() {
        return new ResponseEntity<>(service.getproducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getbyId(@PathVariable int id) {
        Product pd = service.getbyId(id);

        if (pd != null) {
            return new ResponseEntity<>(pd, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImageData(@PathVariable int id) {

        Product pd = service.getbyId(id);

        if (pd == null || pd.getImageData() == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok()
                .header("Content-Type", pd.getImageType())
                .body(pd.getImageData());
    }

    @PostMapping("/product")
    public ResponseEntity<Product> addProduct(
            @RequestPart("product") Product product,
            @RequestPart("imageFile") MultipartFile imageFile
    ) throws IOException {

        Product saved = service.addorUpdateproduct(product, imageFile);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

   
    @PutMapping("/product/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable int id,
            @RequestPart("product") Product product,
            @RequestPart("imageFile") MultipartFile imageFile
    ) throws IOException {

        Product updated = service.addorUpdateproduct(product, imageFile);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

   
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteData(@PathVariable int id) {

        Product delete_product = service.getbyId(id);

        if (delete_product != null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchData(@RequestParam String keyword) {

        List<Product> products = service.searchData(keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}
