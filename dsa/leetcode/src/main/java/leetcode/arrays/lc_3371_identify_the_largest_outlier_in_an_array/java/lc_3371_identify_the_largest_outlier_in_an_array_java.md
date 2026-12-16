<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3371 — Identify the Largest Outlier in an Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3371** | 🟡 Medium | Array, Hash Table, Counting, Enumeration | [`Solution3371_IdentifyTheLargestOutlierInAnArray_Approach1.java`](./Solution3371_IdentifyTheLargestOutlierInAnArray_Approach1.java) · [`Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2.java`](./Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. This array contains `n` elements, where **exactly** `n - 2` elements are **special****numbers**. One of the remaining **two** elements is the _sum_ of these **special numbers** , and the other is an **outlier**.

An **outlier** is defined as a number that is _neither_ one of the original special numbers _nor_ the element representing the sum of those numbers.

**Note** that special numbers, the sum element, and the outlier must have **distinct** indices, but _may_ share the **same** value.

Return the **largest****** potential**outlier** in `nums`.

**Example 1:**

**Input:** nums = [2,3,5,10]

**Output:** 10

**Explanation:**

The special numbers could be 2 and 3, thus making their sum 5 and the outlier 10.

**Example 2:**

**Input:** nums = [-2,-1,-3,-6,4]

**Output:** 4

**Explanation:**

The special numbers could be -2, -1, and -3, thus making their sum -6 and the outlier 4.

**Example 3:**

**Input:** nums = [1,1,1,1,1,5,5]

**Output:** 5

**Explanation:**

The special numbers could be 1, 1, 1, 1, and 1, thus making their sum 5 and the other 5 as the outlier.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `-1000 <= nums[i] <= 1000`
  * The input is generated such that at least **one** potential outlier exists in `nums`.

---

## ☕ Java Solutions

### 💡 Approach 1: Python3 || 6 lines, sort and check  || T/S: 51% / 58% — [`Solution3371_IdentifyTheLargestOutlierInAnArray_Approach1.java`](./Solution3371_IdentifyTheLargestOutlierInAnArray_Approach1.java)

#### 📝 Explanation

Here's the intuition:
- The problem is equivalent to removing each distinct integer in `nums`, and then determining whether there still exists an integer in that revised array that is exactly half the sum  of that array.

Here's the plan:
1. We determine the sum of `nums`, construct a *Counter* for `nums`, and sort `the keys of the counter`in non-increasing order.

2. We iterate through the sorted keys with respect to the intuition above.
3. When we encounter an integer that meets the criterion above, we return it as the solution.

[https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/submissions/1467064288/](https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/submissions/1467064288/)

I could be wrong, but I think that time complexity is *O*(*N* + *M* log *M*) and space complexity is *O*(*M*), in which *N* ~ `len(nums)` and *M* ~ distinct integers in `nums`.

_Explanation source: [original post](https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/solutions/6098939/)_

```java
import java.util.*;

public class Solution3371_IdentifyTheLargestOutlierInAnArray_Approach1 {
    public int getLargestOutlier(int[] nums) {
        Map<Integer, Integer> ctr = new HashMap<>();
        int sm = 0;

        for (int num : nums) {
            ctr.put(num, ctr.getOrDefault(num, 0) + 1);
            sm += num;
        }

        List<Integer> cands = new ArrayList<>(ctr.keySet());
        cands.sort(Collections.reverseOrder());

        for (int n : cands) {
            int d = (sm - n) / 2;
            int m = (sm - n) % 2;
            if (m == 0 && ctr.containsKey(d) && (d != n || ctr.get(d) > 1)) {
                return n;
            }
        }

        return -1; 
    }
}
```

### 💡 Approach 2: Beats 100%...Freq Array!! — [`Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2.java`](./Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2.java)

#### 📝 Explanation

**Intuition**

At first glance, the problem seems to be about identifying an outlier in the array where one of the numbers is the sum of the special numbers in the array, and the other is the actual outlier. Our primary challenge is efficiently identifying the largest outlier from the given array, leveraging the constraints that one element is the sum of the special numbers, and the other is an outlier.

**Approach**

1. Frequency Array: We will use a frequency array to count how often each number appears in the array. Since the values in the array can be negative, we'll use an offset (1000 in this case) to make sure we can map negative values to non-negative indices.
1. Sum of All Elements: We calculate the total sum of the array. This sum will help in calculating potential candidates for the outlier by subtracting the current number.
1. Iterating Through Each Number:
    - For each element in the array, we subtract that element from the total sum. This gives us the sum of the remaining elements, which is potentially the sum of the special numbers.
    - If the remaining sum is even, we check if half of the remaining sum exists in the frequency array (since two special numbers must sum up to this remaining value).
1. Validating the Outlier: If the remaining sum is valid, and the corresponding element is found in the array, we conclude that the current element is the outlier.
1. Returning the Largest Outlier: During the iteration, we will track the largest outlier and return it as the result.

**Complexity**

- Time complexity:
    - The first loop to calculate the sum and populate the frequency array takes O(n), where n is the length of the array.
    - The second loop to check for each potential outlier also takes O(n).
    - So, the overall time complexity is O(n).

- Space complexity:
    - We are using a frequency array of fixed size (2001 elements) to handle the range of values from -1000 to 1000. This array takes up O(1) space, as its size does not depend on the input size.
    - The space complexity is therefore O(n) due to the space required for storing the input array.

_Explanation source: [original post](https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/solutions/6612086/)_

```java
import java.util.*;

public class Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2 {
    public int getLargestOutlier(int[] nums) {
        int n = nums.length;
        int[] freq = new int[2001];
        int sum = 0;
        for (int num : nums) {
            freq[num + 1000]++;
            sum += num;
        }
        int max = -1000;
        for (int num : nums) {
            int rem = sum - num - num;
            if (rem + 1000 >= 0 && rem + 1000 <= 2000 && freq[rem + 1000] > (rem == num ? 1 : 0)) {
                max = Math.max(rem, max);
            }
        }
        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3371_IdentifyTheLargestOutlierInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3371_identify_the_largest_outlier_in_an_array/java/Solution3371_IdentifyTheLargestOutlierInAnArray_Approach1Test.java)
- [`Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3371_identify_the_largest_outlier_in_an_array/java/Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
