package leetcode.arrays.lc_1333_filter_restaurants_by_vegan_friendly_price_and_distance.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1}.
 * Problem: Filter Restaurants by Vegan-Friendly, Price and Distance - https://leetcode.com/problems/filter-restaurants-by-vegan-friendly-price-and-distance/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1Test {

    private final Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1 solution = new Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  restaurants = [[1,4,1,40,10],[2,8,0,50,5],[3,8,1,30,4],[4,10,0,10,3],[5,1,1,15,1]], veganFriendly = 1, maxPrice = 50, maxDistance = 10
        // Output: [3,1,5]
        int[][] restaurants = new int[][]{{1, 4, 1, 40, 10}, {2, 8, 0, 50, 5}, {3, 8, 1, 30, 4}, {4, 10, 0, 10, 3}, {5, 1, 1, 15, 1}};
        int veg = 1;
        int price = 50;
        int distance = 10;
        List<Integer> expected = List.of(3, 1, 5);

        List<Integer> actual = solution.filterRestaurants(restaurants, veg, price, distance);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  restaurants = [[1,4,1,40,10],[2,8,0,50,5],[3,8,1,30,4],[4,10,0,10,3],[5,1,1,15,1]], veganFriendly = 0, maxPrice = 50, maxDistance = 10
        // Output: [4,3,2,1,5]
        int[][] restaurants = new int[][]{{1, 4, 1, 40, 10}, {2, 8, 0, 50, 5}, {3, 8, 1, 30, 4}, {4, 10, 0, 10, 3}, {5, 1, 1, 15, 1}};
        int veg = 0;
        int price = 50;
        int distance = 10;
        List<Integer> expected = List.of(4, 3, 2, 1, 5);

        List<Integer> actual = solution.filterRestaurants(restaurants, veg, price, distance);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  restaurants = [[1,4,1,40,10],[2,8,0,50,5],[3,8,1,30,4],[4,10,0,10,3],[5,1,1,15,1]], veganFriendly = 0, maxPrice = 30, maxDistance = 3
        // Output: [4,5]
        int[][] restaurants = new int[][]{{1, 4, 1, 40, 10}, {2, 8, 0, 50, 5}, {3, 8, 1, 30, 4}, {4, 10, 0, 10, 3}, {5, 1, 1, 15, 1}};
        int veg = 0;
        int price = 30;
        int distance = 3;
        List<Integer> expected = List.of(4, 5);

        List<Integer> actual = solution.filterRestaurants(restaurants, veg, price, distance);

        assertEquals(expected, actual);
    }
}
