<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1395 — Count Number of Teams

### *Trees & Tries · Array, Dynamic Programming, Binary Indexed Tree, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1395** | 🟡 Medium | Array, Dynamic Programming, Binary Indexed Tree, Segment Tree | [`Solution1395_CountNumberOfTeams_Approach1.java`](./Solution1395_CountNumberOfTeams_Approach1.java) · [`Solution1395_CountNumberOfTeams_Approach2.java`](./Solution1395_CountNumberOfTeams_Approach2.java) · [`Solution1395_CountNumberOfTeams_Approach3.java`](./Solution1395_CountNumberOfTeams_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-number-of-teams/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` soldiers standing in a line. Each soldier is assigned a **unique** `rating` value.

You have to form a team of 3 soldiers amongst them under the following rules:

  * Choose 3 soldiers with index (`i`, `j`, `k`) with rating (`rating[i]`, `rating[j]`, `rating[k]`).
  * A team is valid if: (`rating[i] < rating[j] < rating[k]`) or (`rating[i] > rating[j] > rating[k]`) where (`0 <= i < j < k < n`).



Return the number of teams you can form given the conditions. (soldiers can be part of multiple teams).

**Example 1:**
    
    
    **Input:** rating = [2,5,3,4,1]
    **Output:** 3
    **Explanation:** We can form three teams given the conditions. (2,3,4), (5,4,1), (5,3,1). 
    

**Example 2:**
    
    
    **Input:** rating = [2,1,3]
    **Output:** 0
    **Explanation:** We can't form any team given the conditions.
    

**Example 3:**
    
    
    **Input:** rating = [1,2,3,4]
    **Output:** 4
    

**Constraints:**

  * `n == rating.length`
  * `3 <= n <= 1000`
  * `1 <= rating[i] <= 10^5`
  * All the integers in `rating` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1395_CountNumberOfTeams_Approach1.java`](./Solution1395_CountNumberOfTeams_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Overview**

The problem presents a scenario involving a line of soldiers, each with a unique rating. The task is to form teams under specific conditions:

1. **Team Composition:**
   - Each team must consist of exactly 3 soldiers.

2. **Selection Criteria:**
   - The soldiers in a team must be chosen from left to right in the line.
   - This means if we select soldiers at positions i, j, and k, then i < j < k must be true.

3. **Rating Requirements:**
   - The ratings of the selected soldiers must follow one of two patterns:
     a) Strictly increasing: rating[i] < rating[j] < rating[k]
     b) Strictly decreasing: rating[i] > rating[j] > rating[k]

4. **Multiple Team Participation:**
   - A soldier can be part of multiple teams.

5. **Goal:**
   - Count the total number of valid teams that can be formed following these rules.

**Key Considerations:**
- The order of soldiers in the line is crucial and cannot be changed.
- The uniqueness of ratings ensures no two soldiers have the same rating.
- We need to consider both ascending and descending rating patterns.
- The same trio of soldiers should not be counted twice (once for ascending and once for descending).

**Constraints:**
- The number of soldiers (n) is between 3 and 1000.
- Each rating is a positive integer not exceeding 10^5.
- All ratings are unique.

The challenge lies in efficiently counting all valid teams without explicitly forming each team, especially for larger inputs where a brute-force approach would be time-consuming.

---
**Binary Index Tree**

**Intuition**

The problem asks us to count the number of valid teams of three soldiers that can be formed from a line of soldiers, where each soldier has a unique rating. A valid team must satisfy either an ascending or descending order of ratings, and the soldiers must be in the correct order in the line.

The key insight is that for each soldier, we need to count how many valid pairs of soldiers we can form with this soldier as the middle element. This means we need to find:
1. For ascending order: How many soldiers to the left have a lower rating, and how many to the right have a higher rating.
2. For descending order: How many soldiers to the left have a higher rating, and how many to the right have a lower rating.

The product of these two counts will give us the number of valid teams for each soldier as the middle element. Summing this for all soldiers will give us the total number of valid teams.

**Approach**

1. **Preprocessing**:
   - Create a list of Soldier objects, each containing the rating and original index.
   - Sort this list based on the ratings.
   - Create an index map that maps each soldier\'s original index to their position in the sorted list.

2. **Counting Teams**:
   - Use a Binary Indexed Tree (BIT) or Fenwick Tree to efficiently count the number of soldiers with ratings less than or greater than a given rating.
   - Iterate through the soldiers in their original order.
   - For each soldier, count the number of valid teams they can form as the middle element, both for ascending and descending order.

3. **Binary Indexed Tree (BIT)**:
   - Use a BIT to perform efficient range sum queries and updates.
   - This allows us to count the number of soldiers with ratings less than or greater than a given rating in logarithmic time.

**Pseudo-code** for the approach:

Let\'s go through the main steps in more detail:

1. **Preprocessing**:
   - We create a list of Soldier objects, each containing the rating and the original index of a soldier.
   - We sort this list based on the ratings. This gives us the relative order of soldiers by their ratings.
   - We create an index map that, for each soldier\'s original index, stores their position in the sorted list. This allows us to quickly find out how many soldiers have a lower or higher rating than a given soldier.

2. **Counting Teams**:
   - We use a function `countTeams` to count the number of valid teams for both ascending and descending order.
   - For each soldier (in their original order):
     - We find their rank (position in the sorted list) using the index map.
     - We count how many soldiers to their left have a lower rating (for ascending) or higher rating (for descending).
     - We count how many soldiers to their right have a higher rating (for ascending) or lower rating (for descending).
     - The product of these two counts gives us the number of valid teams with this soldier as the middle element.
     - We add this to our total count of teams.

3. **Binary Indexed Tree (BIT)**:
   - We use a BIT to efficiently perform range sum queries and updates.
   - The BIT is used to keep track of how many soldiers we\'ve seen so far with each rating.
   - The `update` function adds a soldier to the BIT.
   - The `getSum` function counts how many soldiers we\'ve seen so far with a rating less than or equal to a given rating.

The key to the efficiency of this algorithm is the use of the Binary Indexed Tree. It allows us to perform both updates and queries in O(log n) time, which is crucial for the overall time complexity of the algorithm.

**Dry Run**

Let\'s use the example: rating = [2, 5, 3, 4, 1]

1. **Create and sort Soldier objects:**

   | Original Index | 0 | 1 | 2 | 3 | 4 |
   |----------------|---|---|---|---|---|
   | Rating         | 2 | 5 | 3 | 4 | 1 |
   | Sorted Order   | 1 | 5 | 2 | 3 | 4 |
   | Sorted Index   | 0 | 4 | 1 | 2 | 3 |

2. **Create indexMap:**

   | Original Index | 0 | 1 | 2 | 3 | 4 |
   |----------------|---|---|---|---|---|
   | indexMap value | 1 | 4 | 2 | 3 | 0 |

3. **Count ascending teams:**
   We process soldiers in their original order, using the BIT to count smaller elements to the left.

   | Step | Index | Rating | Smaller Left | Larger Right | Teams | BIT Update |
   |------|-------|--------|--------------|--------------|-------|------------|
   | 1    | 0     | 2      | 0            | 3            | 0     | [0,1,0,0,0,0] |
   | 2    | 1     | 5      | 1            | 0            | 0     | [0,1,0,0,0,1] |
   | 3    | 2     | 3      | 1            | 1            | 1     | [0,1,0,1,0,1] |
   | 4    | 3     | 4      | 2            | 0            | 0     | [0,1,0,1,1,1] |
   | 5    | 4     | 1      | 0            | 4            | 0     | [1,1,0,1,1,1] |

   Total ascending teams: 1

4. **Count descending teams:**
   We process soldiers in reverse order, using the BIT to count larger elements to the left.

   | Step | Index | Rating | Larger Left | Smaller Right | Teams | BIT Update |
   |------|-------|--------|-------------|---------------|-------|------------|
   | 1    | 4     | 1      | 0           | 0             | 0     | [0,1,0,0,0,0] |
   | 2    | 3     | 4      | 1           | 1             | 1     | [0,1,0,0,1,0] |
   | 3    | 2     | 3      | 1           | 1             | 1     | [0,1,0,1,1,0] |
   | 4    | 1     | 5      | 3           | 0             | 0     | [0,1,0,1,1,1] |
   | 5    | 0     | 2      | 1           | 1             | 1     | [0,1,1,1,1,1] |

   Total descending teams: 3

5. **Final result:**
   Total teams = Ascending teams + Descending teams = 1 + 3 = 4

This is how we process each soldier, using the BIT to efficiently count the number of valid teams they can form as the middle member. The BIT allows us to quickly query the count of elements to the left that satisfy our condition (smaller for ascending, larger for descending) and update these counts.

The final answer of 4 represents all valid teams: (2,3,4), (5,3,1), (5,4,1), and (5,3,2).

**Complexity**

- **Time complexity: O(n log n)**
  - Sorting the soldiers takes O(n log n) time.
  - We iterate through all soldiers once, and for each soldier, we perform constant number of BIT operations, each taking O(log n) time.
  - Therefore, the overall time complexity is O(n log n).

- **Space complexity: O(n)**
  - We use additional space for the list of soldiers, the index map, and the BIT, each of size O(n).
  - Therefore, the overall space complexity is O(n).

---

**Approach 2**

**Intuition**

This approach for the problem is based on the observation that for each soldier, we can count the number of valid teams they can be a part of by considering them as the middle element of a team.

The key insights are:
1. For each soldier, we need to count how many soldiers to their left have lower and higher ratings.
2. Similarly, we need to count how many soldiers to their right have lower and higher ratings.
3. The number of ascending teams with this soldier as the middle element is the product of lower ratings to the left and higher ratings to the right.
4. The number of descending teams with this soldier as the middle element is the product of higher ratings to the left and lower ratings to the right.
5. By summing these counts for all soldiers, we get the total number of valid teams.

This approach doesn\'t use traditional dynamic programming with memoization, but it does use the principle of breaking down the problem into smaller subproblems and combining their results.

**Approach**

1. **Iterate through all soldiers:**
   - For each soldier, consider them as the potential middle element of a team.

2. **Count smaller and larger elements:**
   - For each soldier, count the number of soldiers with smaller and larger ratings to their left and right.

3. **Calculate teams:**
   - For ascending teams: multiply the count of smaller ratings to the left with larger ratings to the right.
   - For descending teams: multiply the count of larger ratings to the left with smaller ratings to the right.

4. **Sum up all teams:**
   - Add the number of ascending and descending teams for each soldier to get the total count.

**Pseudo-code**

**Dry Run**

Let\'s use the example: rating = [2, 5, 3, 4, 1]

We\'ll go through the process for each soldier:

1. **Soldier with rating 2 (index 0):**
   - Left counts: [] -> [0, 0]
   - Right counts: [5, 3, 4, 1] -> [1, 3]
   - Ascending teams: 0 * 3 = 0
   - Descending teams: 0 * 1 = 0
   - Total teams: 0

2. **Soldier with rating 5 (index 1):**
   - Left counts: [2] -> [1, 0]
   - Right counts: [3, 4, 1] -> [3, 0]
   - Ascending teams: 1 * 0 = 0
   - Descending teams: 0 * 3 = 0
   - Total teams: 0

3. **Soldier with rating 3 (index 2):**
   - Left counts: [2, 5] -> [1, 1]
   - Right counts: [4, 1] -> [1, 1]
   - Ascending teams: 1 * 1 = 1
   - Descending teams: 1 * 1 = 1
   - Total teams: 2

4. **Soldier with rating 4 (index 3):**
   - Left counts: [2, 5, 3] -> [2, 1]
   - Right counts: [1] -> [1, 0]
   - Ascending teams: 2 * 0 = 0
   - Descending teams: 1 * 1 = 1
   - Total teams: 1

5. **Soldier with rating 1 (index 4):**
   - Left counts: [2, 5, 3, 4] -> [0, 4]
   - Right counts: [] -> [0, 0]
   - Ascending teams: 0 * 0 = 0
   - Descending teams: 4 * 0 = 0
   - Total teams: 0

Total teams = 0 + 0 + 2 + 1 + 0 = 3

The final answer of 3 represents all valid teams: (2,3,4), (5,3,1), and (5,4,1).

**Complexity**

- **Time complexity: O(n^2)**
  - We iterate through all n soldiers.
  - For each soldier, we count smaller and larger elements to their left and right, which takes O(n) time.
  - Therefore, the overall time complexity is O(n^2).

- **Space complexity: O(1)**
  - We only use a constant amount of extra space for variables and small arrays.
  - The space complexity is independent of the input size.

This approach trades time complexity for space complexity compared to the Binary Indexed Tree approach. It\'s simpler to implement and uses less space, but it\'s less efficient for larger inputs due to its quadratic time complexity.

---

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-teams/solutions/5542382/)_

```java
import java.util.*;

public class Solution1395_CountNumberOfTeams_Approach1 {

    public int numTeams(int[] rating) {
        int n = rating.length;
        int teams = 0;
        Integer[][] increasingCache = new Integer[n][4];
        Integer[][] decreasingCache = new Integer[n][4];

        // Calculate total teams by considering each soldier as a starting point
        for (int startIndex = 0; startIndex < n; startIndex++) {
            teams +=
            countIncreasingTeams(rating, startIndex, 1, increasingCache) +
            countDecreasingTeams(rating, startIndex, 1, decreasingCache);
        }

        return teams;
    }

    private int countIncreasingTeams(
        int[] rating,
        int currentIndex,
        int teamSize,
        Integer[][] increasingCache
    ) {
        int n = rating.length;

        // Base case: reached end of array
        if (currentIndex == n) return 0;

        // Base case: found a valid team of size 3
        if (teamSize == 3) return 1;

        // Return cached result if available
        if (increasingCache[currentIndex][teamSize] != null) {
            return increasingCache[currentIndex][teamSize];
        }

        int validTeams = 0;

        // Recursively count teams with increasing ratings
        for (int nextIndex = currentIndex + 1; nextIndex < n; nextIndex++) {
            if (rating[nextIndex] > rating[currentIndex]) {
                validTeams +=
                countIncreasingTeams(
                    rating,
                    nextIndex,
                    teamSize + 1,
                    increasingCache
                );
            }
        }

        // Cache and return the result
        return increasingCache[currentIndex][teamSize] = validTeams;
    }

    private int countDecreasingTeams(
        int[] rating,
        int currentIndex,
        int teamSize,
        Integer[][] decreasingCache
    ) {
        int n = rating.length;

        // Base case: reached end of array
        if (currentIndex == n) return 0;

        // Base case: found a valid team of size 3
        if (teamSize == 3) return 1;

        // Return cached result if available
        if (decreasingCache[currentIndex][teamSize] != null) {
            return decreasingCache[currentIndex][teamSize];
        }

        int validTeams = 0;

        // Recursively count teams with decreasing ratings
        for (int nextIndex = currentIndex + 1; nextIndex < n; nextIndex++) {
            if (rating[nextIndex] < rating[currentIndex]) {
                validTeams +=
                countDecreasingTeams(
                    rating,
                    nextIndex,
                    teamSize + 1,
                    decreasingCache
                );
            }
        }

        // Cache and return the result
        return decreasingCache[currentIndex][teamSize] = validTeams;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1395_CountNumberOfTeams_Approach2.java`](./Solution1395_CountNumberOfTeams_Approach2.java)

```java
import java.util.*;

public class Solution1395_CountNumberOfTeams_Approach2 {

    public int numTeams(int[] rating) {
        int n = rating.length;
        int teams = 0;

        // Tables for increasing and decreasing sequences
        int[][] increasingTeams = new int[n][4];
        int[][] decreasingTeams = new int[n][4];

        // Fill the base cases. (Each soldier is a sequence of length 1)
        for (int i = 0; i < n; i++) {
            increasingTeams[i][1] = 1;
            decreasingTeams[i][1] = 1;
        }

        // Fill the tables
        for (int count = 2; count <= 3; count++) {
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (rating[j] > rating[i]) {
                        increasingTeams[j][count] +=
                        increasingTeams[i][count - 1];
                    }
                    if (rating[j] < rating[i]) {
                        decreasingTeams[j][count] +=
                        decreasingTeams[i][count - 1];
                    }
                }
            }
        }

        // Sum up the results (All sequences of length 3)
        for (int i = 0; i < n; i++) {
            teams += increasingTeams[i][3] + decreasingTeams[i][3];
        }

        return teams;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1395_CountNumberOfTeams_Approach3.java`](./Solution1395_CountNumberOfTeams_Approach3.java)

```java
import java.util.*;

public class Solution1395_CountNumberOfTeams_Approach3 {

    public int numTeams(int[] rating) {
        int n = rating.length;
        int teams = 0;

        // Iterate through each soldier as the middle soldier
        for (int mid = 0; mid < n; mid++) {
            int leftSmaller = 0;
            int rightLarger = 0;

            // Count soldiers with smaller rating on the left side of the current soldier
            for (int left = mid - 1; left >= 0; left--) {
                if (rating[left] < rating[mid]) {
                    leftSmaller++;
                }
            }

            // Count soldiers with larger ratings on the right side of the current soldier
            for (int right = mid + 1; right < n; right++) {
                if (rating[right] > rating[mid]) {
                    rightLarger++;
                }
            }

            // Calculate and add the number of ascending rating teams (small-mid-large)
            teams += leftSmaller * rightLarger;

            // Calculate soldiers with larger ratings on the left and smaller ratings on the right
            int leftLarger = mid - leftSmaller;
            int rightSmaller = n - mid - 1 - rightLarger;

            // Calculate and add the number of descending rating teams (large-mid-small)
            teams += leftLarger * rightSmaller;
        }

        // Return the total number of valid teams
        return teams;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1395_CountNumberOfTeams_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1395_count_number_of_teams/java/Solution1395_CountNumberOfTeams_Approach1Test.java)
- [`Solution1395_CountNumberOfTeams_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1395_count_number_of_teams/java/Solution1395_CountNumberOfTeams_Approach2Test.java)
- [`Solution1395_CountNumberOfTeams_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1395_count_number_of_teams/java/Solution1395_CountNumberOfTeams_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
