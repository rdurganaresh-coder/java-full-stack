<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3015 — Count the Number of Houses at a Certain Distance I

### *Arrays, Hashing & Greedy · Breadth-First Search, Graph Theory, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3015** | 🟡 Medium | Breadth-First Search, Graph Theory, Prefix Sum | [`Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1.java`](./Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1.java) · [`Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach2.java`](./Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-houses-at-a-certain-distance-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three **positive** integers `n`, `x`, and `y`.

In a city, there exist houses numbered `1` to `n` connected by `n` streets. There is a street connecting the house numbered `i` with the house numbered `i + 1` for all `1 <= i <= n - 1` . An additional street connects the house numbered `x` with the house numbered `y`.

For each `k`, such that `1 <= k <= n`, you need to find the number of **pairs of houses** `(house_1, house_2)` such that the **minimum** number of streets that need to be traveled to reach `house_2` from `house_1` is `k`.

Return _a**1-indexed** array _`result` _of length_`n` _where_`result[k]`_represents the**total** number of pairs of houses such that the **minimum** streets required to reach one house from the other is _`k`.

**Note** that `x` and `y` can be **equal**.

**Example 1:**

![](./images/lc_3015_count_the_number_of_houses_at_a_certain_distance_i_img1.png)
    
    
    **Input:** n = 3, x = 1, y = 3
    **Output:** [6,0,0]
    **Explanation:** Let's look at each pair of houses:
    - For the pair (1, 2), we can go from house 1 to house 2 directly.
    - For the pair (2, 1), we can go from house 2 to house 1 directly.
    - For the pair (1, 3), we can go from house 1 to house 3 directly.
    - For the pair (3, 1), we can go from house 3 to house 1 directly.
    - For the pair (2, 3), we can go from house 2 to house 3 directly.
    - For the pair (3, 2), we can go from house 3 to house 2 directly.
    

**Example 2:**

![](./images/lc_3015_count_the_number_of_houses_at_a_certain_distance_i_img2.png)
    
    
    **Input:** n = 5, x = 2, y = 4
    **Output:** [10,8,2,0,0]
    **Explanation:** For each distance k the pairs are:
    - For k == 1, the pairs are (1, 2), (2, 1), (2, 3), (3, 2), (2, 4), (4, 2), (3, 4), (4, 3), (4, 5), and (5, 4).
    - For k == 2, the pairs are (1, 3), (3, 1), (1, 4), (4, 1), (2, 5), (5, 2), (3, 5), and (5, 3).
    - For k == 3, the pairs are (1, 5), and (5, 1).
    - For k == 4 and k == 5, there are no pairs.
    

**Example 3:**

![](./images/lc_3015_count_the_number_of_houses_at_a_certain_distance_i_img3.png)
    
    
    **Input:** n = 4, x = 1, y = 1
    **Output:** [6,4,2,0]
    **Explanation:** For each distance k the pairs are:
    - For k == 1, the pairs are (1, 2), (2, 1), (2, 3), (3, 2), (3, 4), and (4, 3).
    - For k == 2, the pairs are (1, 3), (3, 1), (2, 4), and (4, 2).
    - For k == 3, the pairs are (1, 4), and (4, 1).
    - For k == 4, there are no pairs.
    

**Constraints:**

  * `2 <= n <= 100`
  * `1 <= x, y <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Brute Force Solution | O(n^2) Time, O(n) Space — [`Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1.java`](./Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Without the extra road between x and y, the distance between two houses i and j is simply |i - j|.

The special road creates a shortcut, so for any pair of houses there are only three meaningful possibilities:
- Travel directly from i to j.
- Travel from i to x, use the special road to y, then go to j.
- Travel from i to y, use the special road to x, then go to j.

The shortest distance for a pair must be one of these three values.

Since we need the number of pairs at each distance, we can examine every pair of houses, compute its shortest possible distance, and update the corresponding count.

To avoid processing the same pair twice, we only consider pairs where i < j. Since the problem counts ordered pairs, both (i, j) and (j, i) contribute to the answer and have the same shortest distance, so we add 2 to the frequency of that distance.

**Approach**

The key observation is that for every pair of houses (i,j) there are three possible ways to travel:
1. Direct along the street.
2. Using the special street from x to y.
3. Using the special street from y to x.

For each pair, we calculate the shortest distance among these three possibilities.

Steps
- Initialize an answer array ans of size n, where ans[k-1] stores the number of ordered pairs having distance k.
- Iterate through all unique pairs of houses (i, j) such that i < j.
- Compute:
  - Direct distance: |i - j|
  - Distance through the special edge x -> y
  - Distance through the special edge y -> x
- Take the minimum of these three distances.
- Since the problem asks for ordered pairs, if (i, j) has distance d, then (j, i) will also have the same distance. Therefore, add 2 to ans[d - 1].
- Return the answer array.

WHY +2?
We only iterate over pairs where i < j to avoid duplicate calculations. However, both ordered pairs:
- (i, j)
- (j, i)
have the same shortest distance, so we count both together by adding 2.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-houses-at-a-certain-distance-i/solutions/8338243/)_

```java
import java.util.*;

public class Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1 {
    public int[] countOfPairs(int n, int x, int y) {
        int[] arr=new int[n];
        int shortestDistance=Integer.MAX_VALUE;
        for(int i=1;i<=n;i++){
             for(int j=i+1;j<=n;j++){
               shortestDistance=Math.min(Math.abs(i-j),Math.abs(i-x)+1+Math.abs(y-j));
               shortestDistance=Math.min(shortestDistance,Math.abs(i-y)+1+Math.abs(x-j));
               arr[shortestDistance-1]+=2;
             }
        }
        return arr;
    }
}
```

### 💡 Approach 2: Easiest Java Solution!!! — [`Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach2.java`](./Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-houses-at-a-certain-distance-i/solutions/8369503/)_

```java
import java.util.*;

public class Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach2 {
    public int[] countOfPairs(int n, int x, int y) {
        int arr[]=new int[n];
        int shortestDistance = Integer.MAX_VALUE;
        for(int i = 1;i<=n;i++)
        {
            for(int j=i+1;j<=n;j++)
            {
                shortestDistance = Math.min(j-i,Math.abs(x-i)+1+Math.abs(j-y));
                shortestDistance = Math.min(shortestDistance,Math.abs(y-i)+1+Math.abs(j-x));
                arr[shortestDistance-1]+=2;
            }
        }
        return arr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3015_count_the_number_of_houses_at_a_certain_distance_i/java/Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1Test.java)
- [`Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3015_count_the_number_of_houses_at_a_certain_distance_i/java/Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
