package com.jsp.hibernate.shopping_cart.dao;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.jsp.hibernate.shapping_cart.entity.Cart;
import com.jsp.hibernate.shapping_cart.entity.Product;
import com.jsp.hibernate.shapping_cart.entity.User;


public class ShoppingCartDao {
	
	Scanner sc =new Scanner(System.in);
	
	public static Session getSession() {
		Configuration cfg = new Configuration().configure()
				.addAnnotatedClass(User.class)
				.addAnnotatedClass(Cart.class)
				.addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		
		return session;
	}
	public void addProduct() {
		
		Product product = new Product();
		
		System.out.println("Enter product Id: ");
		System.out.println(sc.nextInt());
		System.out.println("Enter product Name : ");
		System.out.println(sc.next());
		System.out.println("Enter product Brand: ");
		System.out.println(sc.next());
		System.out.println("Enter product Price: ");
		System.out.println(sc.nextInt());
		
		Session session = getSession();
		Transaction tran = session.beginTransaction();
		
		session.save(product);
		
		tran.commit();
		session.close();		
	}
	public void addUserWithCart() {
		
		User user = new User();
		Cart cart = new Cart();
		
		System.out.println("Enter usr Id: ");
		System.out.println(sc.nextInt());
		System.out.println("Enter user Name : ");
		System.out.println(sc.next());
		System.out.println("Enter user Email: ");
		System.out.println(sc.next());
		System.out.println("Enter user age: ");
		System.out.println(sc.nextInt());
		System.out.println("Enter user city: ");
		System.out.println(sc.next());
		
		
		
		Session session = getSession();
		Transaction tran = session.beginTransaction();
		
		session.save(user);
		session.save(cart);
		
		user.setCart(cart);
		
		tran.commit();
		session.close();
	}
//	public void addProductIntoCart() {
//		//find the product based on the id
//		//write one condition to check if it product exists
//		//find the user based on the id
//		//write one condition to check if the
//		
////		Scanner sc = new Scanner(System.in);
//		Session session = getSession();
//		Transaction tran= session.beginTransaction();
//		
//		System.out.println("Enter Product Id: ");
//		Product existingProduct = session.get(Product.class, sc.nextInt());
//		if (existingProduct != null) {
//			System.out.println("Enter user Id: ");
//			User existUser = session.get(User.class, sc.nextInt());
//			if (existUser != null) {
//				Cart cart = existUser.getCart();
//				List<Product> plist = cart.getProducts();
//				plist.add(existingProduct);
//				session.update(cart);
//			} else {
//				System.out.println("User not found ");
//			}
//		} else {
//				System.out.println("Product not found");
//		}
//		
//		tran.commit();
//		session.close();
//		
//	}
//	
}
