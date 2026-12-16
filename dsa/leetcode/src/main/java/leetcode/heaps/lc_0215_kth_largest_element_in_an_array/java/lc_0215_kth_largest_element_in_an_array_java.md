<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #215 — Kth Largest Element in an Array

### *Heaps & Priority Queues · Array, Divide and Conquer, Sorting, Heap (Priority Queue), Quickselect*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#215** | 🟡 Medium | Array, Divide and Conquer, Sorting, Heap (Priority Queue), Quickselect | [`Solution0215_KthLargestElementInAnArray_Approach1.java`](./Solution0215_KthLargestElementInAnArray_Approach1.java) · [`Solution0215_KthLargestElementInAnArray_Approach2.java`](./Solution0215_KthLargestElementInAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/kth-largest-element-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the_ `k^th` _largest element in the array_.

Note that it is the `k^th` largest element in the sorted order, not the `k^th` distinct element.

Can you solve it without sorting?

**Example 1:**
    
    
    **Input:** nums = [3,2,1,5,6,4], k = 2
    **Output:** 5
    

**Example 2:**
    
    
    **Input:** nums = [3,2,3,1,2,4,5,5,6], k = 4
    **Output:** 4
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】4 solutions with sorting, heap, counting sort and quick select — [`Solution0215_KthLargestElementInAnArray_Approach1.java`](./Solution0215_KthLargestElementInAnArray_Approach1.java)

#### 📝 Explanation

**Intuition**

Sorting elements is important,

---

**Solution Video**

**I explain the topic while drawing, so I believe the video is very easy to follow.**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Soluton 1**

If we can use sort, this is an easy question.

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n log n)$$

- Space complexity: $$O(sort)$$

---

**Soluton 2**

We can solve this question with `heap`. If `heap` has data more than `k`, just pop data from `heap`. In the end, top data in `heap` should be `k` largest number.

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n log k)$$

- Space complexity: $$O(k)$$

---

**Solution 3**

This question requires finding the k-th largest number in an array. To solve it, simply we can organize the frequency of each number, count down from the largest number, and return the number when `k` becomes less than or equal to `0`.

First of all, create `array` to keep frequency of each number. Since we have some range of values in array, we will create array with length of

You'll see why we need `+1` later.

For example,

In this case,

Next, let's count each number. Since we have count with range from `2` to `7`. We will subtract `min` from current number.

`min` is `2`, so subtract `2` from current number.

I believe you understand why we need `max - min + 1` for `count`. If we don't add `+1`, frequecy of `7` will out of bounds.

Next, simply count from largest to smallest. Every time subtract `1` from `k`. When `k` is less than or equal to `0`, we will find an answer.

Let's call `k` `remaining`.

Now remaining is `0`. We have index number(arrow) and we have to convert current index number to a number in array. When we count frequency of each number, we subtract `2` from each number, that's why we should return

Let's check

Looks good!

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n + r)$$
`n`: Length of the input array.
`r`: Range of values in the array

- Space complexity: $$O(r)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

---

**Solution 4**

This problem can also be solved using Quickselect. Quickselect is often used to find the k-th largest or k-th smallest value in an array.

---

Quickselect Algorithm

1. Set Target Index
2. Pivot Selection
3. Partitioning
4. Recursive Search

---

**Set Target Index**

To find the k-th largest number, let's set the target index as `len(nums) - k`.

**Pivot Selection**

You can choose first index or the last index. I choose the last index this time.

**Partitioning**

Next, Quickselect does not fully sort the array, but instead, **it moves the smaller numbers to the left of the pivot and the larger numbers to the right of the pivot based on the pivot's value.**

First of all, we find `3` at index `0` and check if `3` is less than `pivot`. If yes, `3` is in the right partition, so move `L` to next.

The pointer `L` moves directly to index `3` because all numbers up to index 2 are smaller than 4. Let me skip my explantion.

For `H`, it's the same as pivot, so we don't move `H` this time.

`L` is stopped because we found `5` with `L` pointer which is bigger than pivot number. On the other hand we found `4` which is less than or equal to pivot number with `H`.

To group the smaller numbers on the left and the larger numbers on the right, we swap the two numbers.　After that, we move left and right once.

We will repeat if we meet `L <= H`.

In the second iteration, we don't move `L` because `L` is `6` and pivot is `4`. but we move `H` beause `H` is `6` and pviot is `4`.

Now `H` is smaller than `L`, in that case, we don't swap the numbers.

Look at each number.

all numbers on the left side of `H` are less than or equal to pivot.
all number on the right side of `L` are greater than or equal to pivot.

It might be a bit difficult to understand, but **`H` points to the last position where the number is less than or equal to the pivot, while `L` points to the first position where the number is greater than or equal to the pivot.**

So, if `k` is less than or equal to `H`, that means target `k` is on the left side of `H`, so the next range should be from `left` to `H`.

On the other hand, if k is greater than or euqal to `L`, that means target `k` is on the right side of `L`, so the next range should be from `L` to `right`.

If we don't meet both condition, that means we find the target `k`.

In this case, `k` is greter than `L`, so the next range should be `left` and `high`.

**This is Step 4. Recursive Search.**

Next initial image.

We repeat the same process. **I explain algoithm after this in the video but let me skip my explantion in the post. It's too long.**

In the end,

---

Thank you for reading my post.

⭐️ previous video

_Explanation source: [original post](https://leetcode.com/problems/kth-largest-element-in-an-array/solutions/7374013/)_

```java
import java.util.*;

public class Solution0215_KthLargestElementInAnArray_Approach1 {
    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0215_KthLargestElementInAnArray_Approach2.java`](./Solution0215_KthLargestElementInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution0215_KthLargestElementInAnArray_Approach2 {

    public int findKthLargest(int[] nums, int k) {
        //create a min heap
        PriorityQueue<Integer> heap = new PriorityQueue();

        //iterate over the array
        for (int n : nums) {
            //first add the integer to heap
            heap.add(n);
            //if size of the heap is greater than k
            if (heap.size() > k) {
                //remove the root element (lowest of all)
                heap.poll();
            }
        }
        //finally heap has k largest elements left with root as the kth largest element
        return heap.peek();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0215_KthLargestElementInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0215_kth_largest_element_in_an_array/java/Solution0215_KthLargestElementInAnArray_Approach1Test.java)
- [`Solution0215_KthLargestElementInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0215_kth_largest_element_in_an_array/java/Solution0215_KthLargestElementInAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
