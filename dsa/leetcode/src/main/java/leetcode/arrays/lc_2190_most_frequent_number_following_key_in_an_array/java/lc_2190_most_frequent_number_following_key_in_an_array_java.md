<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2190 — Most Frequent Number Following Key In an Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2190** | 🟢 Easy | Array, Hash Table, Counting | [`Solution2190_MostFrequentNumberFollowingKeyInAnArray.java`](./Solution2190_MostFrequentNumberFollowingKeyInAnArray.java) | [Open Problem](https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.**** You are also given an integer `key`, which is present in `nums`.

For every unique integer `target` in `nums`, **count** the number of times `target` immediately follows an occurrence of `key` in `nums`. In other words, count the number of indices `i` such that:

  * `0 <= i <= nums.length - 2`,
  * `nums[i] == key` and,
  * `nums[i + 1] == target`.



Return _the_`target` _with the**maximum** count_. The test cases will be generated such that the `target` with maximum count is unique.

**Example 1:**
    
    
    **Input:** nums = [1,100,200,1,100], key = 1
    **Output:** 100
    **Explanation:** For target = 100, there are 2 occurrences at indices 1 and 4 which follow an occurrence of key.
    No other integers follow an occurrence of key, so we return 100.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,3], key = 2
    **Output:** 2
    **Explanation:** For target = 2, there are 3 occurrences at indices 1, 2, and 3 which follow an occurrence of key.
    For target = 3, there is only one occurrence at index 4 which follows an occurrence of key.
    target = 2 has the maximum number of occurrences following an occurrence of key, so we return 2.
    

**Constraints:**

  * `2 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * The test cases will be generated such that the answer is unique.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple hashmap way — [`Solution2190_MostFrequentNumberFollowingKeyInAnArray.java`](./Solution2190_MostFrequentNumberFollowingKeyInAnArray.java)

#### 📝 Explanation

**Intuition**

First for loop (iterates through nums)

Finds all numbers appearing after key and updates their count in a HashMap.
Second for loop (iterates through HashMap keys)

Finds the most frequent target.

_Explanation source: [original post](https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/solutions/6549539/)_

```java
import java.util.*;

public class Solution2190_MostFrequentNumberFollowingKeyInAnArray {
	public static int mostFrequent(int[] nums, int key) {

		HashMap<Integer, Integer> hm = new HashMap<>();
		int maxFreq = 0;
		int maxTarget = -1;

		for (int i = 0; i < nums.length-1; i++) {

			if(nums[i] == key) {
				int target = nums[i+1];

				hm.put(target, hm.getOrDefault(target, 0) + 1);

			}

		}
			
		for (int target : hm.keySet()) {
			if (hm.get(target) > maxFreq) {
				maxFreq = hm.get(target);
				maxTarget = target;
			}
		}

		return maxTarget;

	}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2190_MostFrequentNumberFollowingKeyInAnArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2190_most_frequent_number_following_key_in_an_array/java/Solution2190_MostFrequentNumberFollowingKeyInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
