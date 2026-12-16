<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2009 — Minimum Number of Operations to Make Array Continuous

### *Binary Search · Array, Hash Table, Binary Search, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2009** | 🔴 Hard | Array, Hash Table, Binary Search, Sliding Window | [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1.java`](./Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1.java) · [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2.java`](./Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2.java) · [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3.java`](./Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-continuous/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. In one operation, you can replace **any** element in `nums` with **any** integer.

`nums` is considered **continuous** if both of the following conditions are fulfilled:

  * All elements in `nums` are **unique**.
  * The difference between the **maximum** element and the **minimum** element in `nums` equals `nums.length - 1`.



For example, `nums = [4, 2, 5, 3]` is **continuous** , but `nums = [1, 2, 3, 5, 6]` is **not continuous**.

Return the **minimum** number of operations to make `nums` **continuous**.

**Example 1:**
    
    
    **Input:** nums = [4,2,5,3]
    **Output:** 0
    **Explanation:** nums is already continuous.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,5,6]
    **Output:** 1
    **Explanation:** One possible solution is to change the last element to 4.
    The resulting array is [1,2,3,5,4], which is continuous.
    

**Example 3:**
    
    
    **Input:** nums = [1,10,100,1000]
    **Output:** 3
    **Explanation:** One possible solution is to:
    - Change the second element to 2.
    - Change the third element to 3.
    - Change the fourth element to 4.
    The resulting array is [1,2,3,4], which is continuous.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1.java`](./Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

Sorting input array.

---

**Solution Video**

\u25A0 Timeline of the video
`0:00` Read the question of Minimum Number of Operations to Make Array Continuous
`0:42` How we think about a solution
`4:33` Demonstrate solution with an example
`8:10` Why the window has all valid numbers?
`8:36` We don\'t have to reset the right pointer to 0 or something
`10:36` Why we need to start window from each number?
`12:24` What if we have duplicate numbers in input array?
`14:50` Coding
`17:11` Time Complexity and Space Complexity

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

We have two constraints.

---
- All elements in nums are unique.
- The difference between the maximum element and the minimum element in nums equals nums.length - 1.
---

For example, `nums = [1,2,3,4,5]` need `0` opearation because

How about `nums = [4,1,3,2,5]`? we need `0` operation because The array `[4,1,3,2,5]` is simply a shuffled version of `[1,2,3,4,5]`. But shuffuled version makes us feel more diffucult and seems hard to solve the question.

That\'s why it\'s good idea to sort input array first then try to solve the question. Because we know that we create an array and value range should be `len(nums) - 1`. Seems sorting make the question easy.

---

\u2B50\uFE0F Points

Sort input array at first.

---

Let\'s think about this input

In this case, it\'s easy.

How about this.

**This is a wrong answer.**

That\'s because if we change `1` to `4` or `6` to `4`, we can create `[2,3,4,5,6]` or `[1,2,3,4,5]`, so just one operation instead of two operations.

From those examples, problem is we don\'t know which numbers we should keep and which number we should change.

---

\u2B50\uFE0F Points

So, we\'re determining the length of a subarray where all numbers are valid. The starting point of subarray should be each respective number.

Since we check length of valid subarray, seems like we can use `sliding window` technique.

---

**How it works**

Let\'s see how it works. Initialize a left pointer and a right pointer with `0`.

Every time we check like this.

Becuase `left pointer` is current starting point of window and valid numbers for current staring point should be `nums[left] + length - 1`.

If the condition is `true`, increament `right pointer` by `1`.

Now `right pointer` is index `4` and we don\'t meet

Then, it\'s time to compare mininum operations. Condition should be

`right - left` is valid part, so if we subtract it from whole length of input array, we can get invalid part which is places where we should change.

---

\u2B50\uFE0F Points

That\'s because we sorted input array at first, so when we find invalid number which means later numbers are also invalid. we are sure that they are out of valid range.

---

We repeated this process from each index.

But one more important thing is

---

\u2B50\uFE0F Points

We can continue to use current right pointer position when we change staring position. we don\'t have to reset right pointer to 0 or something. Because previous starting point number is definitely smaller than current number.

[1,2,3,5,6]

Let\'s say current starting point is at index 1(2). In this case, index 0(1) is smaller than index 1(2) because we sorted the input array.

When we start from index 0, we reach index 4(6) and index 4 is invalid. That means we are sure that at least until index 3, we know that all numbers are valid when we start from index 1 becuase

from value 1, valid max number is 5 (1 + len(nums) - 1)
from value 2, valid max number is 6 (2 + len(nums) - 1)

In this case, 6 includes range 2 to 5 from 1 to 5.

That\'s why we can use current right position when starting point is changed.

---

**Why do we need to start from each number?**

As I told you, problem is we don\'t know which numbers we should keep and which number we should change. But there is another reason.

Let\'s think about this case.

When start from index `0`

When start from index `1`

---

\u2B50\uFE0F Points

Starting index 0 is not always minimum operation.

---

**What if we have duplicate numbers in input array?**

One more important point is when we have duplicate numbers in the input array.

Let\'s start from index 0, in this case, valid max value is

We go through entire array and reach out of bounds from index 0. So output is `0`?

It\'s not. Do you rememeber we have two constraints and one of them says "All elements in nums are unique", so it\'s a wrong answer.

How can we avoid this? My idea is to remove duplicate by `Set` before interation.

After removing duplicate number, valid range from index 0 should be from `1` to `4`

If we change one of 5s to 4, we can create `[1,2,3,4,5]` from `[1,2,3,5,5]`.

---

\u2B50\uFE0F Points

Remove duplicate numbers from input array.

---

That is long thought process. I spent 2 hours to write this.
I felt like crying halfway through LOL.

Okay, now I hope you have knowledge of important points. Let\'s see a real algorithm!

**Algorithm Overview**

1. Calculate the length of the input array.
2. Initialize `min_operations` with the length of the array.
3. Create a sorted set of unique elements from the input array.
4. Initialize a variable `right` to 0.
5. Iterate through the sorted unique elements:
   - For each element, find the rightmost index within the range `[element, element + length]`.
   - Calculate the minimum operations needed for the current element.
6. Return the minimum operations.

**Detailed Explanation**

1. Calculate the length of the input array:
   - `length = len(nums)`

2. Initialize `min_operations` with the length of the array:
   - `min_operations = length`

3. Create a sorted set of unique elements from the input array:
   - `unique_nums = sorted(set(nums))`
   - This ensures that we have a sorted list of unique elements to work with.

4. Initialize a variable `right` to 0:
   - `right = 0`
   - This will be used to keep track of the right pointer in our traversal.

5. Iterate through the sorted unique elements:
   - `for left in range(len(unique_nums)):`

   - For each element, find the rightmost index within the range `[element, element + length]`:
     - While `right` is within bounds and the element at `right` is less than `element + length`, increment `right`.

   - Calculate the minimum operations needed for the current element:
     - Update `min_operations` as the minimum of its current value and `length - (right - left)`.

6. Return the minimum operations:
   - `return min_operations`

---

**Complexity**

- Time complexity: $$O(n log n)$$

For just in case, somebody might think this is $$O(n^2)$$ because of nested loop.

Actually the left pointer and the right pointer touch each number once because the left pointer is obvious and we don\'t reset the right pointer with 0 or something. we continue to use the right pointer from previous loop.

So, this nested loop works like $$O(2n)$$ instead of $$O(n^2)$$. That\'s why time complexity of this nested loop is $$O(n)$$.

- Space complexity: $$O(n)$$

---

Thank you for reading my post.

\u2B50\uFE0F Next daily coding challenge post and video

Post

https://leetcode.com/problems/number-of-flowers-in-full-bloom/solutions/4156243/video-give-me-15-minutes-how-we-can-think-about-a-solution-python-javascript-java-c/

My previous post for daily coding challenge

Post
https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/solutions/4147878/video-give-me-10-minutes-how-we-think-about-a-solution-binary-search/

\u2B50\uFE0F Yesterday\'s daily challenge video

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-continuous/solutions/4152964/)_

```java
import java.util.*;

public class Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1 {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int ans = n;
        
        HashSet<Integer> unique = new HashSet<>();
        for (int num : nums) {
            unique.add(num);
        }
        
        int[] newNums = new int[unique.size()];
        int index = 0;
        
        for (int num : unique) {
            newNums[index++] = num;
        }
            
        Arrays.sort(newNums);
        
        for (int i = 0; i < newNums.length; i++) {
            int left = newNums[i];
            int right = left + n - 1;
            int j = binarySearch(newNums, right);
            int count = j - i;
            ans = Math.min(ans, n - count);
        }
        
        return ans;
    }
    
    public int binarySearch(int[] newNums, int target) {
        int left = 0;
        int right = newNums.length;
        
        while (left < right) {
            int mid = (left + right) / 2;
            if (target < newNums[mid]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2.java`](./Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2.java)

```java
import java.util.*;

public class Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2 {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int ans = n;
        
        HashSet<Integer> unique = new HashSet<>();
        for (int num : nums) {
            unique.add(num);
        }
        
        int[] newNums = new int[unique.size()];
        int index = 0;
        
        for (int num : unique) {
            newNums[index++] = num;
        }
            
        Arrays.sort(newNums);
        
        int j = 0;
        for (int i = 0; i < newNums.length; i++) {
            while (j < newNums.length && newNums[j] < newNums[i] + n) {
                j++;
            }

            int count = j - i;
            ans = Math.min(ans, n - count);
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3.java`](./Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3.java)

```java
import java.util.*;

public class Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3 {
    public int minOperations(int[] nums) {
        int length = nums.length;
        Set<Integer> set = new HashSet<>();

        for(int num : nums)
            set.add(num);

        int[] newNums = new int[set.size()];
        int idx = 0;
        for(int num : set)
            newNums[idx++] = num; 

        Arrays.sort(newNums);
        int res = length;
        int r = 0;

        for(int l = 0; l < newNums.length; l++){
            while(r < newNums.length && newNums[r] < newNums[l] + length)
                r += 1;
            int window = r - l;  
            res = Math.min(res, length - window);  
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2009_minimum_number_of_operations_to_make_array_continuous/java/Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1Test.java)
- [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2009_minimum_number_of_operations_to_make_array_continuous/java/Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2Test.java)
- [`Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2009_minimum_number_of_operations_to_make_array_continuous/java/Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
