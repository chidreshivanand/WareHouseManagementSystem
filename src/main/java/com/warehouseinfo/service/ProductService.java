package com.warehouseinfo.service;

import com.warehouseinfo.entity.Product;

public interface ProductService {

	public void addproduct(Product product);
	public Product getProduct(Integer id);
	public void deleteProduct(Integer id);
}
