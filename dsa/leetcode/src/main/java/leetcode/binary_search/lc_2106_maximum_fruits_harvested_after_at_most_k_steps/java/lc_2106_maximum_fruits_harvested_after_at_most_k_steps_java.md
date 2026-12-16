<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2106 — Maximum Fruits Harvested After at Most K Steps

### *Binary Search · Array, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2106** | 🔴 Hard | Array, Binary Search, Sliding Window, Prefix Sum | [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach1.java`](./Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach1.java) · [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2.java`](./Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2.java) · [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3.java`](./Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-fruits-harvested-after-at-most-k-steps/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Fruits are available at some positions on an infinite x-axis. You are given a 2D integer array `fruits` where `fruits[i] = [position_i, amount_i]` depicts `amount_i` fruits at the position `position_i`. `fruits` is already **sorted** by `position_i` in **ascending order** , and each `position_i` is **unique**.

You are also given an integer `startPos` and an integer `k`. Initially, you are at the position `startPos`. From any position, you can either walk to the **left or right**. It takes **one step** to move **one unit** on the x-axis, and you can walk **at most** `k` steps in total. For every position you reach, you harvest all the fruits at that position, and the fruits will disappear from that position.

Return _the**maximum total number** of fruits you can harvest_.

**Example 1:**

![](./images/lc_2106_maximum_fruits_harvested_after_at_most_k_steps_img1.png)
    
    
    **Input:** fruits = [[2,8],[6,3],[8,6]], startPos = 5, k = 4
    **Output:** 9
    **Explanation:** 
    The optimal way is to:
    - Move right to position 6 and harvest 3 fruits
    - Move right to position 8 and harvest 6 fruits
    You moved 3 steps and harvested 3 + 6 = 9 fruits in total.
    

**Example 2:**

![](./images/lc_2106_maximum_fruits_harvested_after_at_most_k_steps_img2.png)
    
    
    **Input:** fruits = [[0,9],[4,1],[5,7],[6,2],[7,4],[10,9]], startPos = 5, k = 4
    **Output:** 14
    **Explanation:** 
    You can move at most k = 4 steps, so you cannot reach position 0 nor 10.
    The optimal way is to:
    - Harvest the 7 fruits at the starting position 5
    - Move left to position 4 and harvest 1 fruit
    - Move right to position 6 and harvest 2 fruits
    - Move right to position 7 and harvest 4 fruits
    You moved 1 + 3 = 4 steps and harvested 7 + 1 + 2 + 4 = 14 fruits in total.
    

**Example 3:**

![](./images/lc_2106_maximum_fruits_harvested_after_at_most_k_steps_img3.png)
    
    
    **Input:** fruits = [[0,3],[6,4],[8,5]], startPos = 3, k = 2
    **Output:** 0
    **Explanation:**
    You can move at most k = 2 steps and cannot reach any position with fruits.
    

**Constraints:**

  * `1 <= fruits.length <= 10^5`
  * `fruits[i].length == 2`
  * `0 <= startPos, position_i <= 2 * 10^5`
  * `position_i-1 < position_i` for any `i > 0` (**0-indexed**)
  * `1 <= amount_i <= 10^4`
  * `0 <= k <= 2 * 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach1.java`](./Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach1.java)

```java
import java.util.*;

public class Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach1 {

    public int maxTotalFruits(int[][] fruits, int startPos, int k) {
        int n = fruits.length;
        int[] sum = new int[n + 1];
        int[] indices = new int[n];
        sum[0] = 0;
        for (int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + fruits[i][1];
            indices[i] = fruits[i][0];
        }
        int ans = 0;
        for (int x = 0; x <= k / 2; x++) {
            /* move left x steps, then move right k - x steps. */
            int y = k - 2 * x;
            int left = startPos - x;
            int right = startPos + y;
            int start = lowerBound(indices, 0, n - 1, left);
            int end = upperBound(indices, 0, n - 1, right);
            ans = Math.max(ans, sum[end] - sum[start]);
            /* move right x steps, then move left k - x steps. */
            y = k - 2 * x;
            left = startPos - y;
            right = startPos + x;
            start = lowerBound(indices, 0, n - 1, left);
            end = upperBound(indices, 0, n - 1, right);
            ans = Math.max(ans, sum[end] - sum[start]);
        }
        return ans;
    }

    public int lowerBound(int[] arr, int left, int right, int val) {
        int res = right + 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= val) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return res;
    }

    public int upperBound(int[] arr, int left, int right, int val) {
        int res = right + 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > val) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2.java`](./Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2.java)

```java
import java.util.*;

public class Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2 {

    public int maxTotalFruits(int[][] fruits, int startPos, int k) {
        int left = 0;
        int right = 0;
        int n = fruits.length;
        int sum = 0;
        int ans = 0;
        // each time fix the right boundary of the window
        while (right < n) {
            sum += fruits[right][1];
            // move left boundary
            while (left <= right && step(fruits, startPos, left, right) > k) {
                sum -= fruits[left][1];
                left++;
            }
            ans = Math.max(ans, sum);
            right++;
        }
        return ans;
    }

    public int step(int[][] fruits, int startPos, int left, int right) {
        return (
            Math.min(
                Math.abs(startPos - fruits[right][0]),
                Math.abs(startPos - fruits[left][0])
            ) +
            fruits[right][0] -
            fruits[left][0]
        );
    }
}
```

### 💡 Approach 3: 🔥🚀100% Runtime Beat |🧩Optimal Maximum 🍎 Fruits in K Steps🚶 | Smart Sliding Window + Step Math💡 — [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3.java`](./Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3.java)

#### 📝 Explanation

**🧠 # Intuition**

Imagine you're standing on a long straight road, and you see fruit baskets placed at different positions — some ahead of you and some behind.

You can walk a total of **at most `k` steps**, no matter which direction you go. At each position you visit, you collect all the fruits there.

So, the real question is:
➡️ **What is the best set of positions to visit within `k` steps to collect the most fruits?**

Since the positions are already **sorted**, we can treat them like a number line.
This gives us the idea of using a **sliding window** to explore different ranges of positions.

We try all ranges where the **minimum number of steps needed** to cover them is within `k`, and track which range gives us the highest fruit total.

The key trick is to calculate the steps cleverly for each window using math and only consider valid windows — this avoids checking unnecessary paths.

**🚶 # Approach**

1. We use two pointers, `left` and `right`, to represent a window of fruit positions we're currently looking at.

2. For each window, we calculate:
   - How many total fruits are inside this range (by adding them up).
   - The **minimum number of steps** it would take to visit all positions from the starting point.
     - There are two ways:
       - Go **left first**, then all the way to the right:
         `(startPos - left) + (right - left)`
       - Go **right first**, then swing back to the left:
         `(right - startPos) + (right - left)`
     - We choose the **cheapest option** (fewer steps).

3. If the total steps required is **more than `k`**, it means the window is too far—so we **shrink it** by moving the `left` pointer forward.

4. While doing this, we keep track of the **maximum fruits collected** across all valid windows.

✅ This method is efficient because:
- We only scan the array once.
- We adjust the window size instead of checking every possible path.
- It balances step limits and fruit collection smartly.

**⏱️ # Complexity**

- **Time Complexity:** `O(n)`
  We use a sliding window approach. Each fruit is added and removed from the window at most once, making the entire traversal linear.

- **Space Complexity:** `O(1)`
  We only use a few variables (`sum`, `max`, `left`, `right`), and don't use any extra data structures, so the space remains constant.

_Explanation source: [original post](https://leetcode.com/problems/maximum-fruits-harvested-after-at-most-k-steps/solutions/7037658/)_

```java
import java.util.*;

public class Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3 {
    public int maxTotalFruits(int[][] fruits, int startPos, int k) {
        int left = 0, sum = 0, max = 0;

        for (int right = 0; right < fruits.length; right++) {
            sum += fruits[right][1];

            while (left <= right && minSteps(fruits[left][0], fruits[right][0], startPos) > k) {
                sum -= fruits[left][1];
                left++;
            }

            max = Math.max(max, sum);
        }

        return max;
    }

    private int minSteps(int left, int right, int start) {
        // Two paths: left first or right first
        int goLeft = Math.abs(start - left) + (right - left);
        int goRight = Math.abs(start - right) + (right - left);
        return Math.min(goLeft, goRight);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2106_maximum_fruits_harvested_after_at_most_k_steps/java/Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach1Test.java)
- [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2106_maximum_fruits_harvested_after_at_most_k_steps/java/Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2Test.java)
- [`Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2106_maximum_fruits_harvested_after_at_most_k_steps/java/Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
