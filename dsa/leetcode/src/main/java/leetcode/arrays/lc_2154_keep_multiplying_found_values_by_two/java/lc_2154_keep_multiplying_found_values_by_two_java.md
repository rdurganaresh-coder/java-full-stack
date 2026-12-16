<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2154 — Keep Multiplying Found Values by Two

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2154** | 🟢 Easy | Array, Hash Table, Sorting, Simulation | [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1.java`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1.java) · [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2.java`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2.java) · [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3.java`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3.java) | [Open Problem](https://leetcode.com/problems/keep-multiplying-found-values-by-two/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`. You are also given an integer `original` which is the first number that needs to be searched for in `nums`.

You then do the following steps:

  1. If `original` is found in `nums`, **multiply** it by two (i.e., set `original = 2 * original`).
  2. Otherwise, **stop** the process.
  3. **Repeat** this process with the new number as long as you keep finding the number.



Return _the**final** value of _`original`.

**Example 1:**
    
    
    **Input:** nums = [5,3,6,1,12], original = 3
    **Output:** 24
    **Explanation:** 
    - 3 is found in nums. 3 is multiplied by 2 to obtain 6.
    - 6 is found in nums. 6 is multiplied by 2 to obtain 12.
    - 12 is found in nums. 12 is multiplied by 2 to obtain 24.
    - 24 is not found in nums. Thus, 24 is returned.
    

**Example 2:**
    
    
    **Input:** nums = [2,7,9], original = 4
    **Output:** 4
    **Explanation:**
    - 4 is not found in nums. Thus, 4 is returned.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i], original <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1.java`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1.java)

```java
import java.util.*;

public class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1 {

    public int findFinalValue(int[] nums, int original) {
        Arrays.sort(nums);
        for (int num : nums) {
            if (original == num) {
                original *= 2;
            }
        }
        return original;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2.java`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2.java)

```java
import java.util.*;

public class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2 {

    public int findFinalValue(int[] nums, int original) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        while (set.contains(original)) {
            original *= 2;
        }
        return original;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3.java`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We start with a number and repeatedly check if it exists in an array. If it does, we double it and search again. We continue this process until the number can no longer be found in the array.

**Key Insight:** Instead of repeatedly scanning the array, we can use a HashSet for instant lookups and simply follow the doubling chain until we find a number that's not in our set.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Start with 3 → found in array → double to 6
- 6 → found in array → double to 12
- 12 → found in array → double to 24
- 24 → not found → STOP
- **Answer:** 24

**💠 **Example 2**

**Analysis:**
- Start with 4 → not found in array → STOP immediately
- **Answer:** 4

**💠 **Example 3**

**Analysis:**
- 2 → found → becomes 4
- 4 → found → becomes 8
- 8 → found → becomes 16
- 16 → found → becomes 32
- 32 → not found → STOP
- **Answer:** 32

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: CREATING THE HASH SET</span>**

**What's happening here:**
- We create a `HashSet` to store all numbers from the array
- We iterate through each number in `nums` and add it to the set
- This gives us O(1) lookup time instead of O(n) array scanning

**Why use a HashSet:**
- **Array lookup:** O(n) each time we search
- **HashSet lookup:** O(1) each time we search
- **Big difference:** For large arrays, this transforms O(n²) into O(n)

---

**<span style="color:#1E90FF">STEP 2: THE DOUBLING LOOP</span>**

**What's happening here:**
- We check if the current `original` exists in our set
- If it exists, we double it and check again
- The loop continues until we find a number that's not in the set

**The clever part:**
We don't need to worry about the order of numbers in the array. We just follow the doubling chain:
- 3 → 6 → 12 → 24 → ...
- 2 → 4 → 8 → 16 → 32 → ...

Each time we double, we're essentially moving to the "next level" in the sequence.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/keep-multiplying-found-values-by-two/solutions/7360441/)_

```java
import java.util.*;

public class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3 {
    public int findFinalValue(int[] nums, int original) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        
        while (numSet.contains(original)) {
            original *= 2;
        }
        
        return original;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2154_keep_multiplying_found_values_by_two/java/Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1Test.java)
- [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2154_keep_multiplying_found_values_by_two/java/Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2Test.java)
- [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2154_keep_multiplying_found_values_by_two/java/Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
