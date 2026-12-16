<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1105 — Filling Bookcase Shelves

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1105** | 🟡 Medium | Array, Dynamic Programming | [`Solution1105_FillingBookcaseShelves_Approach1.java`](./Solution1105_FillingBookcaseShelves_Approach1.java) · [`Solution1105_FillingBookcaseShelves_Approach2.java`](./Solution1105_FillingBookcaseShelves_Approach2.java) · [`Solution1105_FillingBookcaseShelves_Approach3.java`](./Solution1105_FillingBookcaseShelves_Approach3.java) | [Open Problem](https://leetcode.com/problems/filling-bookcase-shelves/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `books` where `books[i] = [thickness_i, height_i]` indicates the thickness and height of the `i^th` book. You are also given an integer `shelfWidth`.

We want to place these books in order onto bookcase shelves that have a total width `shelfWidth`.

We choose some of the books to place on this shelf such that the sum of their thickness is less than or equal to `shelfWidth`, then build another level of the shelf of the bookcase so that the total height of the bookcase has increased by the maximum height of the books we just put down. We repeat this process until there are no more books to place.

Note that at each step of the above process, the order of the books we place is the same order as the given sequence of books.

  * For example, if we have an ordered list of `5` books, we might place the first and second book onto the first shelf, the third book on the second shelf, and the fourth and fifth book on the last shelf.



Return _the minimum possible height that the total bookshelf can be after placing shelves in this manner_.

**Example 1:**

![](./images/lc_1105_filling_bookcase_shelves_img1.png)
    
    
    **Input:** books = [[1,1],[2,3],[2,3],[1,1],[1,1],[1,1],[1,2]], shelfWidth = 4
    **Output:** 6
    **Explanation:**
    The sum of the heights of the 3 shelves is 1 + 3 + 2 = 6.
    Notice that book number 2 does not have to be on the first shelf.
    

**Example 2:**
    
    
    **Input:** books = [[1,3],[2,4],[3,2]], shelfWidth = 6
    **Output:** 4
    

**Constraints:**

  * `1 <= books.length <= 1000`
  * `1 <= thickness_i <= shelfWidth <= 1000`
  * `1 <= height_i <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1105_FillingBookcaseShelves_Approach1.java`](./Solution1105_FillingBookcaseShelves_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

1. intialize a dp array of width (len(books) + 1) with the value of float(\'inf\').
2. Run an outer Loop (i from 1 to n)
3. Run an inner Loop (j from i to 1)
    - This loop tries to place the i-th book on the current shelf or start a new shelf from any previous position.
    - **total_width** accumulates the width of books from j to i.
    - If **total_width** exceeds shelfWidth, break out of the loop.
    - **max_height** tracks the maximum height of the books from j to i
4. dp[i] is updated with the minimum height by either placing the book on the current shelf or starting a new shelf from any position j-1.

**Complexity**

- Time complexity: O(N**2)

- Space complexity:O(N)

_Explanation source: [original post](https://leetcode.com/problems/filling-bookcase-shelves/solutions/5561272/)_

```java
import java.util.*;

public class Solution1105_FillingBookcaseShelves_Approach1 {

    public int minHeightShelves(int[][] books, int shelfWidth) {
        // Cache to store previous computations
        int[][] memo = new int[books.length][shelfWidth + 1];
        return dpHelper(books, shelfWidth, memo, 0, shelfWidth, 0);
    }

    private int dpHelper(
        int[][] books,
        int shelfWidth,
        int[][] memo,
        int i,
        int remainingShelfWidth,
        int maxHeight
    ) {
        // Return height of current shelf
        if (i == books.length) return maxHeight;
        // Return answer if already computed
        if (memo[i][remainingShelfWidth] != 0) {
            return memo[i][remainingShelfWidth];
        } else {
            int[] currentBook = books[i];
            // Calculate the height of the bookcase if we put the current book on the new shelf
            int option1Height =
                maxHeight +
                dpHelper(
                    books,
                    shelfWidth,
                    memo,
                    i + 1,
                    shelfWidth - currentBook[0],
                    currentBook[1]
                );
            int option2Height = Integer.MAX_VALUE;
            if (remainingShelfWidth >= currentBook[0]) {
                int maxHeightUpdated = Math.max(maxHeight, currentBook[1]);
                // Calculate height of the bookcase if we put the current book on the current shelf
                option2Height = dpHelper(
                    books,
                    shelfWidth,
                    memo,
                    i + 1,
                    remainingShelfWidth - currentBook[0],
                    maxHeightUpdated
                );
            }
            // Store the smaller result in cache
            memo[i][remainingShelfWidth] = Math.min(
                option1Height,
                option2Height
            );
            return memo[i][remainingShelfWidth];
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1105_FillingBookcaseShelves_Approach2.java`](./Solution1105_FillingBookcaseShelves_Approach2.java)

```java
import java.util.*;

public class Solution1105_FillingBookcaseShelves_Approach2 {

    public int minHeightShelves(int[][] books, int shelfWidth) {
        // dp[i] = minimum height of bookcase containing all books up to and
        // excluding book i
        int[] dp = new int[books.length + 1];

        // base cases
        dp[0] = 0;
        dp[1] = books[0][1];

        for (int i = 2; i <= books.length; i++) {
            // new shelf built to hold current book
            int remainingShelfWidth = shelfWidth - books[i - 1][0];
            int maxHeight = books[i - 1][1];
            dp[i] = books[i - 1][1] + dp[i - 1];

            int j = i - 1;
            // calculate the height when previous books are added onto a new shelf
            while (j > 0 && remainingShelfWidth - books[j - 1][0] >= 0) {
                maxHeight = Math.max(maxHeight, books[j - 1][1]);
                remainingShelfWidth -= books[j - 1][0];
                dp[i] = Math.min(dp[i], maxHeight + dp[j - 1]);
                j--;
            }
        }

        return dp[books.length];
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1105_FillingBookcaseShelves_Approach3.java`](./Solution1105_FillingBookcaseShelves_Approach3.java)

```java
import java.util.*;

public class Solution1105_FillingBookcaseShelves_Approach3 {
    public int minHeightShelves(int[][] books, int shelfWidth) {
        Map<Integer, Integer> cache = new HashMap<>();
        
        return helper(books, shelfWidth, 0, cache);
    }
    private int helper(int[][] books, int shelfWidth, int i, Map<Integer, Integer> cache) {
        if (i == books.length) {
            return 0;
        }
        if (cache.containsKey(i)) {
            return cache.get(i);
        }
        
        int curWidth = shelfWidth;
        int maxHeight = 0;
        int result = Integer.MAX_VALUE;
        
        for (int j = i; j < books.length; j++) {
            int width = books[j][0];
            int height = books[j][1];
            if (curWidth < width) {
                break;
            }
            curWidth -= width;
            maxHeight = Math.max(maxHeight, height);
            result = Math.min(result, helper(books, shelfWidth, j + 1, cache) + maxHeight);
        }
        
        cache.put(i, result);
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1105_FillingBookcaseShelves_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1105_filling_bookcase_shelves/java/Solution1105_FillingBookcaseShelves_Approach1Test.java)
- [`Solution1105_FillingBookcaseShelves_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1105_filling_bookcase_shelves/java/Solution1105_FillingBookcaseShelves_Approach2Test.java)
- [`Solution1105_FillingBookcaseShelves_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1105_filling_bookcase_shelves/java/Solution1105_FillingBookcaseShelves_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
