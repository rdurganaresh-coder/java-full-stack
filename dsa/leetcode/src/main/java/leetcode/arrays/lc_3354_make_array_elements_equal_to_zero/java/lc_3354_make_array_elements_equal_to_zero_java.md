<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3354 — Make Array Elements Equal to Zero

### *Arrays, Hashing & Greedy · Array, Simulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3354** | 🟢 Easy | Array, Simulation, Prefix Sum | [`Solution3354_MakeArrayElementsEqualToZero_Approach1.java`](./Solution3354_MakeArrayElementsEqualToZero_Approach1.java) · [`Solution3354_MakeArrayElementsEqualToZero_Approach2.java`](./Solution3354_MakeArrayElementsEqualToZero_Approach2.java) · [`Solution3354_MakeArrayElementsEqualToZero_Approach3.java`](./Solution3354_MakeArrayElementsEqualToZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/make-array-elements-equal-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Start by selecting a starting position `curr` such that `nums[curr] == 0`, and choose a movement **direction** of either left or right.

After that, you repeat the following process:

  * If `curr` is out of the range `[0, n - 1]`, this process ends.
  * If `nums[curr] == 0`, move in the current direction by **incrementing** `curr` if you are moving right, or **decrementing** `curr` if you are moving left.
  * Else if `nums[curr] > 0`: 
    * Decrement `nums[curr]` by 1.
    * **Reverse** your movement direction (left becomes right and vice versa).
    * Take a step in your new direction.



A selection of the initial position `curr` and movement direction is considered **valid** if every element in `nums` becomes 0 by the end of the process.

Return the number of possible **valid** selections.

**Example 1:**

**Input:** nums = [1,0,2,0,3]

**Output:** 2

**Explanation:**

The only possible valid selections are the following:

  * Choose `curr = 3`, and a movement direction to the left. 
    * `[1,0,2,**_0_** ,3] -> [1,0,**_2_** ,0,3] -> [1,0,1,**_0_** ,3] -> [1,0,1,0,**_3_**] -> [1,0,1,**_0_** ,2] -> [1,0,**_1_** ,0,2] -> [1,0,0,**_0_** ,2] -> [1,0,0,0,**_2_**] -> [1,0,0,**_0_** ,1] -> [1,0,**_0_** ,0,1] -> [1,**_0_** ,0,0,1] -> [**_1_** ,0,0,0,1] -> [0,**_0_** ,0,0,1] -> [0,0,**_0_** ,0,1] -> [0,0,0,**_0_** ,1] -> [0,0,0,0,**_1_**] -> [0,0,0,0,0]`.
  * Choose `curr = 3`, and a movement direction to the right. 
    * `[1,0,2,**_0_** ,3] -> [1,0,2,0,**_3_**] -> [1,0,2,**_0_** ,2] -> [1,0,**_2_** ,0,2] -> [1,0,1,**_0_** ,2] -> [1,0,1,0,**_2_**] -> [1,0,1,**_0_** ,1] -> [1,0,**_1_** ,0,1] -> [1,0,0,**_0_** ,1] -> [1,0,0,0,**_1_**] -> [1,0,0,**_0_** ,0] -> [1,0,**_0_** ,0,0] -> [1,**_0_** ,0,0,0] -> [**_1_** ,0,0,0,0] -> [0,0,0,0,0].`



**Example 2:**

**Input:** nums = [2,3,4,0,4,1,0]

**Output:** 0

**Explanation:**

There are no possible valid selections.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 100`
  * There is at least one element `i` where `nums[i] == 0`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3354_MakeArrayElementsEqualToZero_Approach1.java`](./Solution3354_MakeArrayElementsEqualToZero_Approach1.java)

```java
import java.util.*;

public class Solution3354_MakeArrayElementsEqualToZero_Approach1 {

    public int countValidSelections(int[] nums) {
        int count = 0;
        int nonZeros = 0;
        int n = nums.length;
        for (int x : nums) if (x > 0) nonZeros++;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                if (isValid(nums, nonZeros, i, -1)) count++;
                if (isValid(nums, nonZeros, i, 1)) count++;
            }
        }
        return count;
    }

    private boolean isValid(
        int[] nums,
        int nonZeros,
        int start,
        int direction
    ) {
        int n = nums.length;
        int curr = start;
        int[] temp = nums.clone();
        while (nonZeros > 0 && curr >= 0 && curr < n) {
            if (temp[curr] > 0) {
                temp[curr]--;
                direction *= -1;
                if (temp[curr] == 0) nonZeros--;
            }
            curr += direction;
        }
        return nonZeros == 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3354_MakeArrayElementsEqualToZero_Approach2.java`](./Solution3354_MakeArrayElementsEqualToZero_Approach2.java)

```java
import java.util.*;

public class Solution3354_MakeArrayElementsEqualToZero_Approach2 {

    public int countValidSelections(int[] nums) {
        int n = nums.length;
        int ans = 0;
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        int leftSum = 0;
        int rightSum = sum;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                if (leftSum - rightSum >= 0 && leftSum - rightSum <= 1) {
                    ans++;
                }
                if (rightSum - leftSum >= 0 && rightSum - leftSum <= 1) {
                    ans++;
                }
            } else {
                leftSum += nums[i];
                rightSum -= nums[i];
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: ✅ Step-Wise Explanation [C++/Python/Java] — [`Solution3354_MakeArrayElementsEqualToZero_Approach3.java`](./Solution3354_MakeArrayElementsEqualToZero_Approach3.java)

#### 📝 Explanation

**🚀 Approach**

- We use :
    - `ls` to track **left sum**.
    - `rs` to track **right sum**.
    - `cases` to track number of **possible cases**.
- We just traverse through the vector and check that whenever the **left sum and right sums are equal** and for each `0` in the array :
    - if `ls == rs`, then we **increement** `cases += 2`, because from that `0` onwards, we have 2 moves either going left or right and **both** would be **valid**.
    - if `ls == rs - 1` or `rs == ls - 1` i.e the difference between **left and right sum == 1** then we just use `cases++`, because **only one** of the directions is valid.
- Finally we return the number of possible cases `cases`.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/make-array-elements-equal-to-zero/solutions/7306598/)_

```java
import java.util.*;

public class Solution3354_MakeArrayElementsEqualToZero_Approach3 {
    public int countValidSelections(int[] nums) {
        int total = 0, ls = 0, cases = 0;
        for (int num : nums) total += num;

        for (int num : nums) {
            int rs = total - ls - num;
            if (num == 0) {
                if (ls == rs) {
                    cases += 2;
                } else if (ls == rs - 1 || ls - 1 == rs) {
                    cases += 1;
                }
            }
            ls += num;
        }
        return cases;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3354_MakeArrayElementsEqualToZero_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3354_make_array_elements_equal_to_zero/java/Solution3354_MakeArrayElementsEqualToZero_Approach1Test.java)
- [`Solution3354_MakeArrayElementsEqualToZero_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3354_make_array_elements_equal_to_zero/java/Solution3354_MakeArrayElementsEqualToZero_Approach2Test.java)
- [`Solution3354_MakeArrayElementsEqualToZero_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3354_make_array_elements_equal_to_zero/java/Solution3354_MakeArrayElementsEqualToZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
