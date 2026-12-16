<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2996 — Smallest Missing Integer Greater Than Sequential Prefix Sum

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2996** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1.java`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1.java) · [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2.java`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2.java) · [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3.java`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

**Note:** The updated title is **"Smallest Missing Integer Greater Than or Equal to Sequential Prefix Sum".**

You are given a **0-indexed** array of integers `nums`.

A prefix `nums[0..i]` is **sequential** if, for all `1 <= j <= i`, `nums[j] = nums[j - 1] + 1`. In particular, the prefix consisting only of `nums[0]` is **sequential**.

Return _the**smallest** integer_ `x` _missing from_ `nums` _such that_ `x` _is greater than or equal to the sum of the**longest** sequential prefix._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,2,5]
    **Output:** 6
    **Explanation:** The longest sequential prefix of nums is [1,2,3] with a sum of 6. 6 is not in the array, therefore 6 is the smallest missing integer greater than or equal to the sum of the longest sequential prefix.
    

**Example 2:**
    
    
    **Input:** nums = [3,4,5,1,12,14,13]
    **Output:** 15
    **Explanation:** The longest sequential prefix of nums is [3,4,5] with a sum of 12. 12, 13, and 14 belong to the array while 15 does not. Therefore 15 is the smallest missing integer greater than or equal to the sum of the longest sequential prefix.
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1.java`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1.java)

```java
import java.util.*;

public class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1 {

    public int missingInteger(int[] nums) {
        int n = nums.length;
        Set<Integer> numSet = new HashSet<>(n);
        for (int num : nums) {
            numSet.add(num);
        }
        int total = nums[0];

        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                total += nums[i];
            } else {
                break;
            }
        }

        while (numSet.contains(total)) {
            total += 1;
        }

        return total;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2.java`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2.java)

```java
import java.util.*;

public class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2 {

    public int missingInteger(int[] nums) {
        int n = nums.length;
        Set<Integer> numSet = new HashSet<>(n);
        for (int num : nums) {
            numSet.add(num);
        }
        int prefixLen = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                prefixLen += 1;
            } else {
                break;
            }
        }

        int total = ((nums[prefixLen - 1] + nums[0]) * prefixLen) / 2;
        while (numSet.contains(total)) {
            total += 1;
        }

        return total;
    }
}
```

### 💡 Approach 3: Using Hash Set → Boolean Array | Optimal Solution | Beats 100% — [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3.java`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3.java)

#### 📝 Explanation

**Intuition**

First, we need to find the $longest~sequential~prefix$.
- Starting from the $first~element$, we keep adding elements as long as each element is exactly $1$ greater than the previous one.

**For example**

{:align=center}

Now, we need the $smallest~missing~integer$ that is at least equal to $sum$.

- Starting from the $sum$, we keep increasing $+1$ until we found a values that does not exist in the array:

In this case:

{:align=center}

Since $21$ is not present, it is the answer.

---

**Using Hash Set**

- We put every element into a $hash~set$.
- Then, we compute the sequential prefix $sum$.
- Starting from the $sum$, we check if the value exists in the set:
  - We keep $increasing$ the $sum$ by $1$, until we find the first missing value.

**Time Complexity:** $O(n)$
**Space Complexity:** $O(n)$

---

**Optimization**

The idea is the same as the previous approach, but since $$1\le nums[i]\le50$$:

A $bitset/boolean~array$ is enough to record the existence of each value:

* A size of at least $51$ is used (since the array is $0$-based),
  - but we adjust this to $52$, so we can also check numbers greater than $50$.
* We compute the sequential prefix $sum$, and concurrently mark the values as $seen$.
* If the sum is greater than $50$, we can return it immediately since it already exceed the $seen$ array.

Finally, we check the $seen~array$ starting from the $sum$:
- When $seen[i]$ is $false$, we have found the first missing value.

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/solutions/8453461/)_

```java
import java.util.*;

public class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3 {
    public int missingInteger(int[] A) {
        int n = A.length;
        Set<Integer> seen = new HashSet<>(n);

        for (int num : A)
            seen.add(num);
        int sum = A[0];

        for (int i = 1; i < n; i++) {
            if (A[i] == A[i - 1] + 1)
                sum += A[i];
            else break;
        }

        while (seen.contains(sum))
            sum++;

        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum/java/Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1Test.java)
- [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum/java/Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2Test.java)
- [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum/java/Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
