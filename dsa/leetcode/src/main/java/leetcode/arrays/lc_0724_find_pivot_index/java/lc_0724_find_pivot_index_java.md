<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #724 — Find Pivot Index

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#724** | 🟢 Easy | Array, Prefix Sum | [`Solution0724_FindPivotIndex_Approach1.java`](./Solution0724_FindPivotIndex_Approach1.java) · [`Solution0724_FindPivotIndex_Approach2.java`](./Solution0724_FindPivotIndex_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-pivot-index/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums`, calculate the **pivot index** of this array.

The **pivot index** is the index where the sum of all the numbers **strictly** to the left of the index is equal to the sum of all the numbers **strictly** to the index's right.

If the index is on the left edge of the array, then the left sum is `0` because there are no elements to the left. This also applies to the right edge of the array.

Return _the**leftmost pivot index**_. If no such index exists, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [1,7,3,6,5,6]
    **Output:** 3
    **Explanation:**
    The pivot index is 3.
    Left sum = nums[0] + nums[1] + nums[2] = 1 + 7 + 3 = 11
    Right sum = nums[4] + nums[5] = 5 + 6 = 11
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** -1
    **Explanation:**
    There is no index that satisfies the conditions in the problem statement.

**Example 3:**
    
    
    **Input:** nums = [2,1,-1]
    **Output:** 0
    **Explanation:**
    The pivot index is 0.
    Left sum = 0 (no elements to the left of index 0)
    Right sum = nums[1] + nums[2] = 1 + -1 = 0
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-1000 <= nums[i] <= 1000`



**Note:** This question is the same as 1991: <https://leetcode.com/problems/find-the-middle-index-in-array/>

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Calculate left total and right total — [`Solution0724_FindPivotIndex_Approach1.java`](./Solution0724_FindPivotIndex_Approach1.java)

#### 📝 Explanation

**Intuition**

Calculate `left total` and `right total`.

---

**Solution Video**

**[⭐️ 724. Find Pivot Index video is available from here](https://youtu.be/yAkCq7GnhC0)**

Thank you for your support!

---

**Approach**

`left total` and `right total` should be the same.

---

Question

How can we calculate `left total` and `right total`?

---

For `left total`, we just add current number(= `pivot number`) to `left total` because when we iterate through input array from index `0` and move to next number, `pivot number` should be part of left total next time.

On the other hand how can we calculate `right total`? My strategy is to substract `left total` and `pivot number` from `whole total`.

---

⭐️ Points

Formula is

---

Why do we subtract pivot number?

That's because pivot number is not included in `left total` and `right total`. That's why if we don't subtract `pivot number`, `right total` is including `pivot number`.

Let's see one by one.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Total Sum Calculation**

Here, we calculate the total sum of all elements in the `nums` array using the built-in `sum` function and store it in the variable `total`.

**Initialize Left Total**

We initialize a variable `left_total` to 0. This variable will keep track of the sum of the elements to the left of the current index during our iteration.

**Iterate Through the Array**

We use a `for` loop to iterate through each index `i` of the `nums` array. `range(len(nums))` generates a sequence of numbers from 0 to the length of `nums` minus one.

**Calculate Right Total**

For each index `i`, we calculate the `right_total`, which is the sum of elements to the right of the current index. This is done by subtracting `left_total` and the current element `nums[i]` from `total`.

**Check Pivot Condition**

We check if the `right_total` is equal to `left_total`. If they are equal, it means the current index `i` is the pivot index, and we return `i`.

**Update Left Total**

If the current index `i` is not the pivot index, we update `left_total` by adding the current element `nums[i]` to it. This prepares `left_total` for the next iteration.

**Return -1 If No Pivot Index Found**

If the loop completes without finding a pivot index, we return `-1`. This indicates that no such index exists in the array.

---

**⭐️ Subscribe URL**

---

**Related question #605 - Can Place Flowers**

**[⭐️ 605. Can Place Flowers video is available from here](https://youtu.be/VK0siutcv0Q)**

_Explanation source: [original post](https://leetcode.com/problems/find-pivot-index/solutions/6097948/)_

```java
import java.util.*;

public class Solution0724_FindPivotIndex_Approach1 {
    public int pivotIndex(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        
        int leftTotal = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightTotal = total - leftTotal - nums[i];
            if (rightTotal == leftTotal) {
                return i;
            }
            leftTotal += nums[i];
        }

        return -1;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0724_FindPivotIndex_Approach2.java`](./Solution0724_FindPivotIndex_Approach2.java)

```java
import java.util.*;

public class Solution0724_FindPivotIndex_Approach2 {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }
        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0724_FindPivotIndex_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0724_find_pivot_index/java/Solution0724_FindPivotIndex_Approach1Test.java)
- [`Solution0724_FindPivotIndex_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0724_find_pivot_index/java/Solution0724_FindPivotIndex_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
