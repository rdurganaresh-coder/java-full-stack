<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #169 — Majority Element

### *Arrays, Hashing & Greedy · Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#169** | 🟢 Easy | Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm | [`Solution0169_MajorityElement_Approach1.java`](./Solution0169_MajorityElement_Approach1.java) · [`Solution0169_MajorityElement_Approach2.java`](./Solution0169_MajorityElement_Approach2.java) | [Open Problem](https://leetcode.com/problems/majority-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of size `n`, return _the majority element_.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

**Example 1:**
    
    
    **Input:** nums = [3,2,3]
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** nums = [2,2,1,1,1,2,2]
    **Output:** 2
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 5 * 10^4`
  * `-10^9 <= nums[i] <= 10^9`
  * The input is generated such that a majority element will exist in the array.



**Follow-up:** Could you solve the problem in linear time and in `O(1)` space?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】2 solutions using HashMap - O(n) space and without HashMap - O(1) space — [`Solution0169_MajorityElement_Approach1.java`](./Solution0169_MajorityElement_Approach1.java)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 169. Majority Element video is available from here](https://youtu.be/sBuRjHqDTzY)**

Thank you for your support!

---

⭐️ I have a video for Majority Element Ⅱ.

---

**Approach**

Question. What data should we have to solve this question?

It's obvious that we should have freqency of each number, right? But we cannot solve it with only freqency of each number.

Why?

Because we don't know current max frequency of number, so

---

⭐️ Points

We should keep
- max frequency of specific number (Let's say majoirty)
- freqency of each number

To keep information above, we use `simple variable` for max frequency and `HashMap` for freqency of each number, because we need to keep relations between each number and frequency and we have multiple data, so HashMap is good data structure for this question.

---

Let' see one by one.

First of all, we find `2` at index 0

Then compare `frequency of current number vs majority`.

Current number wins, so update `majority` and `res`.

Next, we find `2` again

Then compare `frequency of current number vs majority`.

Current number wins, so update `majority` and `res`.

Next, we find `1`

Then compare `frequency of current number vs majority`.

Current number loses, so we don't update `majority` and `res`.

Next, we find `1`

Then compare `frequency of current number vs majority`.

Current number loses, so we don't update `majority` and `res`.

Next, we find `1`

Then compare `frequency of current number vs majority`.

Current number wins, so we update `majority` and `res`.

Next, we find `2`

Then compare `frequency of current number vs majority`.

Current number loses, so we don't update `majority` and `res`.

Next, we find `2`

Then compare `frequency of current number vs majority`.

Current number wins, so we update `majority` and `res`.

Easy😆!
Let's see a real solution code and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

**Initialization**

Explanation:
- We initialize an empty hash table (`hash`) to store the frequency of each element encountered in the `nums` list.
- `res` and `majority` are initialized to `0`.
- `res` will store the majority element, while `majority` will store its count.

**Iterating Through the List**

Explanation:
- The code iterates through each element `n` in the `nums` list.

**Updating Frequency in the Hash Table**

Explanation:
- For each element `n`, we update its frequency in the `hash` table.
- If `n` is not in the hash table, `hash.get(n, 0)` returns `0` (default value), and we add `1` to it.
- If `n` is already in the hash table, we increment its frequency by `1`.

**Finding the Majority Element**

Explanation:
- After updating the frequency of `n`, we check if its frequency is greater than the current `majority`.
- If so, we update `res` to the current element `n` and `majority` to its frequency.
- This ensures that `res` always stores the element with the highest frequency encountered so far.

**Return the Majority Element**

Explanation:
- Once all elements in `nums` have been processed, we return the `res`, which contains the majority element.

This algorithm efficiently finds the majority element in the given list by using a hash table to store the frequency of each element encountered during the iteration.

---

**Solution 2 - O(1) space**

We use the same idea of solution 1 above but actually, we don't have to use `HashMap`.

We use two variables `res` and `majority`.

---

⭐️ Points

`res` is return value.
`majority` is frequency of majority number(= `res`).

Every time current number is the same as `res`, we add `+1` to `majority`. If not, we add `-1` to `majority`.

When `majority` is `0`, it's time to change majority number(= `res`), because every time current number and `res` are different, we add `-1` to `majority`, so if `majority` is `0`, that means a current majority number(= `res`) is not the majority number anymore. That's why when `majority` is `0`, update `res` with current number.

---

If you understand solution 1, I hope we understand solution 2 very easily!

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

**Initialization**

Explanation:
- `res` and `majority` are initialized to `0`.
- `res` will store the majority element, while `majority` will store its count.

**Iterating Through the List**

Explanation:
- The code iterates through each element `n` in the `nums` list.

**Updating Majority Element**

Explanation:
- If `majority` is `0`, it means we have encountered a new element which might be the majority element.
- So, we update `res` to the current element `n`.

**Updating Majority Count**

Explanation:
- We update the `majority` count based on whether the current element `n` is equal to the current majority element `res`.
- If `n` is equal to `res`, we increment the `majority` count by `1`. Otherwise, we decrement it by `1`.

**Return the Majority Element**

Explanation:
- Once all elements in `nums` have been processed, we return the `res`, which contains the majority element.

This algorithm efficiently finds the majority element in the given list by using a constant amount of extra space and traversing the list only once. It employs the Boyer-Moore Majority Vote algorithm to achieve this.

---

⭐️ I have a video for Majority Element Ⅱ.

---

Thank you for reading my post.

**[⭐️ 88. Merge Sorted Array video is available from here](https://youtu.be/TTWKBqG-6IU)**

_Explanation source: [original post](https://leetcode.com/problems/majority-element/solutions/5845732/)_

```java
import java.util.*;

public class Solution0169_MajorityElement_Approach1 {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> hash = new HashMap<>();
        int res = 0;
        int majority = 0;

        for (int n : nums) {
            hash.put(n, 1 + hash.getOrDefault(n, 0));
            if (hash.get(n) > majority) {
                res = n;
                majority = hash.get(n);
            }
        }

        return res;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0169_MajorityElement_Approach2.java`](./Solution0169_MajorityElement_Approach2.java)

```java
import java.util.*;

public class Solution0169_MajorityElement_Approach2 {
    public int majorityElement(int[] nums) {
        int res = 0, count = 0;
        
        for(int n: nums) {
            if(count == 0)
                res = n;
            count += (n == res? 1: -1);
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0169_MajorityElement_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0169_majority_element/java/Solution0169_MajorityElement_Approach1Test.java)
- [`Solution0169_MajorityElement_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0169_majority_element/java/Solution0169_MajorityElement_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
