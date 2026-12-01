package com.example.ecommerce.cart;

import com.example.ecommerce.product.Product;
import jakarta.persistence.*;

@Entity
@Table(name="carts")
public class Cart {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false,unique=true) private com.example.ecommerce.user.User user;
 protected Cart(){} public Cart(com.example.ecommerce.user.User user){this.user=user;} public Long getId(){return id;} public com.example.ecommerce.user.User getUser(){return user;}
}
