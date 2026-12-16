<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2086 — Minimum Number of Food Buckets to Feed the Hamsters

### *Dynamic Programming · String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2086** | 🟡 Medium | String, Dynamic Programming, Greedy | [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1.java`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1.java) · [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2.java`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2.java) · [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3.java`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `hamsters` where `hamsters[i]` is either:

  * `'H'` indicating that there is a hamster at index `i`, or
  * `'.'` indicating that index `i` is empty.



You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if there is at least one food bucket to its left or to its right. More formally, a hamster at index `i` can be fed if you place a food bucket at index `i - 1` **and/or** at index `i + 1`.

Return _the minimum number of food buckets you should**place at empty indices** to feed all the hamsters or _`-1` _if it is impossible to feed all of them_.

**Example 1:**

![](./images/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters_img1.png)
    
    
    **Input:** hamsters = "H..H"
    **Output:** 2
    **Explanation:** We place two food buckets at indices 1 and 2.
    It can be shown that if we place only one food bucket, one of the hamsters will not be fed.
    

**Example 2:**

![](./images/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters_img2.png)
    
    
    **Input:** hamsters = ".H.H."
    **Output:** 1
    **Explanation:** We place one food bucket at index 2.
    

**Example 3:**

![](./images/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters_img3.png)
    
    
    **Input:** hamsters = ".HHH."
    **Output:** -1
    **Explanation:** If we place a food bucket at every empty index as shown, the hamster at index 2 will not be able to eat.
    

**Constraints:**

  * `1 <= hamsters.length <= 10^5`
  * `hamsters[i]` is either`'H'` or `'.'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1.java`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1.java)

```java
import java.util.*;

public class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1 {

    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ++ans;
                    // Skip the next two positions.
                    i += 2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    ++ans;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: ✅ Sharing Is Caring | 1 Line | Beats 100% — [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2.java`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2.java)

#### 📝 Explanation

**When It Is Impossible**

A hamster stays hungry when a bucket fits on neither side of it: each side is another hamster or the edge of the string.

**A hamster wall.**
An edge is as useless as a hamster, so put an  on both sides. Now every hungry case is the same picture, three hamsters in a row.

**How Many Buckets**

**One bucket per hamster, minus the shared ones.**
Every hamster now has an empty cell next to it, so one bucket each is always enough. A bucket feeds two hamsters only when it stands between them: each  saves one bucket.

**Which pairs share?**
In a chain like  the middle hamster can't save a bucket twice. Pair them from the left: the first with the second, and the third gets its own. That is what  does: it takes matches from the left without overlaps.

**Complexity**

**Time** $$O(n)$$ and **Space** $$O(n)$$ for the padded copy.

**O(1) Memory**

**Bonus: One-Liners**

**Counting by replacing.**
Only Python has a substring count, so the other languages measure lengths. Replacing every  with two spaces makes the string one shorter per shared bucket, and removing every  makes it one shorter per hamster. The difference of the two lengths is hamsters minus shared buckets.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/solutions/8636910/)_

```java
import java.util.*;

public class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2 {
    public int minimumBuckets(String hamsters) {
        if (("H" + hamsters + "H").contains("HHH"))
            return -1;
        int n = hamsters.length();
        int count = n - hamsters.replace("H", "").length();
        int pairs = (n - hamsters.replace("H.H", "").length()) / 3;
        return count - pairs;
    }
}
```

### 💡 Approach 3: 4 ms 💯 | Beats 100% ✅ | Greedy 🔥 | Java, C++, Python, JS — [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3.java`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3.java)

#### 📝 Explanation

**Intuition**

Every hamster needs a bucket on an adjacent empty cell. Scanning left to right, the best place for a bucket is on the **right** of a hamster, because it may also feed the next hamster two cells away. Only when the right side is blocked do we fall back to the left.

**Approach**

**Greedy (single left-to-right scan)**

- Walk through the string with index `i` and a counter `count`.
- If `hamsters[i]` is `'.'`, move on.
- If `hamsters[i]` is `'H'`:
  - If `i + 1` is `'.'`, place a bucket there, increment `count`, and jump to `i + 3`. The bucket at `i + 1` also feeds an `'H'` at `i + 2`, so that cell can be skipped.
  - Otherwise, if `i - 1` is `'.'`, place a bucket there, increment `count`, and move to `i + 1`. This left cell is never an earlier bucket, because an earlier bucket at `i - 1` would have skipped past `i`.
  - Otherwise, both neighbours are blocked (wall or `'H'`), so return `-1`.
- Return `count` after the scan.

**Example Dry Run**

**Input:** `hamsters = ".H.H."`
**Output:** `1`

Initial state:

| Variable | Value |
|---|---|
| `n` | 5 |
| `count` | 0 |
| `i` | 0 |

Step-by-step:

| Step | `i` | `hamsters[i]` | Decision | `count` | Next `i` |
|---|---|---|---|---|---|
| 1 | 0 | `.` | Skip | 0 | 1 |
| 2 | 1 | `H` | Right cell `i+1 = 2` is `.`, so place a bucket there (it also feeds the `H` at index 3) | 1 | $1 + 3 = 4$ |
| 3 | 4 | `.` | Skip | 1 | 5 (end) |

Final answer:

| Buckets placed | Result |
|---|---|
| 1 (at index 2) | `1` |

**Complexity**

- Time complexity:

  $$O(n)$$

- Space complexity:

  $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/solutions/8637050/)_

```java
import java.util.*;

public class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3 {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int i = 0;
        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    i += 3;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    count++;
                    i++;
                } else {
                    return -1;
                }
            } else {
                i++;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters/java/Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1Test.java)
- [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters/java/Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2Test.java)
- [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters/java/Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
