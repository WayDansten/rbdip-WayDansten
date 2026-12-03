package com.rbdip.bookstore.order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Query("select (count(i) > 0) from OrderItem i where i.product.id = :productId")
    boolean existsForProduct(@Param("productId") Long productId);
}
