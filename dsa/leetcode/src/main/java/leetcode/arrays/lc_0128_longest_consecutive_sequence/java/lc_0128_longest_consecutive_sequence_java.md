<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #128 — Longest Consecutive Sequence

### *Arrays, Hashing & Greedy · Array, Hash Table, Union-Find*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#128** | 🟡 Medium | Array, Hash Table, Union-Find | [`Solution0128_LongestConsecutiveSequence_Approach1.java`](./Solution0128_LongestConsecutiveSequence_Approach1.java) · [`Solution0128_LongestConsecutiveSequence_Approach2.java`](./Solution0128_LongestConsecutiveSequence_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-consecutive-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an unsorted array of integers `nums`, return _the length of the longest consecutive elements sequence._

You must write an algorithm that runs in `O(n)` time.

**Example 1:**
    
    
    **Input:** nums = [100,4,200,1,3,2]
    **Output:** 4
    **Explanation:** The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
    

**Example 2:**
    
    
    **Input:** nums = [0,3,7,2,5,8,4,6,0,1]
    **Output:** 9
    

**Example 3:**
    
    
    **Input:** nums = [1,0,1,2]
    **Output:** 3
    

**Constraints:**

  * `0 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Check n - 1 — [`Solution0128_LongestConsecutiveSequence_Approach1.java`](./Solution0128_LongestConsecutiveSequence_Approach1.java)

#### 📝 Explanation

**Intuition**

Check if current number is a start number of consecutive sequence

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

To understand this question easily, let's sort all numbers.

We should return `4` because there are 4 consecutive sequence from `1` to `4`.

---

Question

How can you know you can start from `1`?

---

Thinking time...

...😅

...😩

...！😃

---

⭐️ Points

My strategy is to check `n - 1`.

For example, if `n` is `4`, `n - 1` is `3`. **We have `3` in the input array. That's why `4` is not start number of consecutive sequence.**

The same reason will apply to `2` and `3`.

For `1`, `n - 1` is `0`. **We don't have `0` in the input array. That's why we know that `1` is start number of consecutive sequence.**

---

Let's see one by one.

We found `100` and `n - 1` is `99`, so `100` is a start number.

After that, we add `1` to `100` which is `101`. We don' have `101` in the input array.

Next, we found `4`. `n - 1` is `3`, we have `3` in the input array, so skip `4`.

Next, we found `200` `n - 1` is `199` which is a start number. But we don't have `201` when we add `1` to `200`.

Next, we found `1` which is a start number.

Add `1` to `1` which is `2`. We have `2`, so longest is now `2`.
Add `1` to `2` which is `3`. We have `3`, so longest is now `3`.
Add `1` to `3` which is `4`. We have `4`, so longest is now `4`.
Add `1` to `4` which is `5`. We don't have `5`, so longest is now `4`.

Let me skip explanation of `2` and `3`. We will skip them because we have `1` and `2` in the input array.

Easy!😆
Let's see solution codes and step by step algorithm!

---

---

**Complexity**

This is based on Python. Other language might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Convert List to Set**:

   - Convert the list `nums` to a set `num_set` to allow O(1) time complexity for checking the presence of elements. This step ensures that we can quickly determine if a number is part of the sequence.

2. **Initialize the Longest Sequence Length**:

   - Initialize a variable `longest` to keep track of the length of the longest consecutive sequence found so far. Set it to 0 initially.

3. **Iterate Through Each Number in the List**:

   - Iterate through each number `n` in the list `nums`.

4. **Check if Current Number is the Start of a Sequence**:

   - For each number `n`, check if `n - 1` is not in `num_set`. This check determines if `n` is the start of a new sequence. If `n - 1` is not present, it means `n` is the smallest number in the current sequence.

5. **Initialize Length of Current Sequence**:

   - If `n` is the start of a new sequence, initialize a variable `length` to 1. This variable will keep track of the length of the current sequence starting with `n`.

6. **Extend the Current Sequence**:

   - Use a `while` loop to extend the current sequence. While `n + length` is present in `num_set`, increment `length`. This loop continues until the next consecutive number is not found in the set, indicating the end of the current sequence.

7. **Update the Longest Sequence Length**:

   - After determining the length of the current sequence, update `longest` by taking the maximum of `longest` and `length`. This ensures that `longest` always holds the length of the longest consecutive sequence found so far.

8. **Return the Result**:

   - After iterating through all numbers in the list, return `longest`, which now holds the length of the longest consecutive sequence.

---

**⭐️ Subscribe URL**

**⭐️ Related Video**

**3 Longest Substring Without Repeating Characters**

_Explanation source: [original post](https://leetcode.com/problems/longest-consecutive-sequence/solutions/6398280/)_

```java
import java.util.*;

public class Solution0128_LongestConsecutiveSequence_Approach1 {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int longest = 0;

        for (int num : numSet) {
            if (!numSet.contains(num - 1)) {
                int length = 1;

                while (numSet.contains(num + length)) {
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0128_LongestConsecutiveSequence_Approach2.java`](./Solution0128_LongestConsecutiveSequence_Approach2.java)

```java
import java.util.*;

public class Solution0128_LongestConsecutiveSequence_Approach2 {
    public int longestConsecutive(int[] nums) {
       if (nums.length == 0) return 0;
       HashSet<Integer> hs = new HashSet<>();
       for(int num:nums) hs.add(num);
       int longest =1;
       for(int num: nums ){
           //check if the num is the start of a sequence by checking if left exists
           if(!hs.contains(num-1)){ // start of a sequence
                int count =1;
                while(hs.contains(num + 1)){ // check if hs contains next no.
                    num++;
                    count++;
                }
                longest = Math.max(longest, count);
                
           }
           if(longest > nums.length/2) break;

       }
       return longest;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0128_LongestConsecutiveSequence_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0128_longest_consecutive_sequence/java/Solution0128_LongestConsecutiveSequence_Approach1Test.java)
- [`Solution0128_LongestConsecutiveSequence_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0128_longest_consecutive_sequence/java/Solution0128_LongestConsecutiveSequence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
