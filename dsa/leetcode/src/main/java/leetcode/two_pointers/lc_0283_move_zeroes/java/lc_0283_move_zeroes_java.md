<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #283 — Move Zeroes

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#283** | 🟢 Easy | Array, Two Pointers | [`Solution0283_MoveZeroes_Approach1.java`](./Solution0283_MoveZeroes_Approach1.java) · [`Solution0283_MoveZeroes_Approach2.java`](./Solution0283_MoveZeroes_Approach2.java) · [`Solution0283_MoveZeroes_Approach3.java`](./Solution0283_MoveZeroes_Approach3.java) | [Open Problem](https://leetcode.com/problems/move-zeroes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, move all `0`'s to the end of it while maintaining the relative order of the non-zero elements.

**Note** that you must do this in-place without making a copy of the array.

**Example 1:**
    
    
    **Input:** nums = [0,1,0,3,12]
    **Output:** [1,3,12,0,0]
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** [0]
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-2^31 <= nums[i] <= 2^31 - 1`



**Follow up:** Could you minimize the total number of operations done?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Two Pointer Solution — [`Solution0283_MoveZeroes_Approach1.java`](./Solution0283_MoveZeroes_Approach1.java)

#### 📝 Explanation

**Intuition**

Using two pointer to swap two numbers.

---

**Solution Video Link**

**[⭐️ 283. Move Zeros video is available from here](https://youtu.be/BPb0q5J4u-k)**

**Instead of reading this post, you’ll find it much easier to understand the algorithm by watching my video!**

Thank you for your support!

---

**Approach**

We want to move all zeroes to right places. In that case, basically, we have two choice.

---

⭐️ Points

To solve this question

- move all zeros to right places
or
- move all non zero numbers to left places

---
To do that, we use **two pointers**.

First of all, we have `left pointer` and `right pointer` at index `0`. We use the second idea(= move all non zero numbers to left places) above.

Why?

That's because now we have the two pointers at `index 0`, so seem like we can handle algorithm easily if we move non zero numbers to `left` position.

Let's see how it works.

at `index 0`, we have `0` value. In that case, we don't do anything. Move `right pointer` to the next

Now we find `1` which is a non zero number, so it's time to swap left number and right number. In the end,

When we swap two numbers, we move left pointer to the next. And then, move right pointer to the next in the next iteration.

We don't do anything because current number is `0`. Move next.

We find non zero number, swap the left number and right number.

Then move left pointer to the next. In the next iteration move right to the next.

we find non zero number. Swap the left number and right number.

Move left pointer to the next.

Then finish iteration. We successfully move all zeroes to the right places.
And the description says "you must do this in-place without making a copy of the array". We meet the condition the description says.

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

1. `left = 0`: Initialize a variable `left` to keep track of the position where the next non-zero element will be moved.

2. `for right in range(len(nums)):`: Iterate over the indices of the `nums` list using a `for` loop. `right` represents the index of the current element being processed.

3. `if nums[right] != 0:`: Check if the current element at index `right` is not equal to zero. This condition checks for non-zero elements.

4. `nums[right], nums[left] = nums[left], nums[right]`: If the current element is non-zero, swap it with the element at index `left`. This effectively moves non-zero elements towards the beginning of the list.

5. `left += 1`: Increment the `left` pointer to mark the next position where a non-zero element should be moved.

6. `return nums`: Return the modified `nums` list. Note that this step is not necessary for in-place modifications but might be useful depending on the context of the function's usage.

---

Thank you for reading my post.

---

**My previous video - #14 Longest Common Prefix**

post
https://leetcode.com/problems/longest-common-prefix/solutions/4889247/video-create-prefix-between-2-words/

**[⭐️ 14. Longest Common Prefix video is available from here](https://youtu.be/Dayz6U9c3Ho)**

---

_Explanation source: [original post](https://leetcode.com/problems/move-zeroes/solutions/6743967/)_

```java
import java.util.*;

public class Solution0283_MoveZeroes_Approach1 {
    public void moveZeroes(int[] nums) {
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }
        }        
    }
}
```

### 💡 Approach 2: Easy to Understand Two Pointer Approach using Single For loop || Beats 100 % || 0ms — [`Solution0283_MoveZeroes_Approach2.java`](./Solution0283_MoveZeroes_Approach2.java)

#### 📝 Explanation

**Intuition**

We want to shift all non-zero elements to the front of the array, keeping their relative order, and move all zeroes to the end. This can be done using a two-pointer technique—one pointer to iterate through the array (i), and another (j) to track the position of the next non-zero element.

**Approach**

Two-Pointer (In-Place Swapping)

**Key Points**

- j is used to track the position to place the next non-zero element.

- The loop goes through each element i:

- If nums[i] is non-zero, it swaps nums[i] with nums[j], and increments j.

**Example**

Input: [0, 1, 0, 3, 12]

Step-by-step after each iteration:

`i=0:` nums[0] = 0 → skip

`i=1:` nums[1] = 1 → swap with nums[0] → [1, 0, 0, 3, 12]

`i=2:` nums[2] = 0 → skip

`i=3:` nums[3] = 3 → swap with nums[1] → [1, 3, 0, 0, 12]

`i=4:` nums[4] = 12 → swap with nums[2] → [1, 3, 12, 0, 0]

Final output: [1, 3, 12, 0, 0]

**Complexity**

**Time complexity: O(n)**

 - Each element is visited exactly once in the for loop (i goes from 0 to n - 1).

**Space Complexity: O(1)**

- The algorithm uses only a constant amount of extra space (int j, or just variables for indexing/swapping).
- It modifies the array in-place, without using extra arrays or lists.

_Explanation source: [original post](https://leetcode.com/problems/move-zeroes/solutions/6884581/)_

```java
import java.util.*;

public class Solution0283_MoveZeroes_Approach2 {
    public void moveZeroes(int[] nums) {
        int j = 0; // Pointer to place the next non-zero element
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                // Swap current element with the element at index j 
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;   // Move j to the next index for placing non-zero
            }
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0283_MoveZeroes_Approach3.java`](./Solution0283_MoveZeroes_Approach3.java)

```java
import java.util.*;

public class Solution0283_MoveZeroes_Approach3 {
    public void moveZeroes(int[] nums) {
        //Do not return anything, modify nums in-place instead.
        int l = 0;
        for(int r = 0; r < nums.length; r++)
            if(nums[r] != 0) {
                int tmp = nums[l];
                nums[l] = nums[r];
                nums[r] = tmp;
                l += 1;
            }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0283_MoveZeroes_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0283_move_zeroes/java/Solution0283_MoveZeroes_Approach1Test.java)
- [`Solution0283_MoveZeroes_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0283_move_zeroes/java/Solution0283_MoveZeroes_Approach2Test.java)
- [`Solution0283_MoveZeroes_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0283_move_zeroes/java/Solution0283_MoveZeroes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
