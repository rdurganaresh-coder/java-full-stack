<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3487 — Maximum Unique Subarray Sum After Deletion

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3487** | 🟢 Easy | Array, Hash Table, Greedy | [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1.java`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1.java) · [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2.java`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2.java) · [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3.java`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

You are allowed to delete any number of elements from `nums` without making it **empty**. After performing the deletions, select a subarray of `nums` such that:

  1. All elements in the subarray are **unique**.
  2. The sum of the elements in the subarray is **maximized**.



Return the **maximum sum** of such a subarray.

**Example 1:**

**Input:** nums = [1,2,3,4,5]

**Output:** 15

**Explanation:**

Select the entire array without deleting any element to obtain the maximum sum.

**Example 2:**

**Input:** nums = [1,1,0,1,1]

**Output:** 1

**Explanation:**

Delete the element `nums[0] == 1`, `nums[1] == 1`, `nums[2] == 0`, and `nums[3] == 1`. Select the entire array `[1]` to obtain the maximum sum.

**Example 3:**

**Input:** nums = [1,2,-1,-2,1,0,-1]

**Output:** 3

**Explanation:**

Delete the elements `nums[2] == -1` and `nums[3] == -2`, and select the subarray `[2, 1]` from `[1, 2, 1, 0, -1]` to obtain the maximum sum.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1.java`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1.java)

```java
import java.util.*;

public class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1 {

    public int maxSum(int[] nums) {
        Set<Integer> positiveNumsSet = new HashSet<>();
        for (int num : nums) {
            if (num > 0) {
                positiveNumsSet.add(num);
            }
        }
        if (positiveNumsSet.isEmpty()) {
            return Arrays.stream(nums).max().getAsInt();
        }
        return positiveNumsSet.stream().mapToInt(Integer::intValue).sum();
    }
}
```

### 💡 Approach 2: Visual Explanation || Easy 100% || Proof of Greedy Approach — [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2.java`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2.java)

#### 📝 Explanation

$\textbf{General case:}$
<div align='center'>

</div>

- To implement the general case:
  - Collect all unique elements (in a HashSet/Set/Unordered set):
  - Filter all the positives in the unique set.
  - Return the total sum of the positive values.

- Alternatively, you can use $\color{orange}Fix-Sized~Array$ of $101$ elements instead of Set.

> See the proof below for why the Greedy Approach works.

---

$\textbf{Special Cases:}$

$\text{1.) All negative values:}$
<details>
	<summary><strong>Show Figure 1:</strong></summary>
    <div align='center'>

    </div>
</details>

- When all numbers are negative, just return the $\color{orange}highest~unique~value$.

---
$\text{2.) All non-distinct values:}$
<details>
	<summary><strong>Show Figure 2:</strong></summary>
    <div align='center'>

    </div>
</details>

- When all numbers are same, just return the $\color{orange}first~element$.
---

$\text{Trivial cases:}$
<details>
	<summary><strong>Show Figure 3:</strong></summary>
    <div align='center'>

    </div>
</details>

- ex: if all numbers are unique, we return the $\color{orange}sum~of~all~values$.
- another  trivial case is when there only one element, single postive & negative, etc.

---

$\textbf{Hash Set | Functional Codes}:$

$\textbf{Fix-Sized Array}:$

</div>

---

$\text{Time Complexity}: O(n)$
$\text{Space Complexity}: O(n) (hashset) ~or~O(1)(array)$

---

$\text{Proof of the Greedy Algorithm:}$

Let's formally state the algorithm:

- Collect all unique elements from the array into a set $U$.
- Filter all positive elements from $U$ to obtain set:
$$
\begin{aligned}
P={x∈U:x>0}
\end{aligned}
$$
- Return $∑_{x∈P}x$.

<details>
	<summary><strong>Show Lemmas:</strong></summary>
    <div align='center'>

    </div>
</details>

<details>
	<summary><strong>Show Main Proof<em> (Reductio ad absurdum):</strong></summary>
<div align='center'>

    </div>
</details>

 ---

<div align='center'>

_Explanation source: [original post](https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/solutions/7000823/)_

```java
import java.util.*;

public class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2 {
    public int maxSum(int[] nums) {
        // Check if all elements are negative
        boolean allNegative = true;
        int maxValue = Integer.MIN_VALUE;
        for (int n : nums) {
            if (n >= 0) {
                allNegative = false;
            }
            if (n > maxValue) {
                maxValue = n;
            }
        }
        if (allNegative)
            return maxValue;

        // Use a set to remove duplicates
        Set<Integer> unique = new HashSet<>();
        for (int n : nums) {
            unique.add(n);
        }

        // Sum all positive numbers from the set
        int sum = 0;
        for (int val : unique) {
            if (val > 0) {
                sum += val;
            }
        }

        return sum;
    }
}
```

### 💡 Approach 3: Double Pass to Single Pass Code Transit, Diagram - Dry Runs, NO GPT || Easy, Intuit Code [Beginner] — [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3.java`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3.java)

#### 📝 Explanation

**Video Explanation**

[ Video is in Hindi, English Audio can be changable from setting, in few hours ]

**Lecture Notes & Thinking Analogy**

**Edge Case**

> Time complexity: `O( 2*N )` Space complexity: `O( 100 )`

> Time complexity: `O( N )` Space complexity: `O( 100 )`

_Explanation source: [original post](https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/solutions/7001503/)_

```java
import java.util.*;

public class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3 {
    public int maxSum(int[] nums) {

        // check if all are negative
        int mn = Integer.MIN_VALUE;
        boolean pos = false;
        for (int val : nums) {
            if (val > 0) {
                pos = true;
                break;
            }
            mn = Math.max(mn, val);
        }

        if (!pos) {
            return mn;
        }

        // else answer will always a positive number or 0
        Set<Integer> set = new HashSet<>();
        int sum = 0;

        for (int val : nums) {
            if (val >= 0) {
                if (!set.contains(val)) {
                    if (val >= 0) {
                        sum += val;
                    }
                }

                set.add(val);
            }
        }

        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3487_maximum_unique_subarray_sum_after_deletion/java/Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1Test.java)
- [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3487_maximum_unique_subarray_sum_after_deletion/java/Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2Test.java)
- [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3487_maximum_unique_subarray_sum_after_deletion/java/Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
