package com.jsp.hibernate.shapping_cart;

import java.util.Scanner;

import com.jsp.hibernate.shopping_cart.dao.ShoppingCartDao;

public class App {
public static void main(String[] args) {
	
	Scanner sc =new Scanner(System.in);
	ShoppingCartDao scd =new ShoppingCartDao();
	System.out.println("Select the option:\n1.Add Product\n2.Add User with the Cart");
	
	switch (sc.nextInt()) {
	case 1:scd.addProduct();break;
	case 2:scd.addUserWithCart();break;

	default:
		System.out.println("invalid option selected ");break;
	}
	
}
}
