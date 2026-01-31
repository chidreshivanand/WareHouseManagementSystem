package com.warehouseinfo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="product_info")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name="Name",nullable = false)
	private String name;
	@Column(name="Tagline")
	private String tagline;
	@Column(name="Price",nullable=false)
	private Integer price;
	
	
	
	public Product() {
		super();
	}
	
	
	public Product(Integer id, String name, String tagline, Integer price) {
		super();
		this.id = id;
		this.name = name;
		this.tagline = tagline;
		this.price = price;
	}


	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTagline() {
		return tagline;
	}
	public void setTagline(String tagline) {
		this.tagline = tagline;
	}
	public Integer getPrice() {
		return price;
	}
	public void setPrice(Integer price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", tagline=" + tagline + ", price=" + price + "]";
	}
	
	
}
