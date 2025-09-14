package com.jsp.hibernate.HibernateProject_Demo;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Bike {
	@Id
		private int bikeId;
		private String bikeBarand;
		private String bikeModel;
		private int bikePrice;
		public int getBikeId() {
			return bikeId;
		}
		public void setBikeId(int bikeId) {
			this.bikeId = bikeId;
		}
		public String getBikeBarand() {
			return bikeBarand;
		}
		public void setBikeBarand(String bikeBarand) {
			this.bikeBarand = bikeBarand;
		}
		public String getBikeModel() {
			return bikeModel;
		}
		public void setBikeModel(String bikeModel) {
			this.bikeModel = bikeModel;
		}
		public int getBikePrice() {
			return bikePrice;
		}
		public void setBikePrice(int bikePrice) {
			this.bikePrice = bikePrice;
		}
		
		}
		
		
		
		

