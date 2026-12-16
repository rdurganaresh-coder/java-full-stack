<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2040 — Kth Smallest Product of Two Sorted Arrays

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2040** | 🔴 Hard | Array, Binary Search | [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1.java`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1.java) · [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2.java`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2.java) · [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3.java`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/kth-smallest-product-of-two-sorted-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two **sorted 0-indexed** integer arrays `nums1` and `nums2` as well as an integer `k`, return _the_`k^th` _(**1-based**) smallest product of _`nums1[i] * nums2[j]`_where_`0 <= i < nums1.length` _and_`0 <= j < nums2.length`. 

**Example 1:**
    
    
    **Input:** nums1 = [2,5], nums2 = [3,4], k = 2
    **Output:** 8
    **Explanation:** The 2 smallest products are:
    - nums1[0] * nums2[0] = 2 * 3 = 6
    - nums1[0] * nums2[1] = 2 * 4 = 8
    The 2^nd smallest product is 8.
    

**Example 2:**
    
    
    **Input:** nums1 = [-4,-2,0,3], nums2 = [2,4], k = 6
    **Output:** 0
    **Explanation:** The 6 smallest products are:
    - nums1[0] * nums2[1] = (-4) * 4 = -16
    - nums1[0] * nums2[0] = (-4) * 2 = -8
    - nums1[1] * nums2[1] = (-2) * 4 = -8
    - nums1[1] * nums2[0] = (-2) * 2 = -4
    - nums1[2] * nums2[0] = 0 * 2 = 0
    - nums1[2] * nums2[1] = 0 * 4 = 0
    The 6^th smallest product is 0.
    

**Example 3:**
    
    
    **Input:** nums1 = [-2,-1,0,1,2], nums2 = [-3,-1,2,4,5], k = 3
    **Output:** -6
    **Explanation:** The 3 smallest products are:
    - nums1[0] * nums2[4] = (-2) * 5 = -10
    - nums1[0] * nums2[3] = (-2) * 4 = -8
    - nums1[4] * nums2[0] = 2 * (-3) = -6
    The 3^rd smallest product is -6.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 5 * 10^4`
  * `-10^5 <= nums1[i], nums2[j] <= 10^5`
  * `1 <= k <= nums1.length * nums2.length`
  * `nums1` and `nums2` are sorted.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1.java`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1.java)

```java
import java.util.*;

public class Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1 {

    int f(int[] nums2, long x1, long v) {
        int n2 = nums2.length;
        int left = 0, right = n2 - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            long prod = (long) nums2[mid] * x1;
            if ((x1 >= 0 && prod <= v) || (x1 < 0 && prod > v)) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        if (x1 >= 0) {
            return left;
        } else {
            return n2 - left;
        }
    }

    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        int n1 = nums1.length;
        long left = -10000000000L, right = 10000000000L;
        while (left <= right) {
            long mid = (left + right) / 2;
            long count = 0;
            for (int i = 0; i < n1; i++) {
                count += f(nums2, nums1[i], mid);
            }
            if (count < k) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2.java`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2.java)

```java
import java.util.*;

public class Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2 {

    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        int n1 = nums1.length, n2 = nums2.length;
        int pos1 = 0, pos2 = 0;
        while (pos1 < n1 && nums1[pos1] < 0) {
            pos1++;
        }
        while (pos2 < n2 && nums2[pos2] < 0) {
            pos2++;
        }
        long left = (long) -1e10, right = (long) 1e10;
        while (left <= right) {
            long mid = (left + right) / 2;
            long count = 0;
            int i1 = 0, i2 = pos2 - 1;
            while (i1 < pos1 && i2 >= 0) {
                if ((long) nums1[i1] * nums2[i2] > mid) {
                    i1++;
                } else {
                    count += pos1 - i1;
                    i2--;
                }
            }
            i1 = pos1;
            i2 = n2 - 1;
            while (i1 < n1 && i2 >= pos2) {
                if ((long) nums1[i1] * nums2[i2] > mid) {
                    i2--;
                } else {
                    count += i2 - pos2 + 1;
                    i1++;
                }
            }
            i1 = 0;
            i2 = pos2;
            while (i1 < pos1 && i2 < n2) {
                if ((long) nums1[i1] * nums2[i2] > mid) {
                    i2++;
                } else {
                    count += n2 - i2;
                    i1++;
                }
            }
            i1 = pos1;
            i2 = 0;
            while (i1 < n1 && i2 < pos2) {
                if ((long) nums1[i1] * nums2[i2] > mid) {
                    i1++;
                } else {
                    count += n1 - i1;
                    i2++;
                }
            }
            if (count < k) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
```

### 💡 Approach 3: 🔍 Can You Find the Kth Smallest Product? – Beats 100% – Explained with [Video] – C++/Java/Python/JS — [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3.java`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3.java)

#### 📝 Explanation

**YouTube Video Explanation**

**If you want a video for this question please write in the comments**

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given two **sorted integer arrays** `nums1` and `nums2`, and we need to find the **k-th smallest product** of all possible pairs `(nums1[i] * nums2[j])`. The naive way would be to generate all products and sort them—but that would be **too slow**, especially with up to 2.5 billion possible pairs!

Instead, we can treat this as a **search problem**. The key insight is that **the number of products less than or equal to some value `x` is monotonic**, meaning it either stays the same or increases as `x` increases. This allows us to use **binary search** to find the smallest value such that **at least `k` products** are `≤ x`.

---

**🚀 Approach**

<!-- Describe your approach to solving the problem. -->
1. **Binary Search the Answer:**

   * Define a range: `l = -1e10`, `r = 1e10` (since product values can be large and can be negative).
   * Perform binary search: in each step, check if **at least `k` pairs** have product ≤ `mid = (l + r) / 2`.
   * If yes → try smaller values (`r = mid`), else → search higher (`l = mid + 1`).

2. **Count Products ≤ `mid`:**

   * Use a helper function to count the number of pairs `(i, j)` such that `nums1[i] * nums2[j] ≤ mid`.
   * Since arrays are sorted, we can:

     * For each `a` in `nums1`, find how many `b`s in `nums2` satisfy `a * b ≤ mid` using **binary search**.
   * Special care is needed to handle **negative values**, **positive values**, and **zeroes** separately.

3. **Return `l`**:

   * After binary search converges, `l` will be the smallest number such that at least `k` products ≤ `l`, which is exactly the **k-th smallest product**.

---

**🧮 Complexity Analysis**

Let:

* `n = len(nums1)`
* `m = len(nums2)`

**✅ **Time Complexity**

* Binary Search runs in `O(log(max_product))` iterations where `max_product ≈ 1e10`.
* In each iteration, we count how many products are ≤ `mid`.

  * This takes `O(n log m)` using binary search in `nums2` for each element in `nums1`.

**Total Time:**

This is efficient enough for inputs up to `5 * 10^4`.

**✅ **Space Complexity**

* `O(1)` extra space, ignoring input and output.

---

**🧩 Binary Search Logic**

| Step                                  | Description                                                  |
| ------------------------------------- | ------------------------------------------------------------ |
| Binary Search Range                   | `[-1e10, 1e10]`                                              |
| Mid Check                             | Count of products `≤ mid` using two-pointer or binary search |
| Handle Negatives/Positives Separately | Needed because multiplication rules differ for signs         |
| Stop Condition                        | When `l == r`, we have found the k-th smallest product       |
| Optimization                          | No need to generate all pairs—only count using smart math!   |

---

**🎯 Step By Step Explanation**

**🧠 **Key Idea**

* Divide arrays into **negative** and **positive** numbers.
* Count total **negative products**, **zero products**, and **positive products**.
* Use **binary search** on the product value range to find the minimum product such that there are at least `k` products less than or equal to it.

**📘 **Example**

Input:

---

**1️⃣ Step: Divide Arrays into Negative and Positive**

| Category | nums1                                 | nums2    |
| -------- | ------------------------------------- | -------- |
| Negative | `[-4, -2]` → `[4, 2]` (abs, reversed) | —        |
| Positive | `[0, 3]`                              | `[2, 4]` |

So we get:

* `A1 = [4, 2]` → reversed negatives from `nums1`
* `A2 = [0, 3]` → positives from `nums1`
* `B1 = []` → no negatives in `nums2`
* `B2 = [2, 4]`

---

**2️⃣ Step: Count Negative Products**

Formula:

→ So, 4 **negative** products.

We want the 6th smallest product. That means it's the **2nd positive** product.

---

**3️⃣ Step: Binary Search Over Product Space**

Search space:

* `l = 0`, `r = 1e10`

We're doing binary search to find the smallest number such that the **number of products ≤ m** is at least `k`.

**Visual Explanation**

| Mid (m) | Products ≤ m | Action       |
| ------- | ------------ | ------------ |
| 5e9     | All          | Move `r = m` |
| ...     |              |              |
| ?       | Just enough  | Return m     |

---

**4️⃣ Step: Count Products ≤ m**

Use helper function:

For each `a` in `A`, move pointer in `B` from right to left until `a * B[j] <= m`.
Count = `j + 1` for that `a`.

Repeat for `A1 & B1`, `A2 & B2`.

---

**✅ Final Result**

After binary search completes, we return `sign * l`, where:

* `sign = -1` if we are counting negative side
* `sign = 1` for positive side

In this example, the **6th smallest product is `0`**.

---

**📊 Final Product Order Table (for clarity)**

| i | nums1\[i] | j | nums2\[j] | Product |
| - | --------- | - | --------- | ------- |
| 0 | -4        | 1 | 4         | -16     |
| 0 | -4        | 0 | 2         | -8      |
| 1 | -2        | 1 | 4         | -8      |
| 1 | -2        | 0 | 2         | -4      |
| 2 | 0         | 0 | 2         | 0       |
| 2 | 0         | 1 | 4         | 0       |
| 3 | 3         | 0 | 2         | 6       |
| 3 | 3         | 1 | 4         | 12      |

Sorted products:
**\[-16, -8, -8, -4, 0, 0, 6, 12]**
→ `6th smallest` = **0**

---

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-product-of-two-sorted-arrays/solutions/6882340/)_

```java
import java.util.*;

public class Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3 {
    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        List<Integer> A1 = new ArrayList<>();
        List<Integer> A2 = new ArrayList<>();
        List<Integer> B1 = new ArrayList<>();
        List<Integer> B2 = new ArrayList<>();

        separate(nums1, A1, A2);
        separate(nums2, B1, B2);

        long negCount = 1L * A1.size() * B2.size() + 1L * A2.size() * B1.size();
        int sign = 1;

        if (k > negCount) {
            k -= negCount;
        } else {
            k = negCount - k + 1;
            sign = -1;
            List<Integer> temp = B1;
            B1 = B2;
            B2 = temp;
        }

        long l = 0, r = (long) 1e10;
        while (l < r) {
            long m = (l + r) / 2;
            if (numProductNoGreaterThan(A1, B1, m) + numProductNoGreaterThan(A2, B2, m) >= k) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        return sign * l;
    }

    private void separate(int[] nums, List<Integer> A1, List<Integer> A2) {
        for (int a : nums) {
            if (a < 0) {
                A1.add(-a);
            } else {
                A2.add(a);
            }
        }
        Collections.reverse(A1);
    }

    private long numProductNoGreaterThan(List<Integer> A, List<Integer> B, long m) {
        long count = 0;
        int j = B.size() - 1;
        for (int a : A) {
            while (j >= 0 && 1L * a * B.get(j) > m) {
                j--;
            }
            count += j + 1;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2040_kth_smallest_product_of_two_sorted_arrays/java/Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1Test.java)
- [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2040_kth_smallest_product_of_two_sorted_arrays/java/Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2Test.java)
- [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2040_kth_smallest_product_of_two_sorted_arrays/java/Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
