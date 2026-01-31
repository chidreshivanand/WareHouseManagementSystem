package com.warehouseinfo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.warehouseinfo.entity.Product;
import com.warehouseinfo.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	ProductService productservice;
	@PostMapping("/addproduct")
	public String addProduct(@RequestBody Product product)
	{
		productservice.addproduct(product);
		return "product added";
	} 
	@GetMapping("/getProduct/{id}")
	public Product getProduct(@PathVariable("id") int id)
	{
		return productservice.getProduct(id);
	}
	
	@DeleteMapping("/deleteproduct/{id}")
	public void deleteProduct(@PathVariable int id)
	{
		productservice.deleteProduct(id);
	}
}
