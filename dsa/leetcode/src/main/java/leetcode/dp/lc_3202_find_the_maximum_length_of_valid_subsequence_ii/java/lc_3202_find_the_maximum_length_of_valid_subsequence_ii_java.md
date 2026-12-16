<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3202 — Find the Maximum Length of Valid Subsequence II

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3202** | 🟡 Medium | Array, Dynamic Programming | [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1.java`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1.java) · [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2.java`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2.java) · [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3.java`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`. 

A subsequence `sub` of `nums` with length `x` is called **valid** if it satisfies:

  * `(sub[0] + sub[1]) % k == (sub[1] + sub[2]) % k == ... == (sub[x - 2] + sub[x - 1]) % k.`

Return the length of the **longest** **valid** subsequence of `nums`. 

**Example 1:**

**Input:** nums = [1,2,3,4,5], k = 2

**Output:** 5

**Explanation:**

The longest valid subsequence is `[1, 2, 3, 4, 5]`.

**Example 2:**

**Input:** nums = [1,4,2,3,1,4], k = 3

**Output:** 4

**Explanation:**

The longest valid subsequence is `[1, 4, 1, 4]`.

**Constraints:**

  * `2 <= nums.length <= 10^3`
  * `1 <= nums[i] <= 10^7`
  * `1 <= k <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1.java`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1.java)

```java
import java.util.*;

public class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1 {

    public int maximumLength(int[] nums, int k) {
        int[][] dp = new int[k][k];
        int res = 0;
        for (int num : nums) {
            num %= k;
            for (int prev = 0; prev < k; prev++) {
                dp[prev][num] = dp[num][prev] + 1;
                res = Math.max(res, dp[prev][num]);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 100% 🔥 | 🌟 O(N * K) 🌟 | 🔥 2-DP + MA 🔥 — [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2.java`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2.java)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

The idea is to find the **longest subsequence in the array where the pattern** of `remainders` when **each number is divided by** `k` follows a **consistent transition**. Instead of remembering the **actual numbers, we focus on how their remainders change** — for example, going from a number that leaves remainder `1` to one that **leaves** remainder `2`, and so on. To track **this efficiently**, we use a **2D** table `dp[prev_rem][curr_rem]`, which stores the length of the **longest subsequence that ends with a number having** `curr_rem` and was **previously a number** with `prev_rem`. For each number in the array, we **update this table by checking how it can extend previous sequences**. Over time, this table keeps growing the possible transitions, and at the end, **we simply return the largest sequence length we found**. This avoids checking all **subsequences and gives us an efficient way to build the longest valid one based on** `remainder` patterns.

**📜🔢 Approach**

`Step 1` **Understand the Problem**

- Find the **longest subsequence** where the **numbers follow** a **pattern** based on `remainder % k`.
- if `k = 3`
    - remainders can be
        - `0`
        - `1`
        - `2`.

`Step 2` **Create a 2D DP Table**

- Define a table `dp[k][k]`.
- `dp[prev_rem][curr_rem]` holds the length of the **longest subsequence** where:
  - The **second-to-last number had** `remainder` `prev_rem`
  - The last number had `remainder` `curr_rem`

`Step 3` **Loop Through the Input `code`Array**

- For each number `num` in `nums`:
  - Compute its remainder: `current_rem = num % k`

`Step 4` **Try to Extend Previous Sequences**

- For each possible `prev_rem` from `0` to `k - 1`:
  - Update the DP table:
    - `dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1`
  - If there was a chain ending in `(current_rem → prev_rem)`
  - We can now extend it to `(prev_rem → current_rem)`.

`Step 5` **Track the Maximum Length**

- After updating `dp[prev_rem][current_rem]`
- update the **result**:
  - `maxLength = max(maxLength, dp[prev_rem][current_rem])`

`Step 6` **Return the Final Answer**

- After processing all **numbers**, return `maxLength`.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

**Idea yeh hai ki humein array** mein **longest subsequence** dhoondhni hai jahan pe numbers ka `remainder` jab unhe `k` se **divide kiya jaye** ek **consistent pattern** follow kare. Hum actual numbers ko yaad rakhne ki jagah, sirf unke **remainders ke changes** pe dhyan dete hain — jaise agar ek number ka remainder `1` hai aur agla number ka remainder `2`, toh hum is transition ko track karte hain.Isko efficiently track karne ke liye, hum ek **2D table** use karte hain: `dp[prev_rem][curr_rem]`. Ye table batata hai ki ab tak ka **longest subsequence** kitna hai jo aise end hota hai jisme last number ka `remainder` `curr_rem` hai, aur usse pehle wale ka `prev_rem`. Har number ke liye, hum check karte hain ki kya wo kisi purani sequence ko **extend kar sakta hai**. Agar haan, toh hum `dp` **table ko accordingly update kar dete hain. Time ke sath-sath ye table** saare possible remainder transitions ko grow karta hai.Last mein, hum **sabse bada sequence length** return karte hain jo humne `dp` table mein build kiya. **Is tareeke se hum saari subsequences check kiye bina hi ek efficient solution nikaalte hain**, jo ki `remainder` pattern pe based hota hai.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Understand the Problem**

- Humein **longest subsequence** dhoondhni hai jisme **numbers** ek specific **pattern follow karein** based on `remainder % k`.
- Agar `k = 3` ho,
    - toh possible remainders honge:
        - `0`
        - `1`
        - `2`

`Step 2` **Create a 2D DP Table**

- Ek 2D table banayein `dp[k][k]`
- `dp[prev_rem][curr_rem]` store karta hai us **longest subsequence ka length**, jisme:
  - **Second-last number ka** `remainder` tha `prev_rem`
  - Aur **last number ka** `remainder` hai `curr_rem`

`Step 3` **Loop Through the Input `code`Array**

- Har number `num` ke liye `nums` array mein:
  - Uska remainder nikaalein: `current_rem = num % k`

`Step 4` **Try to Extend Previous Sequences**

- Har possible `prev_rem` ke liye, `0` se leke `k - 1` tak:
  - DP table update karein:
    - `dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1`
  - Agar koi pehle se chain exist karti ho `current_rem → prev_rem` ke form mein,
  - Toh chain ko extend karke `prev_rem → current_rem` bana sakte hain

`Step 5` **Track the Maximum Length**

- Jab bhi `dp[prev_rem][current_rem]` update ho,
- Tabhi current **maximum length** ko bhi update karein:
  - `maxLength = max(maxLength, dp[prev_rem][current_rem])`

`Step 6` **Return the Final Answer**

- Saare **numbers process karne** ke baad,
- Final answer return karo: `maxLength`

**⏳📊 Complexity**

- **Time Complexity** : $$O(N * K)$$
- **Space Complexity** : $$O(1)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/solutions/6968937/)_

```java
import java.util.*;

public class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2 
{
    public int maximumLength(int[] nums, int k) 
    {
        // Step 1: Prepare a 2D DP table to track remainder transitions
        int[][] dp = new int[k][k]; // dp[prev_rem][curr_rem]
        int maxLength = 0;

        // Step 2: Loop through each number in the array
        for (int num : nums) 
        {
            int current_rem = num % k;

            // Step 3: Try to extend previous sequences
            for (int prev_rem = 0; prev_rem < k; prev_rem++) 
            {
                // Step 4: Update DP table to build longer valid subsequence
                dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1;

                // Step 5: Keep track of the maximum length found
                if (dp[prev_rem][current_rem] > maxLength) 
                {
                    maxLength = dp[prev_rem][current_rem];
                }
            }
        }

        // Step 6: Return the final result
        return maxLength;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3.java`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3.java)

#### 📝 Explanation

---
----

**Intuition**

The problem aims to find the **maximum length of a subsequence** such that the **sum of any two adjacent elements is divisible by `k`**. A direct approach using recursion or brute force would be inefficient for large arrays, so we look for an optimized solution using **dynamic programming** and **modulo arithmetic** properties.

**Approach (1)**

1. **Modulo Observation**:
   For two numbers `a` and `b` to satisfy `(a + b) % k == 0`, the condition becomes:

   This implies that:

2. **Dynamic Programming**:

   * We try all possible `targetMod` values from `0` to `k - 1`. This represents the target modulo that adjacent pair sums should satisfy.
   * For each number, we calculate its modulo with `k` and determine the **complement** (i.e., the required other modulo that would result in `(a + b) % k == targetMod`).
   * `remainderDP[numMod]` stores the length of the best subsequence ending with a number having that modulo.
   * We update `remainderDP[numMod] = remainderDP[requiredMod] + 1`, indicating that we can extend a sequence ending with the requiredMod by adding the current number.

3. **Result**:

   * After processing all numbers and all `targetMod` values, we track the maximum subsequence length found.

**Complexity**

* **Time Complexity**:

  O(k * n)

  We iterate over all `k` possible target mod values, and for each, we loop through all `n` numbers in the array.

* **Space Complexity**:

  O(k)

  The DP array `remainderDP` uses space proportional to `k`.

**Approach (2) Using LIS techinique**

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/solutions/6969437/)_

```java
import java.util.*;

public class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3 {
    public int maximumLength(int[] nums, int k) {
        int maxLength = 2;

        for (int targetMod = 0; targetMod < k; targetMod++) {
            int[] remainderDP = new int[k];

            for (int num : nums) {
                int numMod = num % k;
                int requiredMod = (targetMod - numMod + k) % k;
                remainderDP[numMod] = remainderDP[requiredMod] + 1;
            }

            for (int length : remainderDP) {
                maxLength = Math.max(maxLength, length);
            }
        }

        return maxLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3202_find_the_maximum_length_of_valid_subsequence_ii/java/Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1Test.java)
- [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3202_find_the_maximum_length_of_valid_subsequence_ii/java/Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2Test.java)
- [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3202_find_the_maximum_length_of_valid_subsequence_ii/java/Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
