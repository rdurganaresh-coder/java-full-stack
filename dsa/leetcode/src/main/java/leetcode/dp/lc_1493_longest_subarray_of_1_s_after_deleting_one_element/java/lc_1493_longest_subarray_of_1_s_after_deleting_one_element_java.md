<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1493 — Longest Subarray of 1's After Deleting One Element

### *Dynamic Programming · Array, Dynamic Programming, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1493** | 🟡 Medium | Array, Dynamic Programming, Sliding Window | [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1.java`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1.java) · [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2.java`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2.java) · [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3.java`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary array `nums`, you should delete **one** element from it.

Return the size of the **longest non-empty subarray** containing only 1's in the resulting array. Return 0 if there is no such **subarray**.

**Example 1:**
    
    
    **Input:** nums = [1,1,0,1]
    **Output:** 3
    **Explanation:** After deleting the number in position 2, [1,1,1] contains 3 numbers with value of 1's.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,1,1,0,1,1,0,1]
    **Output:** 5
    **Explanation:** After deleting the number in position 4, [0,1,1,1,1,1,0,1] longest subarray with value of 1's is [1,1,1,1,1].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 2
    **Explanation:** You must delete one element.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either 0 or 1.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1.java`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1.java)

```java
import java.util.*;

public class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1 {
    public int longestSubarray(int[] nums) {
        // Number of zero's in the window.
        int zeroCount = 0;
        int longestWindow = 0;
        // Left end of the window.
        int start = 0;
        
        for (int i = 0; i < nums.length; i++) {
            zeroCount += (nums[i] == 0 ? 1 : 0);
                          
            // Shrink the window until the count of zero's
            // is less than or equal to 1.
            while (zeroCount > 1) {
                zeroCount -= (nums[start] == 0 ? 1 : 0);
                start++;
            }
              
            longestWindow = Math.max(longestWindow, i - start);
        }

        return longestWindow;
    }
}
```

### 💡 Approach 2: 【Video】Sliding Window Solution — [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2.java`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2.java)

#### 📝 Explanation

**Intuition**

Using Sliding Window.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This problem can be efficiently solved using the sliding window technique.

`max_length` is return value
`last_zero` is the last position we saw `0`. I'll explain why we initilize `-1` later.

**The key idea is to maintain a window that allows at most one zero while traversing the array.**

First of all we find `0` at index `0`. When we find `0`, we will update left pointer with

In this problem, we need to delete exactly one 0 to create the longest subarray consisting of only 1s.

**This means that the sliding window can contain at most one 0.** If the right pointer (R) encounters a 0, and there's already a 0 in the window, there would be two zeros, which violates the rule.

Therefore, when a new 0 is found, we need to treat the previous 0 as deleted and start the window from the position right after it. The position of that previous 0 is stored in `last_zero`.

**Now last_zero is out of between left and right**, so update last_zero like this.

Next

I'll speed up.

**Why we start last_zero with -1?**

Think about this case.

We update left pointer when we find zero with right pointer. When we find 0 at index 2. Let's see what happen if we start last_zero from index 0.

In that case, left should be.

We want whole range because we have only one 0 in the array. The answer should be length 4. But we can't get legnth 4 because left pointer is already at index 1. index 0 is out of the range.

Let's see if we start last_zero with -1.

Update left pointer.

We successfully include index 0 as a part of range between left and right. That's why we will be able to get legnth 4 in the end.

---

⭐️ Point

When number of 0 in the input array is 1, we can return whole range. We start last_zero with -1 to get whole range in the situation,

---

Looks Good!
Let's see solution codes!

---

⭐️ Sliding Window Video.

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/solutions/6855408/)_

```java
import java.util.*;

public class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2 {
    public int longestSubarray(int[] nums) {
        int left = 0;
        int max_length = 0;
        int last_zero = -1;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                left = last_zero + 1;
                last_zero = right;
            }

            max_length = Math.max(max_length, right - left);
        }

        return max_length;        
    }
}
```

### 💡 Approach 3: 🌟✨--> Easy to Understand 🧠 | 🎯 Best for Learning 📘 | 🚀 Beginner Friendly 👶 — [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3.java`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3.java)

#### 📝 Explanation

---

**Intuition**

We are asked to find the **longest subarray of 1’s if we are allowed to delete exactly one element**.
That means in a sequence of numbers (only 0’s and 1’s), we can remove at most **one zero** and try to make the longest continuous sequence of 1’s.
So, we need to keep track of how many zeros are inside our current window (subarray). If there is more than one zero, we shrink the window until it contains only one zero again.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
1. We use the **sliding window technique** with two pointers (`i` for the start, `j` for the end).
2. As we move `j` through the array:

   * If `nums[j]` is `0`, we increase the `count` of zeros in the window.
   * If `count > 1` (more than one zero), it means our window is invalid.

     * To fix it, we move `i` (the left pointer) forward until only one zero remains in the window.
3. At each step, we calculate the window length (`j - i`) and update the maximum length found so far.

   * Notice we use `j - i` instead of `j - i + 1` because we must **delete one element** (the zero).
4. Finally, return the maximum length (`maxi`).

This ensures we always maintain a window with **at most one zero**, giving us the longest sequence of 1’s we can get after deleting one element.

---

---
You can understand the flow of the program by seeing the dry run of the code so just follow this and see the code in parallel also for better understanding.

`nums = [1, 1, 0, 1]`

---

**Initial values**

* `i = 0, j = 0, count = 0, maxi = 0`

---

**Step 1: `j = 0 → nums[0] = 1`**

* It’s not zero → `count = 0`
* `while(count > 1)` → not executed
* `maxi = max(0, j - i) = max(0, 0 - 0) = 0`
* Move `j → 1`

---

**Step 2: `j = 1 → nums[1] = 1`**

* Still not zero → `count = 0`
* Window = `[i=0 .. j=1] = [1,1]`
* `maxi = max(0, 1 - 0) = 1`
* Move `j → 2`

---

**Step 3: `j = 2 → nums[2] = 0`**

* Found a zero → `count = 1`
* `while(count > 1)` → not executed (only 1 zero allowed)
* Window = `[i=0 .. j=2] = [1,1,0]`
* `maxi = max(1, 2 - 0) = 2`
* Move `j → 3`

---

**Step 4: `j = 3 → nums[3] = 1`**

* It’s 1 → `count` still `1`
* Window = `[i=0 .. j=3] = [1,1,0,1]`
* `maxi = max(2, 3 - 0) = 3`
* Move `j → 4` (end of array)

---

**Final Answer**

`maxi = 3`

---

✅ So for `nums = [1,1,0,1]`, the longest subarray of 1’s after deleting one element is length **3**.
👉 If we delete the `0`, the array becomes `[1,1,1]` which has 3 continuous ones.

---

**Complexity**

* **Time complexity:**
  Each element is visited at most twice (once by `j` and once by `i`).
  So the complexity is **O(n)**, where `n` is the length of the array.

* **Space complexity:**
  We only use a few extra variables (`i`, `j`, `count`, `maxi`).
  So the complexity is **O(1)** (constant space).

_Explanation source: [original post](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/solutions/7115062/)_

```java
import java.util.*;

public class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3 {
    public int longestSubarray(int[] nums) {
        int i=0,j=0,n=nums.length;
        int maxi=0,count=0;
        while(j<n){
            if(nums[j]==0){
                count++;
            }
            while(count>1){
                if(nums[i]==0){
                    count--;
                }
                i++;
            }
            maxi=Math.max(maxi,j-i);
            j++;
        }
        
        return maxi;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1493_longest_subarray_of_1_s_after_deleting_one_element/java/Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1Test.java)
- [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1493_longest_subarray_of_1_s_after_deleting_one_element/java/Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2Test.java)
- [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1493_longest_subarray_of_1_s_after_deleting_one_element/java/Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
