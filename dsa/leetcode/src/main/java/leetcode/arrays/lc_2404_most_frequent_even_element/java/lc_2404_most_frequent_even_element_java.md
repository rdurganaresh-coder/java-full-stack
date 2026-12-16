<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2404 — Most Frequent Even Element

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2404** | 🟢 Easy | Array, Hash Table, Counting | [`Solution2404_MostFrequentEvenElement.java`](./Solution2404_MostFrequentEvenElement.java) | [Open Problem](https://leetcode.com/problems/most-frequent-even-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the most frequent even element_.

If there is a tie, return the **smallest** one. If there is no such element, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [0,1,2,2,4,4,1]
    **Output:** 2
    **Explanation:**
    The even elements are 0, 2, and 4. Of these, 2 and 4 appear the most.
    We return the smallest one, which is 2.

**Example 2:**
    
    
    **Input:** nums = [4,4,4,9,2,4]
    **Output:** 4
    **Explanation:** 4 is the even element appears the most.
    

**Example 3:**
    
    
    **Input:** nums = [29,47,21,41,13,37,25,7]
    **Output:** -1
    **Explanation:** There is no even element.
    

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Optimized & Easy Approach✅| JAVA/C++/Python/JS | O(n) Time 🚀 | — [`Solution2404_MostFrequentEvenElement.java`](./Solution2404_MostFrequentEvenElement.java)

#### 📝 Explanation

**🚀 Intuition**

For Most Frequent Even Element, the goal is to identify the even number that appears most frequently in the array. If multiple even numbers have the same highest frequency, we return the smallest one.

The key idea is to track frequencies while scanning the array and continuously maintain the best (most frequent and smallest in case of tie) even number.

---

**🛠️ Approach**

1. Traverse the array once.
2. Ignore all odd numbers immediately.
3. Use a HashMap to store the frequency of even numbers.
4. While updating the frequency:

   * If current frequency is greater than the best frequency, update the answer.
   * If frequencies are equal, choose the smaller number.
5. If no even number exists, return `-1`.

---

**⏱️ Complexity**

* **Time complexity:** ⏳ $$O(n)$$
  We process each element once.

* **Space complexity:** 📦 $$O(k)$$
  Where `k` is the number of distinct even elements stored in the HashMap.

_Explanation source: [original post](https://leetcode.com/problems/most-frequent-even-element/solutions/7928608/)_

```java
import java.util.*;

public class Solution2404_MostFrequentEvenElement {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int ans = -1;
        int maxFreq = 0;

        for (int num : nums) {
            if (num % 2 != 0) continue; 

            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);

            if (count > maxFreq || (count == maxFreq && num < ans)) {
                maxFreq = count;
                ans = num;
            }
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2404_MostFrequentEvenElementTest.java`](../../../../../../test/java/leetcode/arrays/lc_2404_most_frequent_even_element/java/Solution2404_MostFrequentEvenElementTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
