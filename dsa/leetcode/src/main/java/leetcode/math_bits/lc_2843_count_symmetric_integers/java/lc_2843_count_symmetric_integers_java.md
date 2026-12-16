<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2843 — Count Symmetric Integers

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2843** | 🟢 Easy | Math, Enumeration | [`Solution2843_CountSymmetricIntegers_Approach1.java`](./Solution2843_CountSymmetricIntegers_Approach1.java) · [`Solution2843_CountSymmetricIntegers_Approach2.java`](./Solution2843_CountSymmetricIntegers_Approach2.java) · [`Solution2843_CountSymmetricIntegers_Approach3.java`](./Solution2843_CountSymmetricIntegers_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-symmetric-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `low` and `high`.

An integer `x` consisting of `2 * n` digits is **symmetric** if the sum of the first `n` digits of `x` is equal to the sum of the last `n` digits of `x`. Numbers with an odd number of digits are never symmetric.

Return _the**number of symmetric** integers in the range_ `[low, high]`.

**Example 1:**
    
    
    **Input:** low = 1, high = 100
    **Output:** 9
    **Explanation:** There are 9 symmetric integers between 1 and 100: 11, 22, 33, 44, 55, 66, 77, 88, and 99.
    

**Example 2:**
    
    
    **Input:** low = 1200, high = 1230
    **Output:** 4
    **Explanation:** There are 4 symmetric integers between 1200 and 1230: 1203, 1212, 1221, and 1230.
    

**Constraints:**

  * `1 <= low <= high <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2843_CountSymmetricIntegers_Approach1.java`](./Solution2843_CountSymmetricIntegers_Approach1.java)

```java
import java.util.*;

public class Solution2843_CountSymmetricIntegers_Approach1 {

    public int countSymmetricIntegers(int low, int high) {
        int res = 0;
        for (int a = low; a <= high; ++a) {
            if (a < 100 && a % 11 == 0) {
                res++;
            } else if (1000 <= a && a < 10000) {
                int left = a / 1000 + (a % 1000) / 100;
                int right = (a % 100) / 10 + (a % 10);
                if (left == right) {
                    res++;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 🔥🌀 NARUTO VIDEO & SHORTS 🔥🌀: STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution2843_CountSymmetricIntegers_Approach2.java`](./Solution2843_CountSymmetricIntegers_Approach2.java)

#### 📝 Explanation

> VIDEO: Covered problem breakdown, symmetric number rules, example walkthroughs, code logic, dry run, and complexity. 👇🏻

**OR INSHORT 👇🏻 - within 30 sec ⚡ Dattebayo!**

**🍥 Naruto-Style Mission: Count Symmetric Integers (LeetCode 2843)**

**🎯 Mission Scroll 🪶**

👤 **Assigned to:** You, rookie genin of the Hidden Leaf
📜 **Mission Brief by Kakashi-sensei:**
You’re given two numbers:
👶 `low` → starting point
🧓 `high` → ending point

Your task is to **count how many numbers between them are "symmetric."**

**🤔 So... What is a **Symmetric Integer**?**

Imagine a number. For example: **1221**
It has **even digits (4 digits)**.

Now slice it **in the middle**:

👉 Add first part: 1 + 2 = **3**
👉 Add second part: 2 + 1 = **3**
💥 Both parts have **equal sum** → It’s a **symmetric integer** ✅

**❌ Numbers with **odd digits** are **automatically disqualified!**

Why? Because you **can’t divide them evenly into 2 halves.**

Example:
**123 → ❌ Can't split evenly → Not symmetric**
(e.g., `123` — nope, too asymmetrical, even Sasuke wouldn’t balance that chakra)

---

**👀 Let's Visualize with an Example (like a chakra grid)**

👇 Say you're given this mission:

Let’s summon a chakra chart! 🧮

| 🧾 Number | 💡 Split | ☯️ Left Sum | ☯️ Right Sum | ✅ Symmetric? |
|----------|----------|-------------|--------------|----------------|
| 1200     | 12 | 00   | 1+2 = 3     | 0+0 = 0       | ❌ No         |
| 1203     | 12 | 03   | 1+2 = 3     | 0+3 = 3       | ✅ Yes        |
| 1212     | 12 | 12   | 1+2 = 3     | 1+2 = 3       | ✅ Yes        |
| 1221     | 12 | 21   | 1+2 = 3     | 2+1 = 3       | ✅ Yes        |
| 1230     | 12 | 30   | 1+2 = 3     | 3+0 = 3       | ✅ Yes        |

🔚 Mission output: **4 symmetric numbers**

---

**🧠 Shinobi Thoughts That Might Pop Up**

🎒 *Q: “What’s the easiest way to check symmetry?”*
> Use **String Jutsu** → Convert number to string, split in half, sum digits.

🎒 *Q: “Can we just brute-force?”*
> Yes! Even Shikamaru would approve. The range is small (max 10,000), so no chakra burnout.

---

**⚔️ Shikamaru’s Strategy**

🧩 Step-by-step:

1. Loop from `low` to `high`
2. Skip number if it has **odd digits**
   (“Troublesome… not symmetric.”)
3. Split the string in half
4. Sum left & right parts
5. If both are equal ➡️ Count it!

---

**🧪 Let’s Summon Code🍥🔥**

---

**🔍 Chakra-Level Dry Run: `num = 1221`**

1. `str = "1221"`
2. `half = 2`
3. Left = `1 + 2 = 3`
4. Right = `2 + 1 = 3`
5. ✅ Equal chakra balance → count++

---

**📈 Time & Space Complexity (Explained Like Naruto Talks to Konohamaru)**

| Thing | What It Means | Value |
|-------|----------------|--------|
| ⏱️ Time | Looping through each number and checking its chakra balance | `O(n * d)` where n = range size, d = digit count (max 5) |
| 🧠 Space | Just storing counters and string | `O(1)` extra space |

> 🍜 "It’s simple, Konohamaru! We’re just checking each number's symmetry like checking if shadow clones are balanced!" – Naruto

---

**📝 Summary (Sakura’s Report to Kakashi)**

✅ Count numbers between `low` and `high`
✅ Check if they have even digits
✅ Split and compare digit sums
✅ Return how many have balanced chakra

---

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along 🍜, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

**⚡ [30-sec quick grasp -> You're already here! (SHORTS)](https://youtube.com/shorts/UL9Kq7FENgc?si=Z2CURVeObLsedfli)**

**PLEASE UPVOTE 🌀👍🏻**

_Explanation source: [original post](https://leetcode.com/problems/count-symmetric-integers/solutions/6637920/)_

```java
import java.util.*;

public class Solution2843_CountSymmetricIntegers_Approach2 {
    public int countSymmetricIntegers(int low, int high) {
        int count = 0; // 🍥 Shadow Clone counter

        for (int num = low; num <= high; num++) {
            String str = Integer.toString(num); // 🎭 Transform number to string
            int len = str.length();

            // 🔥 Skip if it doesn't have even chakra balance (odd number of digits)
            if (len % 2 != 0) continue;

            int half = len / 2;
            int leftSum = 0;
            int rightSum = 0;

            // ⬅️ Sum of the left half (first n digits)
            for (int i = 0; i < half; i++) {
                leftSum += str.charAt(i) - '0';
            }

            // ➡️ Sum of the right half (last n digits)
            for (int i = half; i < len; i++) {
                rightSum += str.charAt(i) - '0';
            }

            // ☯️ If chakra is balanced, count it
            if (leftSum == rightSum) {
                count++;
            }
        }

        return count; // 🍥 Final mission report
    }
}
```

### 💡 Approach 3: ✅Digit DP / String / Enum | O(n log n) → O(d^3) | Example Walkthrough | C++ | Python | Java — [`Solution2843_CountSymmetricIntegers_Approach3.java`](./Solution2843_CountSymmetricIntegers_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- We need to find the numbers in the range `[low, high]` which when have the **sum of first half of their digits equal to the second half of their digits**.
- Numbers with **odd length** can **never be counted** as symmetric.
- **For Example ->** for a number like `1450` the,
    - **sum of first 2 digits == sum of last 2 digits**
    - that is, (`1 + 4 == 5 + 0`) so we count it as a symmetric number.

---
**<span style="font-size: 35px;">🐢</span> Brute Force → O(n log n)**

- Traverse from `low` to `high` and for each number check whether it is symmetric or not.
- We can check whether it's symmetric or not **by converting them into a string** and then using **accumulate** function to get range sums on the string and check whether the **sum of first half of digits == second half**.
---
**🕰️ Complexity Analysis**

- **⏳ Time Complexity :** $$O(n \ log n)$$.
- **📄 Space Complexity :** $$O(1)$$.
---
**💻 Implementation**

---
**💡 Enumeration → O(high - low)**

- The solution iterates over all numbers between `low` and `high`.
1. **For 2-digit numbers**, it checks if the number is divisible by `11` (as `numbers < 100` which are **divisible by 11** are **symmetric** like 33, 44, etc.).
2. **For 4-digit numbers**, it simply sums the first 2 digits and last 2 digits or the left half and right half of the number.
3. If the **sums of the left half and the right half are equal**, the number is considered symmetric and is counted.
4. Lastly we return our count.
---
**🕰️ Complexity Analysis**

- **⏳ Time Complexity :** $$O(high - low)$$.
- **📄 Space Complexity :** $$O(1)$$.
---
**🛠️ Implementation**

---
**🚀 Digit DP → O(digits)**

- This approach is maybe not the optimal solution here but for a **better question or tougher constraints** upto $$10^9$$ or $10^{18}$, this is **far more efficient and optimal than any other approach**.
---
**⚙️ How do we use Digit DP here?**

- **Digit DP** is a technique for solving problems where we need to **count the numbers that satisfy certain constraints**, such as being less than or equal to a given number.
- Instead of brute-forcing through all the numbers, we **build the numbers digit by digit** while keeping the constraints in mind.
- A very important property of digit dp that we need to keep in mind while working with it is the **tightness**.
- When we are in a **"tight"** situation while building the number, it means that the number we're building must respect the **upper bound** of the number we're comparing it to or the upper limit (`high` or `low - 1` in this problem).
---
**📚 Other Concepts Used**

- Apart from Digit DP we use some other concepts such as →
- **Memoization** is used here to **store the results** in a `dp` array **to avoid recalculating results** for the same subproblems.
- **Backtracking** is used here **calling the function to count symmetrics** at specific positions while building the number.
---
**🔍 How does the code work?**

**1️⃣ Dp Array & Its Parameters →**

- The `dp` array which is used as :

- Let's go over the parameters of this array →
1. `idx` → This stores the current index or digit we're on of the number we're building.
2. `tight` → It stores `0` or `1` whether we're in a `tight` situation currently or not.
3. `hasNonZero` → It stores whether we've encountered a non zero number or not.
4. `isSecondHalf` → To store whether we're in the second half or not.
5. `FirstHalfSum` → Sum of digits in the first half.
6. `diffFromLeft` → Difference of numbers on the last/right half from the first half.
---
**2️⃣ Base Case →**

- This means that if we've reached the end of the number then we need to check whether our conditions satisfy and whether we've built a symmetric number or not.
- The conditions checked here are that →
    - Whether the number **doesn't have leading zeroes**?
    - Whether the **difference in first and second half is 0**?
- Then `return 1 or true` else `return 0 or false`
---
**3️⃣ Building Digit by Digit →**

- For each digit from `0 to maxDigit` →
- We update `hasNonZero`, `isSecondHalf`, `rem`, and `diff`.
- Call `countSymmetricRec` recursively to explore the next digit.
- If a valid non-zero digit is found, and we're not in the second half then the function will try considering the second half again.
---
**4️⃣ Memoization →**

- Before doing any calculations, we check the dp table. If the result is already computed (`dpVal != -1`), it directly returns the value. This is used **for optimisation** to **avoid recomputing subproblems solved in the past**.
---
**5️⃣ Counting Symmetric Numbers →**

- This function calculates how many symmetric numbers exist up to a given number `num` by converting it into a string (`numStr`).
- It uses our `dp` array to map negative values of `rem` and `diff` to non-negative indices.
- In the DP table,
`FirstHalfSum = n` : Helps shift rem values to non-negative.
`diffFromLeft = 9 * n` : Shifts diff values to non-negative.
---
**6️⃣ Symmetric Numbers within Range [Low, High] →**

- This function computes the number of symmetric integers within a given range `[low, high]` by calculating:

---
**🕰️ Complexity Analysis**

- **⏳ Time Complexity :** $$O(d^3)$$ or $$O((log \ n)^3)$$, where `d` is the number of digits in the number being considered.
- **📄 Space Complexity :**  $$O(d^3)$$ or $$O((log \ n)^3)$$.
---
**🚀 How to solve such problems in the future?**

**1. 🛠️ Break the problem**

- If you try solving the problem as a whole it might sound and feel as very tiring and you're tend to make a lot of mistakes. **Try breaking the problem into various subproblems** such by asking yourself questions.
    - What digits can I use?
    - How should I build numbers with respect to the `low` and `high`.
    - Will the brute force approach work?
- Questions like this will help you solve the question in a simpler manner by also minimising mistakes.

**2. 📊 Complexity Analysis**

- **Try going through the given constraints of the question** and the approach in your mind and check whether it will get accepted or not.
- Testing your approach for the given constraints is incredibly important to minimise wrong attempts.

**3. 🔧 Digit DP / DP Parameters**

- Digit DP parameters such as `tight` are incredibly important to be considered with much conciousness after going through the question.
- So carefully select the `tight` or constraints.

**4. ⚡ Think of Optimization**

- Once you have an approach of `digit dp` or something similar you also need to **look on how you can further reduce the time complexity** of your approach.
    - Can I use a hashmap to fetch results in $$O(1)$$?
    - Can I use methods such as memoization to avoid solving the same subproblems again and again?
    - Can I use some kind of greedy here?
- Such questions help you think of a more optimal approach than you're currently on.
---
**🧠 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-symmetric-integers/solutions/6637957/)_

```java
import java.util.*;

public class Solution2843_CountSymmetricIntegers_Approach3 {
    public int countSymmetricIntegers(int low, int high) {
        int count = 0;
        for (int i = low; i <= high; i++) {
            String s = Integer.toString(i);
            if (s.length() % 2 == 0 && 
                sum(s.substring(0, s.length() / 2)) == sum(s.substring(s.length() / 2))) {
                count++;
            }
        }
        return count;
    }
    
    private int sum(String str) {
        int sum = 0;
        for (int i = 0; i < str.length(); i++) {
            sum += str.charAt(i) - '0';  
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2843_CountSymmetricIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2843_count_symmetric_integers/java/Solution2843_CountSymmetricIntegers_Approach1Test.java)
- [`Solution2843_CountSymmetricIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2843_count_symmetric_integers/java/Solution2843_CountSymmetricIntegers_Approach2Test.java)
- [`Solution2843_CountSymmetricIntegers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2843_count_symmetric_integers/java/Solution2843_CountSymmetricIntegers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
