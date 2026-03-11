package ELORA.ELORA.controller;

import ELORA.ELORA.entity.Product;
import ELORA.ELORA.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAll(){
        return productService.getAll();
    }

    @PostMapping
    public Product create(@RequestBody Product product){
        return productService.create(product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        productService.delete(id);
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword){
        return productService.search(keyword);
    }

    @GetMapping("/filter")
    public List<Product> filter(@RequestParam double min,
                                @RequestParam double max){
        return productService.filter(min,max);
    }
}