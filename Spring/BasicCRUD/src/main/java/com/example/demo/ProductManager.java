package com.example.demo;

import java.util.List;
import java.util.Optional;

public interface ProductManager  // service layer
{
	void addProduct(Product p);
	List<Product> getProducts();
	void delete(int id);
	void update(Product product,int id);
	Optional<Product> getProduct(int id);//optional deals with null value it cannot be null it can be empty so there is no risk of nullpointerException
	List<Product> getSelected(String cat);
}
