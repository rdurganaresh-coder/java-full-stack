package leetcode.design.lc_1418_display_table_of_food_orders_in_a_restaurant.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1418_DisplayTableOfFoodOrdersInARestaurant}.
 * Problem: Display Table of Food Orders in a Restaurant - https://leetcode.com/problems/display-table-of-food-orders-in-a-restaurant/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1418_DisplayTableOfFoodOrdersInARestaurantTest {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  orders = [["David","3","Ceviche"],["Corina","10","Beef Burrito"],["David","3","Fried Chicken"],["Carla","5","Water"],["Carla","5","Ceviche"],["Rous","3","Ceviche"]]
        // Output: [["Table","Beef Burrito","Ceviche","Fried Chicken","Water"],["3","0","2","1","0"],["5","0","1","0","1"],["10","1","0","0","0"]]
        List<List<String>> orders = new ArrayList<>(List.of(List.of("David", "3", "Ceviche"), List.of("Corina", "10", "Beef Burrito"), List.of("David", "3", "Fried Chicken"), List.of("Carla", "5", "Water"), List.of("Carla", "5", "Ceviche"), List.of("Rous", "3", "Ceviche")));
        List<List<String>> expected = List.of(List.of("Table", "Beef Burrito", "Ceviche", "Fried Chicken", "Water"), List.of("3", "0", "2", "1", "0"), List.of("5", "0", "1", "0", "1"), List.of("10", "1", "0", "0", "0"));

        List<List<String>> actual = Solution1418_DisplayTableOfFoodOrdersInARestaurant.displayTable(orders);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  orders = [["James","12","Fried Chicken"],["Ratesh","12","Fried Chicken"],["Amadeus","12","Fried Chicken"],["Adam","1","Canadian Waffles"],["Brianna","1","Canadian Waffles"]]
        // Output: [["Table","Canadian Waffles","Fried Chicken"],["1","2","0"],["12","0","3"]]
        List<List<String>> orders = new ArrayList<>(List.of(List.of("James", "12", "Fried Chicken"), List.of("Ratesh", "12", "Fried Chicken"), List.of("Amadeus", "12", "Fried Chicken"), List.of("Adam", "1", "Canadian Waffles"), List.of("Brianna", "1", "Canadian Waffles")));
        List<List<String>> expected = List.of(List.of("Table", "Canadian Waffles", "Fried Chicken"), List.of("1", "2", "0"), List.of("12", "0", "3"));

        List<List<String>> actual = Solution1418_DisplayTableOfFoodOrdersInARestaurant.displayTable(orders);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  orders = [["Laura","2","Bean Burrito"],["Jhon","2","Beef Burrito"],["Melissa","2","Soda"]]
        // Output: [["Table","Bean Burrito","Beef Burrito","Soda"],["2","1","1","1"]]
        List<List<String>> orders = new ArrayList<>(List.of(List.of("Laura", "2", "Bean Burrito"), List.of("Jhon", "2", "Beef Burrito"), List.of("Melissa", "2", "Soda")));
        List<List<String>> expected = List.of(List.of("Table", "Bean Burrito", "Beef Burrito", "Soda"), List.of("2", "1", "1", "1"));

        List<List<String>> actual = Solution1418_DisplayTableOfFoodOrdersInARestaurant.displayTable(orders);

        assertEquals(expected, actual);
    }
}
