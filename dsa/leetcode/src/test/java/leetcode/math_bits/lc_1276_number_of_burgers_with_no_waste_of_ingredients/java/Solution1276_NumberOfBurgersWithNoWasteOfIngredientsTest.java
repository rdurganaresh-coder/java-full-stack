package leetcode.math_bits.lc_1276_number_of_burgers_with_no_waste_of_ingredients.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1276_NumberOfBurgersWithNoWasteOfIngredients}.
 * Problem: Number of Burgers with No Waste of Ingredients - https://leetcode.com/problems/number-of-burgers-with-no-waste-of-ingredients/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1276_NumberOfBurgersWithNoWasteOfIngredientsTest {

    private final Solution1276_NumberOfBurgersWithNoWasteOfIngredients solution = new Solution1276_NumberOfBurgersWithNoWasteOfIngredients();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tomatoSlices = 16, cheeseSlices = 7
        // Output: [1,6]
        int tomatoSlices = 16;
        int cheeseSlices = 7;
        List<Integer> expected = List.of(1, 6);

        List<Integer> actual = solution.numOfBurgers(tomatoSlices, cheeseSlices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tomatoSlices = 17, cheeseSlices = 4
        // Output: []
        int tomatoSlices = 17;
        int cheeseSlices = 4;
        List<Integer> expected = List.of();

        List<Integer> actual = solution.numOfBurgers(tomatoSlices, cheeseSlices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tomatoSlices = 4, cheeseSlices = 17
        // Output: []
        int tomatoSlices = 4;
        int cheeseSlices = 17;
        List<Integer> expected = List.of();

        List<Integer> actual = solution.numOfBurgers(tomatoSlices, cheeseSlices);

        assertEquals(expected, actual);
    }
}
