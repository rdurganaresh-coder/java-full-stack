<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1004 — Max Consecutive Ones III

### *Binary Search · Array, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1004** | 🟡 Medium | Array, Binary Search, Sliding Window, Prefix Sum | [`Solution1004_MaxConsecutiveOnesIii_Approach1.java`](./Solution1004_MaxConsecutiveOnesIii_Approach1.java) · [`Solution1004_MaxConsecutiveOnesIii_Approach2.java`](./Solution1004_MaxConsecutiveOnesIii_Approach2.java) | [Open Problem](https://leetcode.com/problems/max-consecutive-ones-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary array `nums` and an integer `k`, return _the maximum number of consecutive_`1` _'s in the array if you can flip at most_ `k` `0`'s.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
    **Output:** 6
    **Explanation:** [1,1,1,0,0,_**1** ,1,1,1,1,**1**_]
    Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.

**Example 2:**
    
    
    **Input:** nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
    **Output:** 10
    **Explanation:** [0,0,_1,1,**1** ,**1** ,1,1,1,**1** ,1,1_,0,0,0,1,1,1,1]
    Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either 0 or 1.
  * `0 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Easy Sliding Window Method✅ Beats💯✅Best Approach✅ — [`Solution1004_MaxConsecutiveOnesIii_Approach1.java`](./Solution1004_MaxConsecutiveOnesIii_Approach1.java)

```java
import java.util.*;

public class Solution1004_MaxConsecutiveOnesIii_Approach1 {
    public int longestOnes(int[] nums, int k) {
        int left = 0, maxLength = 0, zeroCount = 0;
        for (int right = 0; right < nums.length; ++right) {
            if (nums[right] == 0) {
                zeroCount++;
            }
            while (zeroCount > k) {
                if (nums[left] == 0) {
                    zeroCount--;
                }
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
```

### 💡 Approach 2: 【Video】Sliding Window Technique with Two Pointers — [`Solution1004_MaxConsecutiveOnesIii_Approach2.java`](./Solution1004_MaxConsecutiveOnesIii_Approach2.java)

#### 📝 Explanation

**Intuition**

I came up with 2 solutions with two pointers and binary search. But binary search solution is inefficient, so I'll show you two pointer solution.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Since we only need to return the maximum number of consecutive 1's in the array, it's enough to keep track of the starting position of 1's (the left end) and the right end after flipping up to k zeros to 1's. In other words, a two pointers approach using a left and right pointer seems like a good fit for this problem.

We put left and right at index 0.

Then we try to find 0 with right pointers and we will find 0 at index 3. We can flip 0 to 1 at most k time. That's why Add -1 to k when we find 0 with right pointer. then we continue.

Again, we find 0 at index 4 but we can flip the 0 to 1.

We find 0 at index 5. Add -1 to k. k reached less than 0(= -1). In that case, we need to make the range between left and right short, because we can flip 0 to 1 k times at most. -1 means we break a constraint. At the same time, we add `+1` to k if current left pointer is pointing 0, becuase to make the range short, we will move left pointer to next position, so if value of current position(index 0) is 0, the 0 will be out of bounds, that's why we can add +1 to k.

In this case, value of index 0 is 1, so just move left pointer to index 1

Next

We find 1, so just keep k = -1 and then try to make the range short because k = -1. we flip more than k times. We can't expand the range anymore. Current value is 1 at index 1, so don't add +1 to k.

I'll speed up.

We don't move left to next time. I'll exipain it later.

Now we reached end of input array. Stop iteration.

I think some people might misunderstand, so let me give one more example.

Here is an important point. Somebody is wondering "hey you flip more than k times".

**What does the range between left and right represent?**

Look at this case above.

At index 5, k was 0, we were not able to flip 0 to 1 at index 5. **That means the longest range found under the constraint of k is [1,1,0,1,1], which has a length of 5.** The left and right pointers represent this current maximum length of 5, and from now on, we’ll try to find a longer range, keeping this length as the minimum threshold.

In other words, as long as k is negative, we must always maintain at least this length of 5. We cannot expand the window to length 6 or 7 unless we return k to a non-negative value. Also, any range shorter than length 5 can be ignored, as it will never be part of the final answer.

In the first example,

The reason why we expand the range is we found the longest range from index 0 to index 4(= [1,1,1,0,0]). But from index 4 to index 9, we found the longest range again(= [0,0,1,1,1,1]). That's why we expanded the range and length 6 became default length.

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

⭐️ Other Sliding WIndow Technique Question

_Explanation source: [original post](https://leetcode.com/problems/max-consecutive-ones-iii/solutions/6826967/)_

```java
import java.util.*;

public class Solution1004_MaxConsecutiveOnesIii_Approach2 {
    public int longestOnes(int[] nums, int k) {
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                k--;
            }

            if (k < 0) {
                if (nums[left] == 0) {
                    k++;
                }
                left++;
            }
        }

        return nums.length - left;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1004_MaxConsecutiveOnesIii_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1004_max_consecutive_ones_iii/java/Solution1004_MaxConsecutiveOnesIii_Approach1Test.java)
- [`Solution1004_MaxConsecutiveOnesIii_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1004_max_consecutive_ones_iii/java/Solution1004_MaxConsecutiveOnesIii_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
