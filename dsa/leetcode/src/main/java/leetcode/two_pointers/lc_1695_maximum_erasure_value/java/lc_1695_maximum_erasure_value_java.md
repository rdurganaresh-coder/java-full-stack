<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1695 — Maximum Erasure Value

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1695** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution1695_MaximumErasureValue_Approach1.java`](./Solution1695_MaximumErasureValue_Approach1.java) · [`Solution1695_MaximumErasureValue_Approach2.java`](./Solution1695_MaximumErasureValue_Approach2.java) · [`Solution1695_MaximumErasureValue_Approach3.java`](./Solution1695_MaximumErasureValue_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-erasure-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of positive integers `nums` and want to erase a subarray containing **unique elements**. The **score** you get by erasing the subarray is equal to the **sum** of its elements.

Return _the**maximum score** you can get by erasing **exactly one** subarray._

An array `b` is called to be a subarray of `a` if it forms a contiguous subsequence of `a`, that is, if it is equal to `a[l],a[l+1],...,a[r]` for some `(l,r)`.

**Example 1:**
    
    
    **Input:** nums = [4,2,4,5,6]
    **Output:** 17
    **Explanation:** The optimal subarray here is [2,4,5,6].
    

**Example 2:**
    
    
    **Input:** nums = [5,2,1,2,5,2,1,2,5]
    **Output:** 8
    **Explanation:** The optimal subarray here is [5,2,1] or [1,2,5].
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum Erasure Value || Beats 100%  — [`Solution1695_MaximumErasureValue_Approach1.java`](./Solution1695_MaximumErasureValue_Approach1.java)

#### 📝 Explanation

$\textbf{Using HashSet}$

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(\text{unique})$

---

$\textbf{Using Boolean Array}$

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(1001)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-erasure-value/solutions/6988015/)_

```java
import java.util.*;

public class Solution1695_MaximumErasureValue_Approach1 {
    public int maximumUniqueSubarray(int[] nums) {
        int result = 0, currentSum = 0, start = 0;
        Set<Integer> seen = new HashSet<>();

        for (int end = 0; end < nums.length; end++) {

            while (seen.contains(nums[end])) {
                seen.remove(nums[start]);
                currentSum -= nums[start];
                start++;
            }

            currentSum += nums[end];
            seen.add(nums[end]);

            result = Math.max(result, currentSum);
        }

        return result;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution1695_MaximumErasureValue_Approach2.java`](./Solution1695_MaximumErasureValue_Approach2.java)

#### 📝 Explanation

---
----

**✅ **Intuition**

The problem asks for the maximum sum of a subarray where all elements are distinct. This directly suggests using a **sliding window** approach:

* If we ever encounter a duplicate element, we should **shrink** the window from the left until all elements are again unique.

---

**✅ **Approach**

We use:

* A `Set` to track the **current unique elements** in the window.
* Two pointers `left` and `right` to define the window.
* A running sum `currentSum` and a global maximum `maxSum`.

**Step-by-step**:

1. Start both pointers at index 0.
2. Expand the window by moving `right` one step at a time.
3. If `nums[right]` is already in the set:

   * Remove `nums[left]` from the set and subtract it from `currentSum`.
   * Move `left` forward until `nums[right]` can be safely added.
4. Add `nums[right]` to the set and update `currentSum`.
5. Update `maxSum` if needed.
6. Repeat until the end of the array.

---

**✅ **Complexity**

* **Time complexity**:
  $O(n)$
  Each element is added and removed from the set **at most once**.

* **Space complexity**:
  $O(n)$
  In the worst case, the set can store all unique elements from the array.

---

**✅ **Code**

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-erasure-value/solutions/6989004/)_

```java
import java.util.*;

import java.util.HashSet;
import java.util.Set;

public class Solution1695_MaximumErasureValue_Approach2 {
  public int maximumUniqueSubarray(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    int left = 0, currentSum = 0, maxSum = 0;

    for (int right = 0; right < nums.length; right++) {
      while (seen.contains(nums[right])) {
        seen.remove(nums[left]);
        currentSum -= nums[left];
        left++;
      }
      seen.add(nums[right]);
      currentSum += nums[right];
      maxSum = Math.max(maxSum, currentSum);
    }

    return maxSum;
  }
}
```

### 💡 Approach 3: Sliding Technique Revision, diagram Dry Run how window Grow & Shrink, No GPT || Easy To Understand — [`Solution1695_MaximumErasureValue_Approach3.java`](./Solution1695_MaximumErasureValue_Approach3.java)

#### 📝 Explanation

**Video Explanation**

**Lecture Notes & Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

>
<details>
<summary><b>Question Explanation + Observation</b> (click)</summary>

</details>

>
<details>
<summary><b>Sliding Window Technique (Revision)</b> (click)</summary>

</details>

>
<details>
<summary><b>Dry Run</b> (click)</summary>

</details>

>

> Time complexity: `O( N )` Space complexity: `O( k )`
where, k is no. of Unique elements

_Explanation source: [original post](https://leetcode.com/problems/maximum-erasure-value/solutions/6990219/)_

```java
import java.util.*;

public class Solution1695_MaximumErasureValue_Approach3 {
    public int maximumUniqueSubarray(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int l = 0, r = 0;
        int sum = 0, max = 0;

        while (r < nums.length) {
            if (map.containsKey(nums[r]) && map.get(nums[r]) > 0) {
                while (map.get(nums[r]) > 0) {
                    map.put(nums[l], map.get(nums[l]) - 1);
                    sum -= nums[l];
                    l++;
                }
            }

            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);
            sum += nums[r];
            max = Math.max(max, sum);
            r++;
        }

        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1695_MaximumErasureValue_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1695_maximum_erasure_value/java/Solution1695_MaximumErasureValue_Approach1Test.java)
- [`Solution1695_MaximumErasureValue_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1695_maximum_erasure_value/java/Solution1695_MaximumErasureValue_Approach2Test.java)
- [`Solution1695_MaximumErasureValue_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1695_maximum_erasure_value/java/Solution1695_MaximumErasureValue_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
