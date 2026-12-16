<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1675 — Minimize Deviation in Array

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1675** | 🔴 Hard | Array, Greedy, Heap (Priority Queue), Ordered Set | [`Solution1675_MinimizeDeviationInArray.java`](./Solution1675_MinimizeDeviationInArray.java) | [Open Problem](https://leetcode.com/problems/minimize-deviation-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of `n` positive integers.

You can perform two types of operations on any element of the array any number of times:

  * If the element is **even** , **divide** it by `2`. 
    * For example, if the array is `[1,2,3,4]`, then you can do this operation on the last element, and the array will be `[1,2,3,_2_].`
  * If the element is **odd** , **multiply** it by `2`. 
    * For example, if the array is `[1,2,3,4]`, then you can do this operation on the first element, and the array will be `[_2_ ,2,3,4].`



The **deviation** of the array is the **maximum difference** between any two elements in the array.

Return _the**minimum deviation** the array can have after performing some number of operations._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 1
    **Explanation:** You can transform the array to [1,2,3,_2_], then to [_2_ ,2,3,2], then the deviation will be 3 - 2 = 1.
    

**Example 2:**
    
    
    **Input:** nums = [4,1,5,20,3]
    **Output:** 3
    **Explanation:** You can transform the array after two operations to [4,_2_ ,5,_5_ ,3], then the deviation will be 5 - 2 = 3.
    

**Example 3:**
    
    
    **Input:** nums = [2,10,8]
    **Output:** 3
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 5 * 10^4`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1675_MinimizeDeviationInArray.java`](./Solution1675_MinimizeDeviationInArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition of this Problem**

The intuition behind this logic is to reduce the maximum difference between any two elements in the array by either decreasing the maximum value or increasing the minimum value.

By transforming all odd numbers to even numbers, we can always divide even numbers by 2, so the maximum value in the array can be reduced to its minimum possible value. We also keep track of the minimum value in the array, since we can only increase it by multiplying it by 2.

We then repeatedly pop the maximum value from the priority queue, which guarantees that we are always reducing the maximum value in the array. If the maximum value is odd, we can no longer divide it by 2, so we break out of the loop. Otherwise, we divide the maximum value by 2, which reduces the maximum value, and update the minimum value accordingly.

By doing this repeatedly, we can always reduce the maximum difference between any two elements in the array, and we keep track of the minimum deviation that we can achieve.
<!-- Describe your first thoughts on how to solve this problem. -->
**NOTE - PLEASE READ APPROACH FIRST THEN SEE THE CODE. YOU WILL DEFINITELY UNDERSTAND THE CODE LINE BY LINE AFTER SEEING THE APPROACH.**

**Approach for this Problem**

1. Create a max heap and a variable to keep track of the minimum value in the array.
2. For each number in the input array, if it is odd, multiply it by 2 and push it onto the heap. Otherwise, just push it onto the heap.
3. Also, update the minimum value if necessary.
4. Initialize a variable to keep track of the minimum deviation.
5. While the maximum value in the heap is even, pop it off the heap, divide it by 2, and push it back onto the heap. Update the minimum deviation and the minimum value if necessary.
6. If the maximum value in the heap is odd, we cannot reduce it any further by dividing by 2. In this case, break out of the loop.
7. Return the minimum deviation.
<!-- Describe your approach to solving the problem. -->

**Time Complexity and Space Complexity**

- Time complexity: **O(nlogn)**
The algorithm involves inserting n elements(worst case) into a priority queue, which takes O(n log n) time. The while loop iterates at most log(maximum value in the array) times. In the worst case, the maximum value can be as large as 10^9, so the loop iterates log(10^9) times, which is a constant value. The operations inside the loop take O(log n) time, which is the time required to insert or delete an element from the priority queue. Therefore, the overall time complexity of the algorithm is O(n log n).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(n)**
The algorithm uses a priority queue to store the elements, which takes O(n) space. Additionally, it uses a few constant-size variables to keep track of the minimum and maximum values, as well as the answer. Therefore, the overall space complexity of the algorithm is O(n).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimize-deviation-in-array/solutions/3223541/)_

```java
import java.util.*;

public class Solution1675_MinimizeDeviationInArray {
    public int minimumDeviation(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1675_MinimizeDeviationInArrayTest.java`](../../../../../../test/java/leetcode/heaps/lc_1675_minimize_deviation_in_array/java/Solution1675_MinimizeDeviationInArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
