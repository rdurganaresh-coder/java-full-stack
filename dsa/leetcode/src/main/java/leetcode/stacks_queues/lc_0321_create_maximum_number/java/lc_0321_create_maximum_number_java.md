<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #321 — Create Maximum Number

### *Stacks & Queues · Array, Two Pointers, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#321** | 🔴 Hard | Array, Two Pointers, Stack, Greedy, Monotonic Stack | [`Solution0321_CreateMaximumNumber_Approach1.java`](./Solution0321_CreateMaximumNumber_Approach1.java) · [`Solution0321_CreateMaximumNumber_Approach2.java`](./Solution0321_CreateMaximumNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/create-maximum-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` of lengths `m` and `n` respectively. `nums1` and `nums2` represent the digits of two numbers. You are also given an integer `k`.

Create the maximum number of length `k <= m + n` from digits of the two numbers. The relative order of the digits from the same array must be preserved.

Return an array of the `k` digits representing the answer.

**Example 1:**
    
    
    **Input:** nums1 = [3,4,6,5], nums2 = [9,1,2,5,8,3], k = 5
    **Output:** [9,8,6,5,3]
    

**Example 2:**
    
    
    **Input:** nums1 = [6,7], nums2 = [6,0,4], k = 5
    **Output:** [6,7,6,0,4]
    

**Example 3:**
    
    
    **Input:** nums1 = [3,9], nums2 = [8,9], k = 3
    **Output:** [9,8,9]
    

**Constraints:**

  * `m == nums1.length`
  * `n == nums2.length`
  * `1 <= m, n <= 500`
  * `0 <= nums1[i], nums2[i] <= 9`
  * `1 <= k <= m + n`
  * `nums1` and `nums2` do not have leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest solution - Monotonic Stack Implementation — [`Solution0321_CreateMaximumNumber_Approach1.java`](./Solution0321_CreateMaximumNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Combine digits from both arrays to form the largest possible number while keeping their relative order.

**Approach**

<!-- Describe your approach to solving the problem. -->
Try all valid splits of digits between nums1 and nums2.
Use a monotonic stack to pick the maximum subsequence from each, then merge them greedily by comparing remaining parts to form the lexicographically largest sequence.

**Complexity**

- Time complexity : O(k × (n + m))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : O(n+m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/create-maximum-number/solutions/7280037/)_

```java
import java.util.*;

public class Solution0321_CreateMaximumNumber_Approach1 {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int[] best = new int[k];

        for (int i = Math.max(0, k - n2); i <= Math.min(k, n1); i++) {
            int[] ss1 = pmc(nums1, i); 
            int[] ss2 = pmc(nums2, k - i);
            int[] c = merge(ss1, ss2, k);
            if (greater(c, 0, best, 0)) {
                best = c;
            }
        }
        return best;
    }

    private int[] pmc(int[] nums, int t) {
        if (t == 0) return new int[0];
        Deque<Integer> st1 = new LinkedList<>(); 
        int toRemove = nums.length - t; // how many elements we can drop

        for (int x : nums) {
            while (!st1.isEmpty() && st1.peekLast() < x && toRemove > 0) {
                st1.removeLast();
                toRemove--;
            }
            st1.addLast(x);
        }
        int[] res = new int[t];
        for (int i = 0; i < t; i++) {
            res[i] = st1.removeFirst();
        }
        return res;
    }

    private int[] merge(int[] a, int[] b, int k) {
        int[] res = new int[k];
        int i = 0, j = 0, r = 0;
        while (r < k) {
            if (greater(a, i, b, j)) {
                res[r++] = a[i++];
            } else {
                res[r++] = b[j++];
            }
        }
        return res;
    }

    private boolean greater(int[] a, int i, int[] b, int j) {
        int n = a.length, m = b.length;
        while (i < n && j < m) {
            if (a[i] != b[j]) return a[i] > b[j];
            i++; j++;
        }
        return (n - i) > (m - j);//else the one with the more length will be considered as greater 
    }
}
```

### 💡 Approach 2: Simple jawa solution!! — [`Solution0321_CreateMaximumNumber_Approach2.java`](./Solution0321_CreateMaximumNumber_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/create-maximum-number/solutions/6856448/)_

```java
import java.util.*;

public class Solution0321_CreateMaximumNumber_Approach2 {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int get_from_nums1 = Math.min(nums1.length, k);
        int[] ans = new int[k];
        for (int i = Math.max(k - nums2.length, 0); i <= get_from_nums1; i++) {
            int[] res1 = new int[i];
            int[] res2 = new int[k - i];
            int[] res = new int[k];
            res1 = solve(nums1, i);
            res2 = solve(nums2, k - i);
            int pos1 = 0, pos2 = 0, tpos = 0;
            
            while (res1.length > 0 && res2.length > 0 && pos1 < res1.length && pos2 < res2.length) {
                if (compare(res1, pos1, res2, pos2))
                    res[tpos++] = res1[pos1++];
                else
                    res[tpos++] = res2[pos2++];
            }
            while (pos1 < res1.length)
                res[tpos++] = res1[pos1++];
            while (pos2 < res2.length)
                res[tpos++] = res2[pos2++];

            if (!compare(ans, 0, res, 0))
                ans = res;
        }

        return ans;
    }

    public boolean compare(int[] nums1, int start1, int[] nums2, int start2) {
        for (; start1 < nums1.length && start2 < nums2.length; start1++, start2++) {
            if (nums1[start1] > nums2[start2]) return true;
            if (nums1[start1] < nums2[start2]) return false;
        }
        return start1 != nums1.length;
    }

    public int[] solve(int[] nums, int k) {
        int[] res = new int[k];
        int len = 0;
        for (int i = 0; i < nums.length; i++) {
            while (len > 0 && len + nums.length - i > k && res[len - 1] < nums[i]) {
                len--;
            }
            if (len < k)
                res[len++] = nums[i];
        }
        return res;
    } }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0321_CreateMaximumNumber_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0321_create_maximum_number/java/Solution0321_CreateMaximumNumber_Approach1Test.java)
- [`Solution0321_CreateMaximumNumber_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0321_create_maximum_number/java/Solution0321_CreateMaximumNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
