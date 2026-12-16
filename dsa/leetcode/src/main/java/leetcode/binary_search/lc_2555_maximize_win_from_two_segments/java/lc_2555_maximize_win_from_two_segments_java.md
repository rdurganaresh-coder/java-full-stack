<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2555 — Maximize Win From Two Segments

### *Binary Search · Array, Binary Search, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2555** | 🟡 Medium | Array, Binary Search, Sliding Window | [`Solution2555_MaximizeWinFromTwoSegments_Approach1.java`](./Solution2555_MaximizeWinFromTwoSegments_Approach1.java) · [`Solution2555_MaximizeWinFromTwoSegments_Approach2.java`](./Solution2555_MaximizeWinFromTwoSegments_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximize-win-from-two-segments/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are some prizes on the **X-axis**. You are given an integer array `prizePositions` that is **sorted in non-decreasing order** , where `prizePositions[i]` is the position of the `i^th` prize. There could be different prizes at the same position on the line. You are also given an integer `k`.

You are allowed to select two segments with integer endpoints. The length of each segment must be `k`. You will collect all prizes whose position falls within at least one of the two selected segments (including the endpoints of the segments). The two selected segments may intersect.

  * For example if `k = 2`, you can choose segments `[1, 3]` and `[2, 4]`, and you will win any prize i that satisfies `1 <= prizePositions[i] <= 3` or `2 <= prizePositions[i] <= 4`.



Return _the**maximum** number of prizes you can win if you choose the two segments optimally_.

**Example 1:**
    
    
    **Input:** prizePositions = [1,1,2,2,3,3,5], k = 2
    **Output:** 7
    **Explanation:** In this example, you can win all 7 prizes by selecting two segments [1, 3] and [3, 5].
    

**Example 2:**
    
    
    **Input:** prizePositions = [1,2,3,4], k = 0
    **Output:** 2
    **Explanation:** For this example, **one choice** for the segments is [3, 3] and [4, 4], and you will be able to get 2 prizes. 
    

**Constraints:**

  * `1 <= prizePositions.length <= 10^5`
  * `1 <= prizePositions[i] <= 10^9`
  * `0 <= k <= 10^9 `
  * `prizePositions` is sorted in non-decreasing order.

---

## ☕ Java Solutions

### 💡 Approach 1: java solution || two pointer  — [`Solution2555_MaximizeWinFromTwoSegments_Approach1.java`](./Solution2555_MaximizeWinFromTwoSegments_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: o(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: o(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-win-from-two-segments/solutions/7515927/)_

```java
import java.util.*;

public class Solution2555_MaximizeWinFromTwoSegments_Approach1 {
    public int maximizeWin(int[] arr, int k) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        for(int i = 1, j = 0; i<n; i++){
            while(arr[i]-arr[j] > k){
                j++;
            }
            left[i] = Math.max(left[i-1],(i-j+1));
        }

        right[n-1] = 1;
        for(int i = n-2, j = n-1; i>=0; i--){
            while(arr[j]- arr[i] > k){
                j--;
            }
            right[i] = Math.max(right[i+1],(j-i+1));
        } 

        int ans = 0;
        for(int i = 0; i<=n; i++){
            ans = Math.max(ans,((i == 0) ? 0 : left[i-1]) + ((i == n) ? 0 : right[i]));
        }
        return ans;
    }
}
```

### 💡 Approach 2: O(n) Sliding Window + Prefix Sum — [`Solution2555_MaximizeWinFromTwoSegments_Approach2.java`](./Solution2555_MaximizeWinFromTwoSegments_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-win-from-two-segments/solutions/7026737/)_

```java
import java.util.*;

public class Solution2555_MaximizeWinFromTwoSegments_Approach2 {
    public int maximizeWin(int[] prizePositions, int k) {
        int n = prizePositions.length;

        // segments[i] is the right side index of the interval if the interval starts with index i
        // so segments[i] is non-decreasing
        // [i, segments[i]] is like [0, 3], [1, 3], [2, 5], [3, 6], [4, 9], [5, 9], ...
        int[] segments = new int[n];
        int r = 0;
        for (int i = 0; i < n; i++) {
            while (r < n && prizePositions[r] - prizePositions[i] <= k) {
                r++;
            }
            segments[i] = r - 1;
        }

        int[] suffixMax = new int[n + 1];
        suffixMax[n] = 0;
        for (int i = n - 1; i >= 0; i--) {
            suffixMax[i] = Math.max(suffixMax[i + 1], segments[i] - i + 1);
        }

        // if interval starting with index i is selected, select the max one from range [segments[i] + 1, n), pre computed in suffixMax
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, segments[i] - i + 1 + suffixMax[segments[i] + 1]);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2555_MaximizeWinFromTwoSegments_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2555_maximize_win_from_two_segments/java/Solution2555_MaximizeWinFromTwoSegments_Approach1Test.java)
- [`Solution2555_MaximizeWinFromTwoSegments_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2555_maximize_win_from_two_segments/java/Solution2555_MaximizeWinFromTwoSegments_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
