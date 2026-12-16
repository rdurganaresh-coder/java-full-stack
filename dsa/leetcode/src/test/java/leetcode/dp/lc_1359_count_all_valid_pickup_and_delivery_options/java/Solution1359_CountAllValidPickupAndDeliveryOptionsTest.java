package leetcode.dp.lc_1359_count_all_valid_pickup_and_delivery_options.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1359_CountAllValidPickupAndDeliveryOptions}.
 * Problem: Count All Valid Pickup and Delivery Options - https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1359_CountAllValidPickupAndDeliveryOptionsTest {

    private final Solution1359_CountAllValidPickupAndDeliveryOptions solution = new Solution1359_CountAllValidPickupAndDeliveryOptions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.countOrders(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 6
        int n = 2;
        int expected = 6;

        int actual = solution.countOrders(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3
        // Output: 90
        int n = 3;
        int expected = 90;

        int actual = solution.countOrders(n);

        assertEquals(expected, actual);
    }
}
