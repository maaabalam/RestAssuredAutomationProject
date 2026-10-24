package com.api.models.response;

import java.util.List;

public class CartResponse {
	private int id;
	private List<CartProduct> products;
	private double total;
	private double discountedTotal;
	private int userId;
	private int totalProducts;
	private int totalQuantity;

	public CartResponse() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<CartProduct> getProducts() {
		return products;
	}

	public void setProducts(List<CartProduct> products) {
		this.products = products;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public double getDiscountedTotal() {
		return discountedTotal;
	}

	public void setDiscountedTotal(double discountedTotal) {
		this.discountedTotal = discountedTotal;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getTotalProducts() {
		return totalProducts;
	}

	public void setTotalProducts(int totalProducts) {
		this.totalProducts = totalProducts;
	}

	public int getTotalQuantity() {
		return totalQuantity;
	}

	public void setTotalQuantity(int totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public static class CartProduct {
		private int id;
		private int productId;
		private String title;
		private double price;
		private int quantity;
		private double total;
		private double discountPercentage;
		private double discountedTotal;
		private String thumbnail;

		public CartProduct() {
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public int getProductId() {
			return productId;
		}

		public void setProductId(int productId) {
			this.productId = productId;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
		}

		public int getQuantity() {
			return quantity;
		}

		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}

		public double getTotal() {
			return total;
		}

		public void setTotal(double total) {
			this.total = total;
		}

		public double getDiscountPercentage() {
			return discountPercentage;
		}

		public void setDiscountPercentage(double discountPercentage) {
			this.discountPercentage = discountPercentage;
		}

		public double getDiscountedTotal() {
			return discountedTotal;
		}

		public void setDiscountedTotal(double discountedTotal) {
			this.discountedTotal = discountedTotal;
		}

		public String getThumbnail() {
			return thumbnail;
		}

		public void setThumbnail(String thumbnail) {
			this.thumbnail = thumbnail;
		}
	}
}