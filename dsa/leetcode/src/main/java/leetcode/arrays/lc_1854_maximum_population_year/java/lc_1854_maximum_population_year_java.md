<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1854 — Maximum Population Year

### *Arrays, Hashing & Greedy · Array, Counting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1854** | 🟢 Easy | Array, Counting, Prefix Sum | [`Solution1854_MaximumPopulationYear.java`](./Solution1854_MaximumPopulationYear.java) | [Open Problem](https://leetcode.com/problems/maximum-population-year/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `logs` where each `logs[i] = [birth_i, death_i]` indicates the birth and death years of the `i^th` person.

The **population** of some year `x` is the number of people alive during that year. The `i^th` person is counted in year `x`'s population if `x` is in the **inclusive** range `[birth_i, death_i - 1]`. Note that the person is **not** counted in the year that they die.

Return _the**earliest** year with the **maximum population**_.

**Example 1:**
    
    
    **Input:** logs = [[1993,1999],[2000,2010]]
    **Output:** 1993
    **Explanation:** The maximum population is 1, and 1993 is the earliest year with this population.
    

**Example 2:**
    
    
    **Input:** logs = [[1950,1961],[1960,1971],[1970,1981]]
    **Output:** 1960
    **Explanation:** 
    The maximum population is 2, and it had happened in years 1960 and 1970.
    The earlier year between them is 1960.

**Constraints:**

  * `1 <= logs.length <= 100`
  * `1950 <= birth_i < death_i <= 2050`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Deep explanation  — [`Solution1854_MaximumPopulationYear.java`](./Solution1854_MaximumPopulationYear.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**Line-by-line explanation:**

1.  `int minYear = 1950;`
    * We determine the minimum year to be taken into account (taken from the constraints of the task).
2. `int maxYear = 2050;`
    * We determine the maximum year that we will take into account (taken from the constraints of the task).
3. `int yearsCount = maxYear - minYear + 1;`
    * Calculate the total number of years in the range under consideration.  This is necessary to determine the size of arrays.
4.  `int[] populationChanges = new int[yearsCount];`
    * Creating a 'populationChanges` array that will store population changes in each year.  For example, `populationChanges[0]` will store the population change in 1950, `populationChanges[1] - in 1951, etc.
5.  `for (int[] log : logs) {`
    * We start a cycle that iterates through all birth and death records in the `logs` array.
6.  `populationChanges[log[0] - minYear]++;`
    * Increasing the value in the `populationChanges` array at the position corresponding to the year of birth.  `log[0]` is the year of birth.  `log[0] - minYear` is the index in the `populationChanges` array corresponding to this year.  For example, if `log[0]` is 1960, then the index will be `1960 - 1950 = 10`.  This means that in 1960 the population increased by
1.7. `if (log[1] - minYear < yearsCount) {`
    * **Important border check!** We make sure that the year of death does not exceed the limits of our array of `populationChanges`. Although this is not required in this task due to limitations, it is a good practice to increase the reliability of the code.
8.  `populationChanges[log[1] - minYear]--;`
    * Decrease the value in the `populationChanges` array at the position corresponding to the year of death.  `log[1]` is the year of death.  `log[1] - minYear` is the index in the `populationChanges` array corresponding to this year.  This means that in the year of death, the population decreased by
1.9. `int[] population = new int[yearsCount];`
    * Creating a `population' array that will store the population in each year.
10. `population[0] = populationChanges[0];`
    * Initialize the first element of the `population` array with the value of the first element of the `populationChanges` array.  This is the initial value of the prefix sum.
11. `for (int i = 1; i < yearsCount; i++) {`
    * We start a cycle that iterates through all the years, starting from the second year (index 1).
12. `population[i] = population[i - 1] + populationChanges[i];`
    * Calculate the prefix sum for the current year.  The prefix sum is the sum of all population changes from the beginning to the current year.  `population[i - 1]` is the prefix sum for the previous year.  `populationChanges[i]` is the current year's population change.  The sum of these two values gives us the prefix sum for the current year.
13. `int maxPopulation = population[0];`
    * Initialize the `maxPopulation' variable with the population value in the first year (1950).  This is our initial assumption about the maximum population.
14. `int maxYear = minYear;`
    * Initialize the `maxYear' variable with the value of the first year (1950).  This is our initial year with the maximum population.
15. `for (int i = 1; i < yearsCount; i++) {`
    * We begin a cycle that goes through all the years, starting from the second year.
16. `if (population[i] > maxPopulation) {`
    * Check whether the current year's population (`population[i]`) is larger than the current maximum population (`maxPopulation').
17. `maxPopulation = population[i];`
    * If the population is higher than the maximum in the current year, update the `maxPopulation' value.
18. `maxYear = minYear + i;`
    * If the population is higher than the maximum in the current year, update the `maxYear' value.  'minYear + i` converts the index of the `population` array back to the year.
19. `return maxYear;`
    * After going through all the years, we return the year (`maxYear`) in which the maximum population was reached.

**Key points:**

* **Prefix amount:** The main idea of this solution is to use a prefix sum to calculate the population in each year.
* **Index offset:** It is important to remember that the indexes in the arrays `populationChanges` and `population` are shifted relative to the actual years.  We subtract `minYear` when accessing the elements of these arrays and add `minYear` when converting the index back to the year.
* **Division into stages:** The code is clearly divided into stages, which makes it easier to understand and debug.

_Explanation source: [original post](https://leetcode.com/problems/maximum-population-year/solutions/6707041/)_

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1854_MaximumPopulationYearTest.java`](../../../../../../test/java/leetcode/arrays/lc_1854_maximum_population_year/java/Solution1854_MaximumPopulationYearTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
