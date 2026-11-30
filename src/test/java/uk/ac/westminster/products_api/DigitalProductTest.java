package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    // Valid rate (inside range)
    @Test
    void shouldApplyDiscountWhenRateIsValid() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    // Lower boundary: 0 (accepted)
    @Test
    void shouldApplyDiscountWhenRateIsZero() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        ebook.applyDiscount(0.0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    // Upper boundary: 0.20 (accepted)
    @Test
    void shouldApplyDiscountWhenRateIsTwentyPercent() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    // Just below lower boundary: -0.01 (rejected)
    @Test
    void shouldRejectNegativeDiscountRate() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    // Just above upper boundary: 0.21 (rejected)
    @Test
    void shouldRejectDiscountRateAboveTwentyPercent() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
    }

    // State unchanged after rejected discount
    @Test
    void shouldKeepOriginalPriceWhenDiscountIsRejected() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}
