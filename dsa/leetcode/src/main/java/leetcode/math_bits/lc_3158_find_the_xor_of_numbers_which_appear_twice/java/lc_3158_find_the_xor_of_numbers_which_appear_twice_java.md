<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3158 — Find the XOR of Numbers Which Appear Twice

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3158** | 🟢 Easy | Array, Hash Table, Bit Manipulation | [`Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach1.java`](./Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach1.java) · [`Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2.java`](./Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums`, where each number in the array appears **either** __ once __ or __ twice.

Return the bitwise __`XOR` of all the numbers that appear twice in the array, or 0 if no number appears twice.

**Example 1:**

**Input:** nums = [1,2,1,3]

**Output:** 1

**Explanation:**

The only number that appears twice in `nums` is 1.

**Example 2:**

**Input:** nums = [1,2,3]

**Output:** 0

**Explanation:**

No number appears twice in `nums`.

**Example 3:**

**Input:** nums = [1,2,2,1]

**Output:** 3

**Explanation:**

Numbers 1 and 2 appeared twice. `1 XOR 2 == 3`.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`
  * Each number in `nums` appears either once or twice.

---

## ☕ Java Solutions

### 💡 Approach 1: CPp / JAvA / PyTHON ||🫅Bit Manipulation ||👍100% beats ||😊Easy to understand — [`Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach1.java`](./Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach1.java)

#### 📝 Explanation

**CPP version**

**🧠 Intuition**

The problem asks us to XOR all elements that appear **exactly twice** in the array.
We need a way to count occurrences and apply XOR only on those elements that appear twice.

---

**🚀 Approach**

1️⃣ **Frequency Map**
Use an `unordered_map` to count how many times each number appears in the array.

2️⃣ **Apply XOR**
While iterating, if a number has already appeared once before, apply XOR on it. This ensures we XOR each number only **once when it becomes a duplicate**.

🛑 Only numbers that appear **exactly twice** are considered.

---

**📊 Complexity**

- **Time Complexity**:
  $$O(n)$$ – Each number is visited once, and map operations take constant time.

- **Space Complexity**:
  $$O(n)$$ – For storing the frequency of elements in the map.

---

---

**💻 Code**

---
**☕ Java version**

**🧠 Intuition**

We want to find numbers that appear **exactly twice** and XOR them.
Use a HashMap to track the frequency of each number, and XOR only those that appear twice.

---

**🚀 Approach**

1️⃣ Traverse the array and maintain a frequency map using `HashMap<Integer, Integer>`
2️⃣ When the count reaches **2**, XOR that number with the result.
   - We XOR only when the number becomes a duplicate (i.e., second time).

---

**📊 Complexity**

- **Time Complexity**:
  $$O(n)$$ — Loop through `nums` once.

- **Space Complexity**:
  $$O(n)$$ — For storing frequency in HashMap.

---

---

**💻 Java Code**

---
**🐍 Python Version**

**🧠 Intuition**

Use a dictionary to count how often each number appears.
When a number appears exactly **twice**, apply XOR on it.

---

**🚀 Approach**

1️⃣ Initialize a `defaultdict(int)` for frequency.
2️⃣ Loop through the array and for every number that appears exactly twice, XOR it.

---

**📊 Complexity**

- **Time Complexity**:
  $$O(n)$$ — Single pass through the list.

- **Space Complexity**:
  $$O(n)$$ — Dictionary to store frequencies.

---

**💻 Python Code**

_Explanation source: [original post](https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/solutions/6798428/)_

```java
import java.util.*;

public class Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach1 {
    public int duplicateNumbersXOR(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        int xor = 0;
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
            if (freq.get(num) == 2) {
                xor ^= num;
            }
        }
        return xor;
    }
}
```

### 💡 Approach 2: 3 Approches:  2 Pass | 1 Pass | 1 Pass + constant space — [`Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2.java`](./Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2.java)

#### 📝 Explanation

**Method 1: Two Pass (HashMap)**

**Complexity**

- Time complexity: O(2n) ~ O(n)
- Space complexity: O(n)

**Method 2: One pass (HashMap)**

**Complexity**

- Time complexity: O(n)
- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code: One pass solution**

**Method 3: Optimal (No ussage of Map .i.e Constant space)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/solutions/7553890/)_

```java
import java.util.*;

public class Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2 {
    public int duplicateNumbersXOR(int[] nums) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for(int element : nums) {
            hashMap.put(element, hashMap.getOrDefault(element,0) + 1);
        }
        int result = 0;
        for(Map.Entry<Integer, Integer> map : hashMap.entrySet()) {
            int key = map.getKey();
            int val = map.getValue();

            if(val == 2) {
                result ^= key;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3158_find_the_xor_of_numbers_which_appear_twice/java/Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach1Test.java)
- [`Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3158_find_the_xor_of_numbers_which_appear_twice/java/Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
