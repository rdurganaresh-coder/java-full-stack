package leetcode.graphs.lc_2115_find_all_possible_recipes_from_given_supplies.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1}.
 * Problem: Find All Possible Recipes from Given Supplies - https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1Test {

    private final Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1 solution = new Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  recipes = ["bread"], ingredients = [["yeast","flour"]], supplies = ["yeast","flour","corn"]
        // Output: ["bread"]
        String[] recipes = new String[]{"bread"};
        List<List<String>> ingredients = new ArrayList<>(List.of(List.of("yeast", "flour")));
        String[] supplies = new String[]{"yeast", "flour", "corn"};
        List<String> expected = List.of("bread");

        List<String> actual = solution.findAllRecipes(recipes, ingredients, supplies);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  recipes = ["bread","sandwich"], ingredients = [["yeast","flour"],["bread","meat"]], supplies = ["yeast","flour","meat"]
        // Output: ["bread","sandwich"]
        String[] recipes = new String[]{"bread", "sandwich"};
        List<List<String>> ingredients = new ArrayList<>(List.of(List.of("yeast", "flour"), List.of("bread", "meat")));
        String[] supplies = new String[]{"yeast", "flour", "meat"};
        List<String> expected = List.of("bread", "sandwich");

        List<String> actual = solution.findAllRecipes(recipes, ingredients, supplies);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  recipes = ["bread","sandwich","burger"], ingredients = [["yeast","flour"],["bread","meat"],["sandwich","meat","bread"]], supplies = ["yeast","flour","meat"]
        // Output: ["bread","sandwich","burger"]
        String[] recipes = new String[]{"bread", "sandwich", "burger"};
        List<List<String>> ingredients = new ArrayList<>(List.of(List.of("yeast", "flour"), List.of("bread", "meat"), List.of("sandwich", "meat", "bread")));
        String[] supplies = new String[]{"yeast", "flour", "meat"};
        List<String> expected = List.of("bread", "sandwich", "burger");

        List<String> actual = solution.findAllRecipes(recipes, ingredients, supplies);

        assertSameElements(expected, actual);
    }

    // ---- helper: "any order" answers. Top-level order is always ignored; if the strict check fails, inner order is ignored too ----
    private static void assertSameElements(Object expected, Object actual) {
        if (canonicalSorted(expected, false).equals(canonicalSorted(actual, false))) return;
        assertEquals(canonicalSorted(expected, true), canonicalSorted(actual, true));
    }

    private static List<String> canonicalSorted(Object container, boolean sortInner) {
        List<String> out = children(container, sortInner);
        Collections.sort(out);
        return out;
    }

    private static List<String> children(Object container, boolean sortInner) {
        List<String> out = new ArrayList<>();
        if (container instanceof Collection) {
            for (Object e : (Collection<?>) container) out.add(canonical(e, sortInner));
        } else if (container != null && container.getClass().isArray()) {
            for (int i = 0; i < Array.getLength(container); i++) out.add(canonical(Array.get(container, i), sortInner));
        }
        return out;
    }

    private static String canonical(Object e, boolean sortInner) {
        if (e instanceof Collection || (e != null && e.getClass().isArray())) {
            List<String> parts = children(e, sortInner);
            if (sortInner) Collections.sort(parts);
            return parts.toString();
        }
        return String.valueOf(e);
    }
}
