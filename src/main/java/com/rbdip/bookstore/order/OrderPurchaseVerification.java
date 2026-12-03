package com.rbdip.bookstore.order;

import com.rbdip.bookstore.review.PurchaseVerification;
import org.springframework.stereotype.Component;

@Component
public class OrderPurchaseVerification implements PurchaseVerification {

    private final OrderItemRepository orderItemRepository;

    public OrderPurchaseVerification(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public boolean hasPurchaseForProduct(Long productId) {
        return orderItemRepository.existsForProduct(productId);
    }
}
