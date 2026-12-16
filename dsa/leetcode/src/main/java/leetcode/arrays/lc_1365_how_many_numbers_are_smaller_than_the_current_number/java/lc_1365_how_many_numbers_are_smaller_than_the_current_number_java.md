<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1365 — How Many Numbers Are Smaller Than the Current Number

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1365** | 🟢 Easy | Array, Hash Table, Sorting, Counting Sort | [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1.java`](./Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1.java) · [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach2.java`](./Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `nums`, for each `nums[i]` find out how many numbers in the array are smaller than it. That is, for each `nums[i]` you have to count the number of valid `j's` such that `j != i` **and** `nums[j] < nums[i]`.

Return the answer in an array.

**Example 1:**
    
    
    **Input:** nums = [8,1,2,2,3]
    **Output:** [4,0,1,1,3]
    **Explanation:** 
    For nums[0]=8 there exist four smaller numbers than it (1, 2, 2 and 3). 
    For nums[1]=1 does not exist any smaller number than it.
    For nums[2]=2 there exist one smaller number than it (1). 
    For nums[3]=2 there exist one smaller number than it (1). 
    For nums[4]=3 there exist three smaller numbers than it (1, 2 and 2).
    

**Example 2:**
    
    
    **Input:** nums = [6,5,4,8]
    **Output:** [2,1,0,3]
    

**Example 3:**
    
    
    **Input:** nums = [7,7,7,7]
    **Output:** [0,0,0,0]
    

**Constraints:**

  * `2 <= nums.length <= 500`
  * `0 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Fastest Solution || BEATS 100% || Easy-To-Understand ✅ — [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1.java`](./Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The numbers are constrained to the range [0, 100]. Instead of comparing every element with every other (which is O(n^2)), we can:

1) Count how many times each value appears (frequency).
2) Build a prefix sum over these counts so that for any value v, we know how many numbers are ≤ v.
3) Then, for each nums[i] = v, the count of numbers strictly less than v is simply the prefix count at v - 1.
**Approach**

<!-- Describe your approach to solving the problem. -->
1) Frequency array (freq[0..100]): Count occurrences of each number in nums.
2) Prefix sum on freq: Convert freq[v] to “how many numbers are ≤ v”.
3) Answer construction: For each nums[i] = v,

    - <p>If v == 0, answer is 0 (no smaller values exist).
    - <p>Else, answer is freq[v - 1] (count of numbers strictly less than v).

This is a classic counting-sort style technique exploiting the small, fixed value range.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n+K)$$, where nnn is the length of nums and $$K$$ = 101 (the value range). Since $$K$$ is constant, this is effectively $$O(n)$$.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(K)$$ auxiliary for the frequency/prefix array (plus the output array), i.e., $$O(1)$$ extra space w.r.t. input size.

_Explanation source: [original post](https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/solutions/7327960/)_

```java
import java.util.*;

public class Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1 {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        // Frequency array for values in range [0, 100].
        // allNums[v] will first store how many times value v appears in nums.
        int[] allNums = new int[101];

        // Result array. res[i] = count of numbers strictly smaller than nums[i].
        int[] res = new int[nums.length];

        // 1) Build frequency counts for each value in nums.
        // After this loop: allNums[v] = number of occurrences of v in nums.
        for (int i = 0; i < nums.length; i++) {
            allNums[nums[i]]++;
        }

        // 2) Convert frequency array into a prefix sum array.
        // After this loop: allNums[v] = number of elements <= v.
        for (int i = 1; i < 101; i++) {
            allNums[i] += allNums[i - 1];
        }

        
        // 3) Compute result
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                // If value is 0, no smaller numbers exist
                res[i] = 0;
            } else {
                // Otherwise, count of numbers strictly less than nums[i]
                res[i] = allNums[nums[i] - 1];
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach2.java`](./Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**Approach**

**THE ESSENCE OF THE PROBLEM**

For each number in an array, we need to count how many other numbers in the same array are smaller than it.

**Key Insight:** Instead of comparing each number with every other number (O(n²)), we can use the fact that numbers are between 0 and 100 to create a frequency-based solution.

---
You know, when you first see a problem like this, it seems like you have to try all the others for each number. But if you think about it, the solution turns out to be surprisingly elegant. We simply count how many times each number appears, and then use prefix sums.

The logic is intuitive: if we know how many numbers are smaller than the current one, then the answer is simply the sum of all the frequencies of the numbers that are smaller. It's like adding up coins of different denominations—first we count how many coins of each denomination there are, and then we simply add them up.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Frequencies: 1→1, 2→2, 3→1, 8→1
- Prefix sums: for 1→0, for 2→1, for 3→3, for 8→4
- **Answer:** [4,0,1,1,3]

**💠 **Example 2**

**Analysis:**
- Frequencies: 4→1, 5→1, 6→1, 8→1
- Prefix sums: for 4→0, for 5→1, for 6→2, for 8→3
- **Answer:** [2,1,0,3]

**💠 **Example 3**

**Analysis:**
- Frequency: 7→4
- Prefix sums: for 7→0 (no numbers less than 7)
- **Answer:** [0,0,0,0]

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: COUNTING FREQUENCIES</span>**

**What's happening here:**
- Create an array `count` with 101 elements (numbers from 0 to 100)
- Loop through all the numbers in `nums` and increment the counter for each number

**Example for `[8,1,2,2,3]`:**

**In simple terms:** We simply recounted how many times each number appears in the original array.

---

**<span style="color:#1E90FF">STEP 2: BUILDING PREFIX SUMS</span>**

**How ​​it works:**
- `smallerCount[i]` will contain the sum of all `count[j]` where `j < i`
- We go from smaller numbers to larger ones and accumulate the sum

**Example for `[8,1,2,2,3]`:**

**What this means:**
- `smallerCount[2] = 1` → there are fewer than 2 numbers in total 1 (that's one 1)
- `smallerCount[3] = 3` → there are 3 numbers less than 3 (one 1 + two 2s)
- `smallerCount[8] = 4` → there are 4 numbers less than 8 (1+2+1)

---

**<span style="color:#1E90FF">STEP 3: BUILDING THE RESULT</span>**

**How ​​it works:**
- Iterate over the original `nums` array
- For each `nums[i]`, take the ready value from `smallerCount[nums[i]]`

**Example for `[8,1,2,2,3]`:**
- `nums[0]=8` → `smallerCount[8]=4`
- `nums[1]=1` → `smallerCount[1]=0`
- `nums[2]=2` → `smallerCount[2]=1`
- `nums[3]=2` → `smallerCount[2]=1`
- `nums[4]=3` → `smallerCount[3]=3`

**Result:** `[4,0,1,1,3]` ✓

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

_Explanation source: [original post](https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/solutions/7320974/)_

```java
import java.util.*;

public class Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach2 {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] count = new int[101]; 
        int n = nums.length;
        for (int num : nums) count[num]++;
        
        int[] smallerCount = new int[101];
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            smallerCount[i] = sum; 
            sum += count[i];  
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = smallerCount[nums[i]];
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1365_how_many_numbers_are_smaller_than_the_current_number/java/Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1Test.java)
- [`Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1365_how_many_numbers_are_smaller_than_the_current_number/java/Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
