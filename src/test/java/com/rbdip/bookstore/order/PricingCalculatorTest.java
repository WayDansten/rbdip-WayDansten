package com.rbdip.bookstore.order;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class PricingCalculatorTest {

    private final PricingCalculator calculator = new PricingCalculator();

    @Test
    void doesNotApplyBulkDiscountAtTenItems() {
        BigDecimal total = calculate("2.00", 10, "regular", null);

        assertThat(total).isEqualByComparingTo("20.00");
    }

    @Test
    void appliesBulkDiscountAboveTenItems() {
        BigDecimal total = calculate("2.00", 11, "regular", null);

        assertThat(total).isEqualByComparingTo("20.90");
    }

    @Test
    void appliesVipDiscount() {
        BigDecimal total = calculate("100.00", 1, "vip", null);

        assertThat(total).isEqualByComparingTo("90.00");
    }

    @Test
    void appliesWholesaleDiscount() {
        BigDecimal total = calculate("100.00", 1, "wholesale", null);

        assertThat(total).isEqualByComparingTo("85.00");
    }

    @Test
    void appliesFlatCouponAndClampsNegativeTotalToZero() {
        BigDecimal total = calculate("5.00", 1, "regular", "SAVE10");

        assertThat(total).isEqualByComparingTo("0.00");
    }

    @Test
    void appliesPercentageCoupon() {
        BigDecimal total = calculate("100.00", 1, "regular", "SAVE20PERCENT");

        assertThat(total).isEqualByComparingTo("80.00");
    }

    @Test
    void doesNotApplyExpensiveOrderDiscountAtOneThousand() {
        BigDecimal total = calculate("1000.00", 1, "regular", null);

        assertThat(total).isEqualByComparingTo("1000.00");
    }

    @Test
    void appliesExpensiveOrderDiscountAboveOneThousand() {
        BigDecimal total = calculate("1001.00", 1, "regular", null);

        assertThat(total).isEqualByComparingTo("980.98");
    }

    @Test
    void roundsHalfUpToTwoDecimalPlaces() {
        BigDecimal total = calculate("0.005", 1, "regular", null);

        assertThat(total).isEqualByComparingTo("0.01");
    }

    @Test
    void returnsZeroForAnEmptyOrder() {
        BigDecimal total = calculator.calculateOrderTotal(List.of(), "regular", null);

        assertThat(total).isEqualByComparingTo("0.00");
    }

    private BigDecimal calculate(String price, int quantity, String customerType, String couponCode) {
        return calculator.calculateOrderTotal(
                List.of(new PricingCalculator.LineItem(new BigDecimal(price), quantity)),
                customerType,
                couponCode);
    }
}