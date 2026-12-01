package com.example.ecommerce.order;

import com.example.ecommerce.product.Product;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="order_items")
public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="order_id",nullable=false) private Order order;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="product_id",nullable=false) private Product product;
 @Column(name="product_name",nullable=false,length=180) private String productName;
 @Column(name="unit_price",nullable=false,precision=12,scale=2) private BigDecimal unitPrice;
 @Column(nullable=false) private int quantity;
 protected OrderItem(){} public OrderItem(Order order,Product product,String productName,BigDecimal unitPrice,int quantity){this.order=order;this.product=product;this.productName=productName;this.unitPrice=unitPrice;this.quantity=quantity;} public Long getId(){return id;} public String getProductName(){return productName;} public BigDecimal getUnitPrice(){return unitPrice;} public int getQuantity(){return quantity;}
}
