<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1673 — Find the Most Competitive Subsequence

### *Stacks & Queues · Array, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1673** | 🟡 Medium | Array, Stack, Greedy, Monotonic Stack | [`Solution1673_FindTheMostCompetitiveSubsequence.java`](./Solution1673_FindTheMostCompetitiveSubsequence.java) | [Open Problem](https://leetcode.com/problems/find-the-most-competitive-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and a positive integer `k`, return _the most**competitive** subsequence of _`nums` _of size_`k`.

An array's subsequence is a resulting sequence obtained by erasing some (possibly zero) elements from the array.

We define that a subsequence `a` is more **competitive** than a subsequence `b` (of the same length) if in the first position where `a` and `b` differ, subsequence `a` has a number **less** than the corresponding number in `b`. For example, `[1,3,4]` is more competitive than `[1,3,5]` because the first position they differ is at the final number, and `4` is less than `5`.

**Example 1:**
    
    
    **Input:** nums = [3,5,2,6], k = 2
    **Output:** [2,6]
    **Explanation:** Among the set of every possible subsequence: {[3,5], [3,2], [3,6], [5,2], [5,6], [2,6]}, [2,6] is the most competitive.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,3,3,5,4,9,6], k = 4
    **Output:** [2,3,3,4]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: 🧠 Monotonic Stack | Greedy Approach | O(n) Time | Clean & Efficient Solution — [`Solution1673_FindTheMostCompetitiveSubsequence.java`](./Solution1673_FindTheMostCompetitiveSubsequence.java)

#### 📝 Explanation

**Approach**

We need to find the most competitive subsequence of length k from the given array nums.
A subsequence is more competitive if it is lexicographically smaller than other subsequences of the same length.

To achieve this efficiently, we use a monotonic stack approach:

Iterate through the array:

For each element val, while:

The stack is not empty,

The top of the stack (st.peek()) is greater than the current element,

And there are still enough elements left to reach a total size of k (checked by (st.size() + (nums.length - ind)) > k),

We pop from the stack to remove a larger element that makes the sequence less competitive.

Push the current element onto the stack if the stack size is less than k.

After traversing all elements, the stack contains the most competitive subsequence.

Finally, we build the result array by popping elements from the stack in reverse order.

**Complexity**

- Time complexity:
O(n) — Each element is pushed and popped from the stack at most once.

- Space complexity:
O(k) — The stack stores at most k elements for the subsequence.

_Explanation source: [original post](https://leetcode.com/problems/find-the-most-competitive-subsequence/solutions/7272191/)_

```java
import java.util.*;

public class Solution1673_FindTheMostCompetitiveSubsequence {
    public int[] mostCompetitive(int[] nums, int k) {
        Stack<Integer> st = new Stack<>();

        int ind = 0;
        for(int val : nums){
            while(!st.isEmpty() && st.peek() > val && (st.size() + (nums.length - ind)) > k){
                st.pop();
            }

            if(st.size() < k){
                st.push(val);
            }
            ind++;
        }

        ind = k - 1;
        int[] res = new int[k];
        while(!st.isEmpty()){
            res[ind--] = st.pop();
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1673_FindTheMostCompetitiveSubsequenceTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1673_find_the_most_competitive_subsequence/java/Solution1673_FindTheMostCompetitiveSubsequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
