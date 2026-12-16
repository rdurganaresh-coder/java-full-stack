<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #162 — Find Peak Element

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#162** | 🟡 Medium | Array, Binary Search | [`Solution0162_FindPeakElement_Approach1.java`](./Solution0162_FindPeakElement_Approach1.java) · [`Solution0162_FindPeakElement_Approach2.java`](./Solution0162_FindPeakElement_Approach2.java) · [`Solution0162_FindPeakElement_Approach3.java`](./Solution0162_FindPeakElement_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-peak-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A peak element is an element that is strictly greater than its neighbors.

Given a **0-indexed** integer array `nums`, find a peak element, and return its index. If the array contains multiple peaks, return the index to **any of the peaks**.

You may imagine that `nums[-1] = nums[n] = -∞`. In other words, an element is always considered to be strictly greater than a neighbor that is outside the array.

You must write an algorithm that runs in `O(log n)` time.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1]
    **Output:** 2
    **Explanation:** 3 is a peak element and your function should return the index number 2.

**Example 2:**
    
    
    **Input:** nums = [1,2,1,3,5,6,4]
    **Output:** 5
    **Explanation:** Your function can return either index number 1 where the peak element is 2, or index number 5 where the peak element is 6.

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-2^31 <= nums[i] <= 2^31 - 1`
  * `nums[i] != nums[i + 1]` for all valid `i`.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Binary Search solution — [`Solution0162_FindPeakElement_Approach1.java`](./Solution0162_FindPeakElement_Approach1.java)

#### 📝 Explanation

**Intuition**

Using binary search

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

We have to solve this question with $$O(log n)$$ time. Let's solve this question with binary search.

First of all, let's think about a solution with a small example.

Calculate middle index.

In the next step, we have to move a left or a right pointer. The description says "an element is always considered to be strictly greater than a neighbor that is outside the array."

**In other words, if a number at `middle + 1` index is less than a number at `middle index`, we have one of peaks on the left side of middle index, so move the right pointer to middle. Middle pointer itself may be one of peaks.**

**On the other hand, `middle + 1` is greater than middle, we should move left pointer to `middle + 1`.**

**Why + 1 for only left?**

Because `middle + 1` is greater than `middle`. **That means middle is definitely not one of peaks.** Just in case for right pointer, `middle` is greater than `middle + 1`, **that means there is a possibility that middle is one of peaks.**

That's why we move right to middle and move left to middle + 1.

In this case, move left pointer to `middle + 1`.

Next, calculate a new middle index.

In this case, middle is greater than middle + 1, so move the right pointer to middle.

Now the left and right pointer are the same index, so we stop.

**Why we return left pointer instead of middle pointer?**

Simply, there are cases where we get wrong answer if we return middle index.

Let's see this case quickly.

Now Left is the same as Right. we stop.

That is wrong.

That's correct.

---

⭐️ Points

To put it simply, mid is just a temporary middle point between left and right—it's not necessarily pointing to the peak. What we’re really doing is using mid to compare mid and mid + 1 to see which direction the peak might be in, so we can narrow down the search range. In the end, when left and right meet, that means the range is down to a single element, which is the peak. So whether you return left or right at that point doesn’t matter — it’s the same thing!

It might be best for you to try experimenting on your own a bit.

---

You can use these examples for your check if you want.

Don't forget to add `print` for `left` and `right` before return.

---

**Complexity**

- Time complexity: $$O(log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Initialize the Search Range**

- **Explanation**: We start by defining two pointers, `left` and `right`, which represent the search boundaries. The `left` pointer is set to the beginning of the array (`0`), and the `right` pointer is set to the last index (`len(nums) - 1`).
- **Purpose**: This initialization sets up the boundaries for our binary search.

**Step 2: Perform Binary Search Until the Search Range Collapses**

- **Explanation**: This loop will continue as long as `left` is less than `right`. The goal is to keep narrowing down the search range until `left` equals `right`, indicating that we have found a peak element.
- **Purpose**: It ensures that we systematically reduce the search space using binary search.

**Step 3: Calculate the Midpoint**

- **Explanation**: The midpoint of the current search range is calculated using the formula `(left + right) // 2`. This formula gives us the middle index of the current search space.
- **Purpose**: This `mid` index helps us decide whether to move the `left` or `right` pointer to narrow down the search.

**Step 4: Compare the Midpoint with its Right Neighbor**

- **Explanation**: We check if the element at the `mid` index is greater than its next element (`nums[mid + 1]`).
  - **Condition**: If `nums[mid]` is greater, it indicates that a peak element might be to the **left** side, including the `mid` index itself.
  - **Action**: Set the `right` pointer to `mid`. This shrinks the search space to the left half of the array.
- **Purpose**: This comparison tells us that we’re in the descending part of the array, and a peak lies somewhere on the left side (including `mid`).

**Step 5: Move the Left Pointer Otherwise**

- **Explanation**: If `nums[mid]` is **not** greater than `nums[mid + 1]`, it means that we are in the **ascending** part of the array.
  - **Condition**: There must be a peak element on the **right** side of the `mid` index.
  - **Action**: Move the `left` pointer to `mid + 1`, excluding the `mid` index and focusing on the right half.
- **Purpose**: This ensures that the search moves in the direction of an increasing trend, which will eventually lead to a peak.

**Step 6: Return the Index of the Peak Element**

- **Explanation**: When the `while` loop ends, `left` and `right` will point to the same index, which is a peak element.
- **Purpose**: Return the `left` index, which is the position of one of the peak elements in the array.

---

**⭐️ Subscribe URL**

**⭐️ Related question**

**852 - Peak Index in a Mountain Array**

_Explanation source: [original post](https://leetcode.com/problems/find-peak-element/solutions/6743944/)_

```java
import java.util.*;

public class Solution0162_FindPeakElement_Approach1 {
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = (left + right) / 2;
            if (nums[mid] > nums[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;        
    }
}
```

### 💡 Approach 2: Best Solution for Arrays 🚀 in C++, Python and Java || 100% working — [`Solution0162_FindPeakElement_Approach2.java`](./Solution0162_FindPeakElement_Approach2.java)

#### 📝 Explanation

**Intuition 💡**

We can use binary search because we're looking for a peak element, and the problem states `nums[i] != nums[i + 1]` which implies there must be at least one peak. Binary search helps us efficiently narrow down the search space. We're essentially looking for an element where the element to its right is smaller.

**Approach 🚶‍♀️**

We'll use binary search. If `nums[mid] > nums[mid + 1]`, it means a peak exists in the left half (including `mid`). Otherwise, a peak exists in the right half (excluding `mid`). We keep narrowing our search space until `l` and `r` converge, which will be our peak.

**Complexity**

- Time complexity: $$O(log n)$$ (Binary Search 🚀)
- Space complexity: $$O(1)$$ (Constant space usage 🧮)

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/find-peak-element/solutions/6208877/)_

```java
import java.util.*;

public class Solution0162_FindPeakElement_Approach2 {
    public int findPeakElement(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = (l + r) / 2;
            if (nums[mid] > nums[mid + 1]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0162_FindPeakElement_Approach3.java`](./Solution0162_FindPeakElement_Approach3.java)

```java
import java.util.*;

public class Solution0162_FindPeakElement_Approach3 {
    public int findPeakElement(int[] nums) {
        int l = 0, r = nums.length-1;
        while(l<=r){
            int m = l + (r-l)/2;
            int left = (m-1==-1)?Integer.MIN_VALUE:nums[m-1];
            int right = (m+1==nums.length)?Integer.MIN_VALUE:nums[m+1];
            if(nums[m]>left && nums[m]>right) return m;
            else if(nums[m]<left) r=m-1;
            else l = m+1;
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0162_FindPeakElement_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0162_find_peak_element/java/Solution0162_FindPeakElement_Approach1Test.java)
- [`Solution0162_FindPeakElement_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0162_find_peak_element/java/Solution0162_FindPeakElement_Approach2Test.java)
- [`Solution0162_FindPeakElement_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0162_find_peak_element/java/Solution0162_FindPeakElement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
