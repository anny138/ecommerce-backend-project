package com.ananya.ecommerceapp.service;
import com.ananya.ecommerceapp.entity.Product;
import com.ananya.ecommerceapp.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class ProductService {
  private final ProductRepository productRepository;
  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }
  public Product create(Product p) { 
	  return productRepository.save(p); 
	  }
  public List<Product> list() { 
	  return productRepository.findAll(); 
	  }
  public Optional<Product> get(Long id) { 
	  return productRepository.findById(id); 
	  }
  public Product update(Product p) {
	  return productRepository.save(p); 
	  }
  public void delete(Long id) { 
	  productRepository.deleteById(id);
	  }
}
