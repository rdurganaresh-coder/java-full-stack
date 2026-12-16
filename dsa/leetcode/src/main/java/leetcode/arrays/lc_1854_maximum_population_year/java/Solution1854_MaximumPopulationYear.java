package leetcode.arrays.lc_1854_maximum_population_year.java;

// Problem: Maximum Population Year
// Approach 1/1: ✅ Deep explanation 
// Source: https://leetcode.com/problems/maximum-population-year/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1854 - Maximum Population Year (Easy)
 *
 * You are given a 2D integer array logs where each logs[i] = [birth_i, death_i] indicates the birth and
 * death years of the i^th person.
 *
 * The population of some year x is the number of people alive during that year. The i^th person is counted
 * in year x's population if x is in the inclusive range [birth_i, death_i - 1]. Note that the person is not
 * counted in the year that they die.
 *
 * Return the earliest year with the maximum population.
 *
 * Example 1:
 *
 * Input: logs = [[1993,1999],[2000,2010]]
 * Output: 1993
 * Explanation: The maximum population is 1, and 1993 is the earliest year with this population.
 *
 * Example 2:
 *
 * Input: logs = [[1950,1961],[1960,1971],[1970,1981]]
 * Output: 1960
 * Explanation:
 * The maximum population is 2, and it had happened in years 1960 and 1970.
 * The earlier year between them is 1960.
 *
 * Constraints:
 *
 * - 1 <= logs.length <= 100
 *
 * - 1950 <= birth_i < death_i <= 2050
 */
public class Solution1854_MaximumPopulationYear {
    public int maximumPopulation(int[][] logs) {
        int minYear = 1950; // 1. Minimum year
        int maxYear = 2050; // 2. Maximum year
        int yearsCount = maxYear - minYear + 1; // 3. + 1 includes the year maxYear in the total number of years.

        int[] populationChanges = new int[yearsCount]; // 4. Array for population changes

        // 5. Filling in the array with population changes
        for (int[] log : logs) {
            populationChanges[log[0] - minYear]++; // 6. Increment by birth year
            if (log[1] - minYear < yearsCount) { // 7. Checking boundaries
                populationChanges[log[1] - minYear]--; // 8. Decrease in the year of death
            }
        }

        // 9. Calculate the prefix sum
        int[] population = new int[yearsCount]; // 10. Array for the population in each year
        population[0] = populationChanges[0]; // 11. The initial value of the prefix sum
        for (int i = 1; i < yearsCount; i++) { // 12. Cycle for the prefix sum
            population[i] = population[i - 1] + populationChanges[i]; // 13. Calculation of the prefix sum
        }

        // 14. We find the year with the maximum population
        int maxPopulation = population[0]; // 15. Initial maximum population
        int maxYear = minYear; // 16. The initial year with the maximum population

        for (int i = 1; i < yearsCount; i++) { // 17. Cycle to find the maximum
            if (population[i] > maxPopulation) { // 18. If the current population is greater than the maximum
                maxPopulation = population[i]; // 19. Updating the maximum
                maxYear = minYear + i; // 20. We update the maximum year 
            }
        }

        return maxYear; // 21. We return the year with the maximum population
    }
}
