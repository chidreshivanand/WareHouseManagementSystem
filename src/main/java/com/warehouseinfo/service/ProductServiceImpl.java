package com.warehouseinfo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouseinfo.entity.Product;
import com.warehouseinfo.repository.ProductRepository;
@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	ProductRepository productrepo;

	@Override
	public void addproduct(Product product) {
		productrepo.save(product);
	}

	@Override
	public Product getProduct(Integer id) {
		Optional<Product> p=productrepo.findById(id);
		if(p.isPresent())
		{
			return p.get();
		}
		else
		{
			throw new RuntimeException("product not found");
		}
		 //return productrepo.findById(id)
		         //   .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
	}

	@Override
	public void deleteProduct(Integer id) {
		productrepo.deleteById(id);
		
	}

}
