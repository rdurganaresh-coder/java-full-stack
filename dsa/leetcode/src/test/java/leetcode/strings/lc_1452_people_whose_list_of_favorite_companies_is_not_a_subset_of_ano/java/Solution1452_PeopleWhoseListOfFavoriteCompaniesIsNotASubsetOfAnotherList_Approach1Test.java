package leetcode.strings.lc_1452_people_whose_list_of_favorite_companies_is_not_a_subset_of_ano.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1}.
 * Problem: People Whose List of Favorite Companies Is Not a Subset of Another List - https://leetcode.com/problems/people-whose-list-of-favorite-companies-is-not-a-subset-of-another-list/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1Test {

    private final Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1 solution = new Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  favoriteCompanies = [["leetcode","google","facebook"],["google","microsoft"],["google","facebook"],["google"],["amazon"]]
        // Output: [0,1,4]
        List<List<String>> favoriteCompanies = new ArrayList<>(List.of(List.of("leetcode", "google", "facebook"), List.of("google", "microsoft"), List.of("google", "facebook"), List.of("google"), List.of("amazon")));
        List<Integer> expected = List.of(0, 1, 4);

        List<Integer> actual = solution.peopleIndexes(favoriteCompanies);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  favoriteCompanies = [["leetcode","google","facebook"],["leetcode","amazon"],["facebook","google"]]
        // Output: [0,1]
        List<List<String>> favoriteCompanies = new ArrayList<>(List.of(List.of("leetcode", "google", "facebook"), List.of("leetcode", "amazon"), List.of("facebook", "google")));
        List<Integer> expected = List.of(0, 1);

        List<Integer> actual = solution.peopleIndexes(favoriteCompanies);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  favoriteCompanies = [["leetcode"],["google"],["facebook"],["amazon"]]
        // Output: [0,1,2,3]
        List<List<String>> favoriteCompanies = new ArrayList<>(List.of(List.of("leetcode"), List.of("google"), List.of("facebook"), List.of("amazon")));
        List<Integer> expected = List.of(0, 1, 2, 3);

        List<Integer> actual = solution.peopleIndexes(favoriteCompanies);

        assertEquals(expected, actual);
    }
}
