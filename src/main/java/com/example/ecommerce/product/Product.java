package com.example.ecommerce.product;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name="products", indexes=@Index(name="idx_products_active_name", columnList="active,name"))
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=180) private String name;
    @Column(columnDefinition="TEXT") private String description;
    @Column(nullable=false,unique=true,length=80) private String sku;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
    @Column(name="stock_quantity",nullable=false) private int stockQuantity;
    @Column(nullable=false) private boolean active=true;
    @Version @Column(nullable=false) private Long version=0L;
    @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt=Instant.now();
    protected Product() {}
    public Product(String name,String description,String sku,BigDecimal price,int stockQuantity){this.name=name;this.description=description;this.sku=sku;this.price=price;this.stockQuantity=stockQuantity;}
    public void update(String name,String description,String sku,BigDecimal price,int stockQuantity,boolean active){this.name=name;this.description=description;this.sku=sku;this.price=price;this.stockQuantity=stockQuantity;this.active=active;}
    public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;} public String getSku(){return sku;} public BigDecimal getPrice(){return price;} public int getStockQuantity(){return stockQuantity;} public boolean isActive(){return active;} public Instant getCreatedAt(){return createdAt;}
    public void reduceStock(int quantity){if(quantity>stockQuantity)throw new IllegalStateException("Insufficient stock for product: "+name); stockQuantity-=quantity;}
}
