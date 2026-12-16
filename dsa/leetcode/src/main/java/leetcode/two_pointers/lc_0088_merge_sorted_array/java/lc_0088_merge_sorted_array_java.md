<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #88 — Merge Sorted Array

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#88** | 🟢 Easy | Array, Two Pointers, Sorting | [`Solution0088_MergeSortedArray_Approach1.java`](./Solution0088_MergeSortedArray_Approach1.java) · [`Solution0088_MergeSortedArray_Approach2.java`](./Solution0088_MergeSortedArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/merge-sorted-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2`, sorted in **non-decreasing order** , and two integers `m` and `n`, representing the number of elements in `nums1` and `nums2` respectively.

**Merge** `nums1` and `nums2` into a single array sorted in **non-decreasing order**.

The final sorted array should not be returned by the function, but instead be _stored inside the array_`nums1`. To accommodate this, `nums1` has a length of `m + n`, where the first `m` elements denote the elements that should be merged, and the last `n` elements are set to `0` and should be ignored. `nums2` has a length of `n`.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
    **Output:** [1,2,2,3,5,6]
    **Explanation:** The arrays we are merging are [1,2,3] and [2,5,6].
    The result of the merge is [_1_ ,_2_ ,2,_3_ ,5,6] with the underlined elements coming from nums1.
    

**Example 2:**
    
    
    **Input:** nums1 = [1], m = 1, nums2 = [], n = 0
    **Output:** [1]
    **Explanation:** The arrays we are merging are [1] and [].
    The result of the merge is [1].
    

**Example 3:**
    
    
    **Input:** nums1 = [0], m = 0, nums2 = [1], n = 1
    **Output:** [1]
    **Explanation:** The arrays we are merging are [] and [1].
    The result of the merge is [1].
    Note that because m = 0, there are no elements in nums1. The 0 is only there to ensure the merge result can fit in nums1.
    

**Constraints:**

  * `nums1.length == m + n`
  * `nums2.length == n`
  * `0 <= m, n <= 200`
  * `1 <= m + n <= 200`
  * `-10^9 <= nums1[i], nums2[j] <= 10^9`



**Follow up:** Can you come up with an algorithm that runs in `O(m + n)` time?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple solution + Coding Exercise — [`Solution0088_MergeSortedArray_Approach1.java`](./Solution0088_MergeSortedArray_Approach1.java)

#### 📝 Explanation

**Intuition**

Iterate through from the end

---

**Solution Video Link**

**[⭐️ 88. Merge Sorted Array video is available from here](https://youtu.be/TTWKBqG-6IU)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

---
◽️ Question
How should we iterate through the input arrays?

---

My answer is to iterate through from the end. Why?

That's because we have some numbers at index `0`, `1` and `2` in `nums1`. The smallest number is `1` in `nums1`, the second smallest is `2` in `nums1`.

the next smallest is `2` in `nums2`. In that case,

We have to keep `3` with variable or something, because we use `3` later. That is tough a bit right?

But if we start from end, we have kind of available positions which are index `3`, `4` and `5` in `nums1`. We can simply put the numbers without keeping numbers.

We know that `nums1` and `nums2` are sorted in non-decreasing order. All we have to do is to compare the last numbers in both arrays.

Let's see one by one!

First of all, compare `3` with `6`. `6` is bigger than `3`. Put `6` at right position and mvoe `r` and the pointer in `nums2` to the next.

We will speed up.

Now the pointer for `nums2` reached `-1` index, so stop iteration. We successfully created `[1,2,2,3,5,6]`.

---

◽️ Question

One more important question is that how many times do we have to iterate though `nums1` and `nums2`.

...😩

...😅

...😄

My answer is **"until the pointer in `nums2` reached `-1`."**

---

Let's see this example.

All numbers in `nums1` are greather than all numbers in `nums2`. In that case, 3 numbers in `nums1` go to the last 3 positions.

Now the pointer for `nums1` reached `-1`, but we have to put all numbers in `nums1`. That's why we continue iteration until the pointer in `nums2` reached `-1`.

Let's see one more example. All numbers in `nums2` are greater than all numbers in `nums1`.

In that case,

Now, we the pointer for `nums2` reached `-1`. Actually finish iteration, **because we know that numbers in `nums1` are sorted in non-decreasing order, so we don't have to care about the rest of numbers in `nums1`.**

Easy!😄
Let's see solution codes!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(m + n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. Initialize Pointers**

- **midx**: Points to the last element in the meaningful part of `nums1` (i.e., `m - 1`).
- **nidx**: Points to the last element in `nums2` (i.e., `n - 1`).
- **right**: Points to the last index in `nums1` (i.e., `m + n - 1`).

**2. Iterate While `nidx` is Non-Negative**

- The loop continues until all elements from `nums2` have been merged into `nums1`.

**3. Compare Elements and Merge**

- **If `midx` is non-negative** and the element at `nums1[midx]` is greater than `nums2[nidx]`, place `nums1[midx]` at `nums1[right]`, then decrement `midx`.

- **Otherwise**, place `nums2[nidx]` at `nums1[right]`, then decrement `nidx`.

**4. Move the `right` Pointer Left**

- After each placement, decrement the `right` pointer to move to the next position.

**5. End of Loop**

- The loop ends when all elements from `nums2` have been placed into `nums1`. If any elements remain in `nums1`, they are already in the correct position, so no further action is needed.

---

**Coding Exercise**

Let's implement another solution. It's good idea to have multiple solutions in real interview, even if it's not efficient algorithm.

We know `nums1` has available positions for `nums2`(= index `3`, `4` and `5`).

That's why we can simply put all numbers in `nums2` into `nums1`.

After that, we just sort `[1,2,3,2,5,6]`, so we can create `[1,2,2,3,5,6]`.

Let's see solution codes!

---

**Complexity**

- Time complexity: $$O((m+n)log(m+n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(sort)$$
sort algorithm needs some extra space. It depends on language you use.

**Step by Step Algorithm**

**Step 1: Replace Elements in `nums1` with Elements from `nums2`**

- **Explanation:**
  - The code replaces the elements in `nums1` starting from index `m` with all the elements of `nums2`.
  - `nums1[m:]` creates a slice of `nums1` from index `m` to the end of the array.
  - The slice is then replaced by the elements from `nums2`. This effectively merges `nums2` into `nums1` at the correct position.
  - After this operation, `nums1` will have all the elements from both `nums1` and `nums2`, but they may not be in sorted order.

**Step 2: Sort the Combined Array**

- **Explanation:**
  - The `sort()` function is called on `nums1` to sort the array in non-decreasing order.
  - This ensures that the merged array is correctly ordered from the smallest to the largest element.

---

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 21. Merge Two Sorted Lists](https://youtu.be/eaRfv5VY7sI)**

_Explanation source: [original post](https://leetcode.com/problems/merge-sorted-array/solutions/5714203/)_

```java
import java.util.*;

public class Solution0088_MergeSortedArray_Approach1 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int midx = m - 1;
        int nidx = n - 1;
        int right = m + n - 1;

        while (nidx >= 0) {
            if (midx >= 0 && nums1[midx] > nums2[nidx]) {
                nums1[right] = nums1[midx];
                midx--;
            } else {
                nums1[right] = nums2[nidx];
                nidx--;
            }
            right--;
        }        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0088_MergeSortedArray_Approach2.java`](./Solution0088_MergeSortedArray_Approach2.java)

```java
import java.util.*;

public class Solution0088_MergeSortedArray_Approach2 {

    //  Time: O(m+n) | Space: O(1)
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // Three pointer technique
        int r1 = m-1;
        int r2 = n-1;

        for(int w = m+n-1; w >= 0; w--) {
            if(r1 >= 0 && r2 >= 0) {
                nums1[w] = nums1[r1] > nums2[r2] ? nums1[r1--] : nums2[r2--];
            } else if (r1 >= 0) {
                nums1[w] = nums1[r1--];
            } else {
                nums1[w] = nums2[r2--];
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0088_MergeSortedArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0088_merge_sorted_array/java/Solution0088_MergeSortedArray_Approach1Test.java)
- [`Solution0088_MergeSortedArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0088_merge_sorted_array/java/Solution0088_MergeSortedArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
