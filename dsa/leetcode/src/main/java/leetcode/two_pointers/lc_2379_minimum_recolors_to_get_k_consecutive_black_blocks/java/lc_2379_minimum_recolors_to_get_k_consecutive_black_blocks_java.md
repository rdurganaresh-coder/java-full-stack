<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2379 — Minimum Recolors to Get K Consecutive Black Blocks

### *Sliding Window & Two Pointers · String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2379** | 🟢 Easy | String, Sliding Window | [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1.java`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1.java) · [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2.java`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2.java) · [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3.java`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `blocks` of length `n`, where `blocks[i]` is either `'W'` or `'B'`, representing the color of the `i^th` block. The characters `'W'` and `'B'` denote the colors white and black, respectively.

You are also given an integer `k`, which is the desired number of **consecutive** black blocks.

In one operation, you can **recolor** a white block such that it becomes a black block.

Return _the**minimum** number of operations needed such that there is at least **one** occurrence of _`k` _consecutive black blocks._

**Example 1:**
    
    
    **Input:** blocks = "WBBWWBBWBW", k = 7
    **Output:** 3
    **Explanation:**
    One way to achieve 7 consecutive black blocks is to recolor the 0th, 3rd, and 4th blocks
    so that blocks = "BBBBBBBWBW". 
    It can be shown that there is no way to achieve 7 consecutive black blocks in less than 3 operations.
    Therefore, we return 3.
    

**Example 2:**
    
    
    **Input:** blocks = "WBWBBBW", k = 2
    **Output:** 0
    **Explanation:**
    No changes need to be made, since 2 consecutive black blocks already exist.
    Therefore, we return 0.
    

**Constraints:**

  * `n == blocks.length`
  * `1 <= n <= 100`
  * `blocks[i]` is either `'W'` or `'B'`.
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1.java`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1.java)

```java
import java.util.*;

public class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1 {

    public int minimumRecolors(String blocks, int k) {
        Queue<Character> blockQueue = new LinkedList<>();
        int numWhites = 0;

        // Initiate queue with first k values
        for (int i = 0; i < k; i++) {
            char currentChar = blocks.charAt(i);
            if (currentChar == 'W') numWhites++;
            blockQueue.add(currentChar);
        }

        // Set initial minimum
        int numRecolors = numWhites;

        for (int i = k; i < blocks.length(); i++) {
            // Remove front element from queue and update current number of white blocks
            if (blockQueue.poll() == 'W') numWhites--;

            // Add current element to queue and update current number of white blocks
            char currentChar = blocks.charAt(i);
            if (currentChar == 'W') numWhites++;
            blockQueue.add(currentChar);

            // Update minimum
            numRecolors = Math.min(numRecolors, numWhites);
        }
        return numRecolors;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2.java`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2.java)

```java
import java.util.*;

public class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2 {

    public int minimumRecolors(String blocks, int k) {
        int left = 0, numWhites = 0, numRecolors = Integer.MAX_VALUE;

        // Move right pointer
        for (int right = 0; right < blocks.length(); right++) {
            // Increment numWhites if block at right pointer is white
            if (blocks.charAt(right) == 'W') {
                numWhites++;
            }

            // k consecutive elements are found
            if (right - left + 1 == k) {
                // Update minumum
                numRecolors = Math.min(numRecolors, numWhites);

                // Decrement numWhites if block at left pointer is white
                if (blocks.charAt(left) == 'W') numWhites--;

                // Move left pointer
                left++;
            }
        }
        return numRecolors;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3.java`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3.java)

#### 📝 Explanation

------

**Intuition**

The problem requires us to determine the minimum number of white ('W') blocks that need to be recolored to black ('B') in order to obtain a contiguous segment of `k` black blocks. This means we need to find the smallest window of `k` blocks that contains the least number of 'W' blocks.

**Approach**

1. Use the **Sliding Window Technique**:
   - Maintain a window of size `k` and count the number of 'W' blocks in it.
   - Keep track of the minimum number of 'W' blocks seen in any window.
   - Slide the window across the string and update the count accordingly.

2. **Steps**:
   - Initialize `w` (count of 'W' in the current window).
   - Iterate over the first `k` blocks and count 'W'.
   - Slide the window across the string:
     - Add the next block to the window.
     - Remove the leftmost block from the window.
     - Update the minimum number of 'W' seen.

3. **Early Exit Condition**:
   - If a window has `k` black blocks (`b == k`), return `0`, as no recoloring is required.

---

**Complexity Analysis**

- **Time Complexity:** \(O(n)\) — We iterate through the string once.
- **Space Complexity:** \(O(1)\) — Only a few variables are used.

---

---

**Summary**

| Language | Time Complexity | Space Complexity |
|----------|---------------|----------------|
| Dart     | \(O(n)\) | \(O(1)\) |
| Python   | \(O(n)\) | \(O(1)\) |
| Java     | \(O(n)\) | \(O(1)\) |
| C++      | \(O(n)\) | \(O(1)\) |
| JavaScript | \(O(n)\) | \(O(1)\) |

This approach ensures an optimal and efficient solution using **sliding window**. 🚀

-----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/solutions/6512104/)_

```java
import java.util.*;

public class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3 {
    public int minimumRecolors(String blocks, int k) {
        int n = blocks.length();
        int w = 0;
        
        // Initial count of 'W' in the first window
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') w++;
        }
        
        int ans = w;
        
        // Sliding Window
        for (int i = k; i < n; i++) {
            if (blocks.charAt(i) == 'W') w++;
            if (blocks.charAt(i - k) == 'W') w--;
            ans = Math.min(ans, w);
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks/java/Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1Test.java)
- [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks/java/Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2Test.java)
- [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks/java/Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
