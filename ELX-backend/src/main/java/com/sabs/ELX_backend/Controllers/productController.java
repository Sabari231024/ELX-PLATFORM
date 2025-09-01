package com.sabs.ELX_backend.Controllers;
import java.util.List;

import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sabs.ELX_backend.Models.Product;
import com.sabs.ELX_backend.services.productService;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class productController {
    @Autowired
    private productService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){ //ResponseEntity helps to send the status code to the client
        return  new ResponseEntity<>(service.getAllProducts(),HttpStatus.OK);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id){
        Product product = service.getProductById(id);
        if(product != null)
            return new ResponseEntity<>(product,HttpStatus.OK);
        else{ 
        return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
    }
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product,
                                        @RequestPart MultipartFile imageFile){ // ? tells that you ain't sure about the DataType
    // Request part is different form request body as in instead of getting the entire body it takes in parts
    // we store teh image as multipart file
    try{
    Product prod = service.addProduct(product,imageFile);
    return new ResponseEntity<>(prod,HttpStatus.CREATED);
    }
    catch(Exception e)
    {
        return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
@GetMapping("/product/{productId}/image")
public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){
    Product product = service.getProductById(productId);
    byte[] imageFile = product.getImageData();
    return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(imageFile);

}
@PutMapping("/product/{id}")
public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product,@RequestPart MultipartFile imageFile){
        Product prod = null;                                                    
        try {
        Product prod = service.updateProduct(id,product,imageFile);
        }
        catch(IOException e)
        {
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
        }
        if(prod!=null)
        {
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id)
    {   
        Product produc = service.getProductById(id);
        if(produc!=null)
        {
            service.deleteProduct(id);
        return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Product not found",HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword)
    {
        List<Product> products = service.searchProducts(keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
}
