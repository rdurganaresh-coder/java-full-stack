<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2866 — Beautiful Towers II

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2866** | 🟡 Medium | Array, Stack, Monotonic Stack | [`Solution2866_BeautifulTowersIi_Approach1.java`](./Solution2866_BeautifulTowersIi_Approach1.java) · [`Solution2866_BeautifulTowersIi_Approach2.java`](./Solution2866_BeautifulTowersIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/beautiful-towers-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `maxHeights` of `n` integers.

You are tasked with building `n` towers in the coordinate line. The `i^th` tower is built at coordinate `i` and has a height of `heights[i]`.

A configuration of towers is **beautiful** if the following conditions hold:

  1. `1 <= heights[i] <= maxHeights[i]`
  2. `heights` is a **mountain** array.



Array `heights` is a **mountain** if there exists an index `i` such that:

  * For all `0 < j <= i`, `heights[j - 1] <= heights[j]`
  * For all `i <= k < n - 1`, `heights[k + 1] <= heights[k]`



Return _the**maximum possible sum of heights** of a beautiful configuration of towers_.

**Example 1:**
    
    
    **Input:** maxHeights = [5,3,4,1,1]
    **Output:** 13
    **Explanation:** One beautiful configuration with a maximum sum is heights = [5,3,3,1,1]. This configuration is beautiful since:
    - 1 <= heights[i] <= maxHeights[i]  
    - heights is a mountain of peak i = 0.
    It can be shown that there exists no other beautiful configuration with a sum of heights greater than 13.

**Example 2:**
    
    
    **Input:** maxHeights = [6,5,3,9,2,7]
    **Output:** 22
    **Explanation:** One beautiful configuration with a maximum sum is heights = [3,3,3,9,2,2]. This configuration is beautiful since:
    - 1 <= heights[i] <= maxHeights[i]
    - heights is a mountain of peak i = 3.
    It can be shown that there exists no other beautiful configuration with a sum of heights greater than 22.

**Example 3:**
    
    
    **Input:** maxHeights = [3,2,5,5,2,3]
    **Output:** 18
    **Explanation:** One beautiful configuration with a maximum sum is heights = [2,2,5,5,2,2]. This configuration is beautiful since:
    - 1 <= heights[i] <= maxHeights[i]
    - heights is a mountain of peak i = 2. 
    Note that, for this configuration, i = 3 can also be considered a peak.
    It can be shown that there exists no other beautiful configuration with a sum of heights greater than 18.
    

**Constraints:**

  * `1 <= n == maxHeights.length <= 10^5`
  * `1 <= maxHeights[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2866_BeautifulTowersIi_Approach1.java`](./Solution2866_BeautifulTowersIi_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/beautiful-towers-ii/solutions/8570922/)_

```java
import java.util.*;

public class Solution2866_BeautifulTowersIi_Approach1 {
    public long maximumSumOfHeights(List<Integer> heights) {
        int n = heights.size();
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        long left[] = new long[n];
        long cur = 0;
        for(int i=0;i<n;i++)
        {
             while(stack.size()>1 && heights.get(i)<heights.get(stack.peek()))
             {
                int j = stack.pop();
                cur -= 1L*(j-stack.peek())*heights.get(j);
             }
             cur += 1L*(i-stack.peek())*heights.get(i);
             stack.push(i);
             left[i]=cur;
        }
        stack.clear();
        stack.push(n);
        long res = 0;
        cur = 0;
        for(int i=n-1;i>=0;i--)
        {
             while(stack.size()>1 && heights.get(i)<heights.get(stack.peek()))
             {
                int j = stack.pop();
                cur -= 1L*(stack.peek()-j)*heights.get(j);
             }
             cur += 1L*(stack.peek()-i)*heights.get(i);
             stack.push(i);
             res = Math.max(res,left[i]+cur-heights.get(i));
        }
        return res;
    }
}
```

### 💡 Approach 2: 🏗️ Beautiful Towers II | How to form Mountains/Towers Efficiently | Monotonic Stack |  — [`Solution2866_BeautifulTowersIi_Approach2.java`](./Solution2866_BeautifulTowersIi_Approach2.java)

#### 📝 Explanation

**🤔 Intuition**

Every tower's final height must belong to a **mountain shape**: non-decreasing up to a peak `i`, then non-increasing. So for **every possible peak index `i`**:
- Max sum of a non-decreasing sequence ending at `i` (left side, bounded by `maxHeights`)
- Max sum of a non-increasing sequence starting at `i` (right side, bounded by `maxHeights`)

Combine both, subtract `maxHeights[i]` once (double-counted), and take the best over all `i`.

**🛠️ Approach**

1. **Left pass (monotonic increasing stack):** pop indices with `maxHeights[stack.top] > maxHeights[i]`.
   - Empty stack → `left[i] = (i+1) * maxHeights[i]`
   - Else `j = stack.top()` → `left[i] = left[j] + (i-j) * maxHeights[i]`
2. **Right pass:** mirror logic for `right[i]`.
3. **Answer:** `max(left[i] + right[i] - maxHeights[i])`.

**🧮 Dry Run**

`maxHeights = [6,5,3,9,2,7]` → peak at `i=3` gives `[3,3,3,9,2,2]`, sum = **22** ✅

**⏱️ Complexity**

- Time: `O(n)`, Space: `O(n)`

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/beautiful-towers-ii/solutions/8503250/)_

```java
import java.util.*;

public class Solution2866_BeautifulTowersIi_Approach2 {
    public long maximumSumOfHeights(List<Integer> maxHeightsList) {
        int[] maxHeights = maxHeightsList.stream().mapToInt(Integer::intValue).toArray();
        int n = maxHeights.length;
        long[] left = new long[n], right = new long[n];
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stk.isEmpty() && maxHeights[stk.peek()] > maxHeights[i]) stk.pop();
            left[i] = stk.isEmpty() ? 1L*(i+1)*maxHeights[i] : left[stk.peek()] + 1L*(i-stk.peek())*maxHeights[i];
            stk.push(i);
        }
        stk.clear();
        for (int i = n-1; i >= 0; i--) {
            while (!stk.isEmpty() && maxHeights[stk.peek()] > maxHeights[i]) stk.pop();
            right[i] = stk.isEmpty() ? 1L*(n-i)*maxHeights[i] : right[stk.peek()] + 1L*(stk.peek()-i)*maxHeights[i];
            stk.push(i);
        }
        long ans = 0;
        for (int i = 0; i < n; i++) ans = Math.max(ans, left[i]+right[i]-maxHeights[i]);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2866_BeautifulTowersIi_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2866_beautiful_towers_ii/java/Solution2866_BeautifulTowersIi_Approach1Test.java)
- [`Solution2866_BeautifulTowersIi_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2866_beautiful_towers_ii/java/Solution2866_BeautifulTowersIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
