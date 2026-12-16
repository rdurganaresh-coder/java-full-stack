<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1995 — Count Special Quadruplets

### *Arrays, Hashing & Greedy · Array, Hash Table, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1995** | 🟢 Easy | Array, Hash Table, Enumeration | [`Solution1995_CountSpecialQuadruplets.java`](./Solution1995_CountSpecialQuadruplets.java) | [Open Problem](https://leetcode.com/problems/count-special-quadruplets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums`, return _the number of**distinct** quadruplets_ `(a, b, c, d)` _such that:_

  * `nums[a] + nums[b] + nums[c] == nums[d]`, and
  * `a < b < c < d`



**Example 1:**
    
    
    **Input:** nums = [1,2,3,6]
    **Output:** 1
    **Explanation:** The only quadruplet that satisfies the requirement is (0, 1, 2, 3) because 1 + 2 + 3 == 6.
    

**Example 2:**
    
    
    **Input:** nums = [3,3,6,4,5]
    **Output:** 0
    **Explanation:** There are no such quadruplets in [3,3,6,4,5].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1,3,5]
    **Output:** 4
    **Explanation:** The 4 quadruplets that satisfy the requirement are:
    - (0, 1, 2, 3): 1 + 1 + 1 == 3
    - (0, 1, 3, 4): 1 + 1 + 3 == 5
    - (0, 2, 3, 4): 1 + 1 + 3 == 5
    - (1, 2, 3, 4): 1 + 1 + 3 == 5
    

**Constraints:**

  * `4 <= nums.length <= 50`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Beats 88% | Java — [`Solution1995_CountSpecialQuadruplets.java`](./Solution1995_CountSpecialQuadruplets.java)

#### 📝 Explanation

**Approach**

- The variable `rez` is used to store the total number of valid quadruplets found
- The variable `len` stores the length of the input array `nums` to avoid repeated calls to `nums.length`
- Iterate over the array using four nested loops to ensure the index order `a < b < c < d`
	- The outer loop iterates with index `a` from `0` to `len - 1`
		- The second loop iterates with index `b` from `a + 1` to `len - 1`
			- The third loop iterates with index `c` from `b + 1` to `len - 1`
				- The innermost loop iterates with index `d` from `c + 1` to `len - 1`
					- For each combination of indices, compute the sum `nums[a] + nums[b] + nums[c]`
					- Compare the computed sum with `nums[d]`
					- If the values are equal, increment `rez` by `1`
- After all possible index combinations are checked, return the final value of `rez`

**Complexity**

- Time complexity:
O(n^4) - Four nested loops iterate over all possible quadruplets in the array

- Space complexity:
O(1) - Only constant extra space is used regardless of input size

_Explanation source: [original post](https://leetcode.com/problems/count-special-quadruplets/solutions/7536281/)_

```java
import java.util.*;

public class Solution1995_CountSpecialQuadruplets {
    public int countQuadruplets(int[] nums) {

        int rez = 0;
        int len = nums.length;

        for (int a = 0; a < len; a++) {
            for (int b = a + 1; b < len; b++) {
                for (int c = b + 1; c < len; c++) {
                    for (int d = c + 1; d < len; d++) {

                        if ((nums[a] + nums[b] + nums[c]) == nums[d]) {
                            rez++;
                        }
                    }
                }
            }
        }
        return rez;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1995_CountSpecialQuadrupletsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1995_count_special_quadruplets/java/Solution1995_CountSpecialQuadrupletsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
