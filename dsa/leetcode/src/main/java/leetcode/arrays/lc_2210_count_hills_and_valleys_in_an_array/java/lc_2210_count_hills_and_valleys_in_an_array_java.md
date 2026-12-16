<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2210 — Count Hills and Valleys in an Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2210** | 🟢 Easy | Array | [`Solution2210_CountHillsAndValleysInAnArray_Approach1.java`](./Solution2210_CountHillsAndValleysInAnArray_Approach1.java) · [`Solution2210_CountHillsAndValleysInAnArray_Approach2.java`](./Solution2210_CountHillsAndValleysInAnArray_Approach2.java) · [`Solution2210_CountHillsAndValleysInAnArray_Approach3.java`](./Solution2210_CountHillsAndValleysInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-hills-and-valleys-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. An index `i` is part of a **hill** in `nums` if the closest non-equal neighbors of `i` are smaller than `nums[i]`. Similarly, an index `i` is part of a **valley** in `nums` if the closest non-equal neighbors of `i` are larger than `nums[i]`. Adjacent indices `i` and `j` are part of the **same** hill or valley if `nums[i] == nums[j]`.

Note that for an index to be part of a hill or valley, it must have a non-equal neighbor on **both** the left and right of the index.

Return _the number of hills and valleys in_`nums`.

**Example 1:**
    
    
    **Input:** nums = [2,4,1,1,6,5]
    **Output:** 3
    **Explanation:**
    At index 0: There is no non-equal neighbor of 2 on the left, so index 0 is neither a hill nor a valley.
    At index 1: The closest non-equal neighbors of 4 are 2 and 1. Since 4 > 2 and 4 > 1, index 1 is a hill. 
    At index 2: The closest non-equal neighbors of 1 are 4 and 6. Since 1 < 4 and 1 < 6, index 2 is a valley.
    At index 3: The closest non-equal neighbors of 1 are 4 and 6. Since 1 < 4 and 1 < 6, index 3 is a valley, but note that it is part of the same valley as index 2.
    At index 4: The closest non-equal neighbors of 6 are 1 and 5. Since 6 > 1 and 6 > 5, index 4 is a hill.
    At index 5: There is no non-equal neighbor of 5 on the right, so index 5 is neither a hill nor a valley. 
    There are 3 hills and valleys so we return 3.
    

**Example 2:**
    
    
    **Input:** nums = [6,6,5,5,4,1]
    **Output:** 0
    **Explanation:**
    At index 0: There is no non-equal neighbor of 6 on the left, so index 0 is neither a hill nor a valley.
    At index 1: There is no non-equal neighbor of 6 on the left, so index 1 is neither a hill nor a valley.
    At index 2: The closest non-equal neighbors of 5 are 6 and 4. Since 5 < 6 and 5 > 4, index 2 is neither a hill nor a valley.
    At index 3: The closest non-equal neighbors of 5 are 6 and 4. Since 5 < 6 and 5 > 4, index 3 is neither a hill nor a valley.
    At index 4: The closest non-equal neighbors of 4 are 5 and 1. Since 4 < 5 and 4 > 1, index 4 is neither a hill nor a valley.
    At index 5: There is no non-equal neighbor of 1 on the right, so index 5 is neither a hill nor a valley.
    There are 0 hills and valleys so we return 0.
    

**Constraints:**

  * `3 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2210_CountHillsAndValleysInAnArray_Approach1.java`](./Solution2210_CountHillsAndValleysInAnArray_Approach1.java)

```java
import java.util.*;

public class Solution2210_CountHillsAndValleysInAnArray_Approach1 {

    public int countHillValley(int[] nums) {
        int res = 0; // number of peaks and valleys
        int n = nums.length;
        for (int i = 1; i < n - 1; ++i) {
            if (nums[i] == nums[i - 1]) {
                // deduplication
                continue;
            }
            int left = 0; // left side possibly unequal neighboring corresponding state
            for (int j = i - 1; j >= 0; --j) {
                if (nums[j] > nums[i]) {
                    left = 1;
                    break;
                } else if (nums[j] < nums[i]) {
                    left = -1;
                    break;
                }
            }
            int right = 0; // right side possibly unequal neighboring corresponding state
            for (int j = i + 1; j < n; ++j) {
                if (nums[j] > nums[i]) {
                    right = 1;
                    break;
                } else if (nums[j] < nums[i]) {
                    right = -1;
                    break;
                }
            }
            if (left == right && left != 0) {
                // at this time, index i is part of a peak or valley.
                ++res;
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Single Pass || Linear Time, Constant Space || Two-Pointers || Beginner-Friendly solutions  — [`Solution2210_CountHillsAndValleysInAnArray_Approach2.java`](./Solution2210_CountHillsAndValleysInAnArray_Approach2.java)

#### 📝 Explanation

$\text{CONCEPT OF THE PROBLEM:}$
<div align='center'>

</div>

---

---
$\text{Simple Explanation:}$
---
- iterate through the array from $index~1$ to $length - 2$
(since first and last elements are guranteed to have no neighbor).

<div align='center'>

</div>

- skip $consecutive~duplicates$ by comparing the $current~element$ with the $next$ one.
- use a $left$ pointer to track the $last~distinct$ element before the $current$ index.
- Now, check if the current element is greater than both neighbors $``hill"$ or smaller than both $``valley"$.
- If a hill or valley is found, $increment~count$.
- Continue the process until the end of the array.
---
- $\text{Time Complexity}: O(n)$
- $\text{Space Complexity}: O(1)$
---

_Explanation source: [original post](https://leetcode.com/problems/count-hills-and-valleys-in-an-array/solutions/7009086/)_

```java
import java.util.*;

public class Solution2210_CountHillsAndValleysInAnArray_Approach2 {
    public int countHillValley(int[] nums) {
        int count = 0;
        int left = 0;

        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[i] != nums[i + 1]) {
                if ((nums[i] > nums[left] && nums[i] > nums[i + 1]) || 
                    (nums[i] < nums[left] && nums[i] < nums[i + 1])) {
                    count++;
                }
                left = i;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Beginner Friendly || Example Walkthrough — [`Solution2210_CountHillsAndValleysInAnArray_Approach3.java`](./Solution2210_CountHillsAndValleysInAnArray_Approach3.java)

#### 📝 Explanation

**🏔️ LeetCode Problem: Count Hills and Valleys in an Array 🏞️**

You are given an integer array `nums`. A **hill** is a point that is **strictly greater than its neighbors**, and a **valley** is a point that is **strictly smaller than its neighbors**.

Your task is to return the number of hills and valleys in the array **after ignoring adjacent duplicates**.

---

**🧠 Intuition & Approach**

We need to identify hills and valleys while skipping over flat regions (i.e. repeated values).

To do this efficiently:

* Maintain a pointer `j` to track the last **non-equal** previous number.
* For each index `i` from 1 to `n-2`:

  * If `nums[j] < nums[i] > nums[i+1]` → it’s a ⛰️ hill
  * If `nums[j] > nums[i] < nums[i+1]` → it’s a 🌊 valley
* If we find a hill/valley, increase the count and move `j` to `i`

This ensures we skip over equal values and only compare meaningful changes.

---

**🙌 Found this helpful?**

**Give it an upvote!**

---

**✅ Code**

---

**💡 Example**

**Input**

**🔍 Step-by-step Walkthrough**

* i = 1: j = 0, nums\[j] = 2, nums\[i] = 4, nums\[i+1] = 1 → 2 < 4 > 1 → ⛰️ Hill → count = 1, j = 1
* i = 2: j = 1, nums\[j] = 4, nums\[i] = 1, nums\[i+1] = 1 → not valid
* i = 3: j = 1, nums\[j] = 4, nums\[i] = 1, nums\[i+1] = 6 → 4 > 1 < 6 → 🌊 Valley → count = 2, j = 3
* i = 4: j = 3, nums\[j] = 1, nums\[i] = 6, nums\[i+1] = 5 → 1 < 6 > 5 → ⛰️ Hill → count = 3, j = 4

**Output**

---

**📌 Summary**

| 🔧 Technique      | 🎯 Used For                     |
| ----------------- | ------------------------------- |
| Greedy Pointer    | Skip duplicates and track peaks |
| Hill/Valley Logic | Count pattern matches           |

Here are additional visualizations, test cases, and dry-run simulations to help you better understand the algorithm! 🚀

**🙌 Found this helpful?**

**Give it an upvote!**

---

> Happy coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/count-hills-and-valleys-in-an-array/solutions/7009439/)_

```java
import java.util.*;

public class Solution2210_CountHillsAndValleysInAnArray_Approach3 {
    public int countHillValley(int[] nums) {
        int cnt = 0;
        int j = 0;
        int n = nums.length;
        for (int i = 1; i < n - 1; i++) {
            if ((nums[j] < nums[i] && nums[i] > nums[i + 1]) ||
                (nums[j] > nums[i] && nums[i] < nums[i + 1])) {
                cnt++;
                j = i;
            }
        }
        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2210_CountHillsAndValleysInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2210_count_hills_and_valleys_in_an_array/java/Solution2210_CountHillsAndValleysInAnArray_Approach1Test.java)
- [`Solution2210_CountHillsAndValleysInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2210_count_hills_and_valleys_in_an_array/java/Solution2210_CountHillsAndValleysInAnArray_Approach2Test.java)
- [`Solution2210_CountHillsAndValleysInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2210_count_hills_and_valleys_in_an_array/java/Solution2210_CountHillsAndValleysInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
