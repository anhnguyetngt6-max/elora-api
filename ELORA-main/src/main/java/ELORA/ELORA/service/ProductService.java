package ELORA.ELORA.service;

import ELORA.ELORA.entity.Product;
import ELORA.ELORA.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAll(){
        return productRepository.findAll();
    }

    public Product create(Product product){
        return productRepository.save(product);
    }

    public void delete(Long id){
        productRepository.deleteById(id);
    }

    public List<Product> search(String keyword){
        return productRepository.findByNameContaining(keyword);
    }

    public List<Product> filter(double min, double max){
        return productRepository.findByPriceBetween(min, max);
    }
}