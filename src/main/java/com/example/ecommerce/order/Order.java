package com.example.ecommerce.order;

import com.example.ecommerce.user.User;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="orders",indexes=@Index(name="idx_orders_user_created",columnList="user_id,created_at"))
public class Order {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) private User user;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private OrderStatus status=OrderStatus.PENDING;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal total;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt=Instant.now();
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderItem> items=new ArrayList<>();
 protected Order(){} public Order(User user,BigDecimal total){this.user=user;this.total=total;} public void addItem(OrderItem item){items.add(item);} public Long getId(){return id;} public User getUser(){return user;} public OrderStatus getStatus(){return status;} public BigDecimal getTotal(){return total;} public Instant getCreatedAt(){return createdAt;} public List<OrderItem> getItems(){return items;}
}
