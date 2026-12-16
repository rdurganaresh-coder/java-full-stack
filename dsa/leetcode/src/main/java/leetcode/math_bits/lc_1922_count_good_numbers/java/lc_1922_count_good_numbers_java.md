<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1922 — Count Good Numbers

### *Bit Manipulation & Math · Math, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1922** | 🟡 Medium | Math, Recursion | [`Solution1922_CountGoodNumbers_Approach1.java`](./Solution1922_CountGoodNumbers_Approach1.java) · [`Solution1922_CountGoodNumbers_Approach2.java`](./Solution1922_CountGoodNumbers_Approach2.java) · [`Solution1922_CountGoodNumbers_Approach3.java`](./Solution1922_CountGoodNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-good-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A digit string is **good** if the digits **(0-indexed)** at **even** indices are **even** and the digits at **odd** indices are **prime** (`2`, `3`, `5`, or `7`).

  * For example, `"2582"` is good because the digits (`2` and `8`) at even positions are even and the digits (`5` and `2`) at odd positions are prime. However, `"3245"` is **not** good because `3` is at an even index but is not even.



Given an integer `n`, return _the**total** number of good digit strings of length _`n`. Since the answer may be large, **return it modulo**`10^9 + 7`.

A **digit string** is a string consisting of digits `0` through `9` that may contain leading zeros.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 5
    **Explanation:** The good numbers of length 1 are "0", "2", "4", "6", "8".
    

**Example 2:**
    
    
    **Input:** n = 4
    **Output:** 400
    

**Example 3:**
    
    
    **Input:** n = 50
    **Output:** 564908303
    

**Constraints:**

  * `1 <= n <= 10^15`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1922_CountGoodNumbers_Approach1.java`](./Solution1922_CountGoodNumbers_Approach1.java)

```java
import java.util.*;

public class Solution1922_CountGoodNumbers_Approach1 {

    long mod = 1000000007;

    public int countGoodNumbers(long n) {
        return (int) ((quickmul(5, (n + 1) / 2) * quickmul(4, n / 2)) % mod);
    }

    // use fast exponentiation to calculate x^y % mod
    public long quickmul(int x, long y) {
        long ret = 1;
        long mul = x;
        while (y > 0) {
            if (y % 2 == 1) {
                ret = (ret * mul) % mod;
            }
            mul = (mul * mul) % mod;
            y /= 2;
        }

        return ret;
    }
}
```

### 💡 Approach 2: 🔥🌀 NARUTO VIDEO 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution1922_CountGoodNumbers_Approach2.java`](./Solution1922_CountGoodNumbers_Approach2.java)

#### 📝 Explanation

>⏳ A lot of time and effort were carefully spent to ensure this solution is clean, detailed, and easy for all to follow! 💡✨
I hope you find it helpful! 🙌😊:
2.📝 Written Solution on LeetCode

---

**📌 Watch Full Solution on YouTube🍥🔥**

**📺 Timestamps:**

---

**📝 Written Solution on LeetCode**

**🍥 A New Hokage Scroll Just Dropped!**

*🌀 "In the Hidden Leaf Village, a new mission awaits... one that tests your mind, not muscle."*

👤 **[Mission Brief Scroll pops open]**

🎯 **Mission:** Count all possible “**Good Numbers**” of length `n`. A “Good Number” is:
- Even digits (0, 2, 4, 6, 8) at **even indices**
- Prime digits (2, 3, 5, 7) at **odd indices**

---

🎤 **[Naruto – (clueless)*]**
“Waittt... what's so ‘good’ about a number anyway? Can I eat it?”

🎤 **[Kakashi – (chill sensei)*]**
“No, Naruto. But if you survive this mission, maybe you’ll understand... and get some ramen too.”

---

**🧠 **Shikamaru's Strategy (a.k.a. Battle Plan)**

⚔️ Chakra Math Intuition

Total Good Numbers of length `n`:

> 🍥 So we raise 5 to the power of `even positions`, and 4 to the power of `odd positions`, then multiply them.

Use **modular exponentiation** since `n` can be up to `10^15`.
All math is done using **fast exponentiation** ⚡ to keep it efficient.
> Fast exponentiation is like using **Naruto’s Rasenshuriken** — it finishes off the operation *really* fast and efficiently 💨

**💡 Think of it like picking ramen toppings**

- 🍜 Even slots → 5 veggies
- 🌶️ Odd slots → 4 spicy add-ons
- Total combos = Multiply them up!

---

**🧠 Fast Exponentiation? Like What?**

Let’s say you’re doing `5^25`...
Don’t multiply 5 twenty-five times! That’s something **Choji** might do while eating chips.

Instead:
- Split power again and again (divide by 2)
- Multiply results recursively
- MOD everything to avoid explosion (literally 😳💣)

---

**🧪 Mini Dry Run of Code Logic for `n = 4`**

**Positions**

**Multiply**

---

> 🎤 **Naruto:** “Whew! That’s easier than learning the Rasengan!” 💨🌀🍜

> 🎤 **Sasuke:** “You still can't do fast exponentiation without help…” 😒🔗🧠

> 🎤 **Shikamaru:** “Troublesome… but it’s efficient. Shadow clone your power with each step.” 🧮🧠💡🌓

---

**🔍 EXAMPLE – SHIKAMARU’S STRATEGY BOARD 🧠🗂️**

| Example | 🎯 Input `n` | 📍 Even Positions | 📍 Odd Positions | 🧮 Calculation (`5^even * 4^odd`) | 🧾 Final Result |
|--------|--------------|------------------|------------------|----------------------------------|------------------|
| 🍼 Case 1 | 1 | Even count = 1 → (index 0)<br>🟢 5 choices (0, 2, 4, 6, 8) | Odd count = 0 | 5¹ × 4⁰ = `5` × `1` | ✅ `5` |
| 🧱 Case 2 | 4 | Index 0, 2 → 2 evens<br>🟢 Each: 5 choices → 5² = 25 | Index 1, 3 → 2 odds<br>🔴 Each: 4 choices → 4² = 16 | 25 × 16 = `400` | ✅ `400` |
| 🦊 Case 3 | 50 | Even count = 25<br>(0, 2, 4, ... 48) | Odd count = 25<br>(1, 3, 5, ... 49) | `5²⁵ × 4²⁵ mod 1e9+7` = **(big chakra math)** | 🌀 `564908303` |

---

**💻 Summoning Code**

📝 *Beginner-friendly*

---

**📋 Time Complexity Table 🍜🤯**

| 🧪 Operation                 | ⏱️ Time     | 😏 Why Though? |
|-----------------------------|------------|----------------|
| 🔢 Counting Good Numbers     | O(log n)   | Because we’re not cavemen doing `base^power` with for-loops 😤. We use **chakra-efficient** 🌀 *fast exponentiation* like a true Uchiha in a time crisis. |
| 🧠 Space Used                | O(1)       | We don't need clones for this one 🧍‍♂️ — just a few variables, one brain, and zero scrolls of memory. Even Naruto can manage this without summoning Gamabunta 🐸. |
| 💥 Multiplying Ways         | O(1)       | Multiplying two numbers isn’t rocket science 🚀. If it were, Naruto would’ve *definitely* messed it up. Thankfully, we just `evenWays * oddWays` and call it a day. |
| 🔄 While Loop (in power fn) | O(log n)   | Because every iteration slices `power` in half like a katana 🔪. Not wasting chakra here — Shikamaru wouldn’t approve. |
| 🌀 Modulo Operation         | O(1)       | Keeping numbers under control with `% MOD` like sealing a tailed beast 🦊 — otherwise, numbers go rogue and blow up the Hidden Leaf. |

> ⚙️ **Why log(n)?**
Each recursive exponentiation call splits `n` into `n/2`, just like using **Shadow Clone Jutsu** to divide work.

> 🍥 “Think of it like this — if Naruto *did* try brute-forcing this, we’d still be waiting while he counts with his fingers and toes.”

---

**🏁**

"You’ve done it. From decoding prime seals to managing even chakra flow... you’ve cracked the Hokage’s scroll."

🎯 **Mission Complete**

**🎤 Kakashi:** “Not bad. You didn’t blow up the village with that modulo… I’m impressed.”
**🎤 Naruto:** “BELIEVE IT!! Now can we go get ramen?”
**🎤 Sakura:** “Only if you remember the difference between even and odd positions this time.”
**🎤 Shikamaru:** “Tch… What a drag. But hey, at least we didn’t brute-force.”

**PLEASE UPVOTE 🌀👍🏻🍜**

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along 🍜, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

_Explanation source: [original post](https://leetcode.com/problems/count-good-numbers/solutions/6644553/)_

```java
import java.util.*;

public class Solution1922_CountGoodNumbers_Approach2 {
    static final int MOD = 1000000007;

    public int countGoodNumbers(long chakraLength) {
        long evenPositions = (chakraLength + 1) / 2; // like left side of scroll
        long oddPositions = chakraLength / 2;        // right side of scroll
        long evenWays = fastPower(5, evenPositions); // 5 even digits
        long oddWays = fastPower(4, oddPositions);   // 4 prime digits

        return (int)((evenWays * oddWays) % MOD);
    }

    // Chakra Power Boost: Fast Exponentiation
    long fastPower(long base, long power) {
        long result = 1;
        base %= MOD;

        while (power > 0) {
            if (power % 2 == 1) {
                result = (result * base) % MOD; // apply current jutsu
            }
            base = (base * base) % MOD; // double chakra burst
            power /= 2; // halve the turns
        }
        return result;
    }
}
```

### 💡 Approach 3: ✅Powerful Math Solution✨| Power Exponentiation| O(log N) | Java | C++ | Python — [`Solution1922_CountGoodNumbers_Approach3.java`](./Solution1922_CountGoodNumbers_Approach3.java)

#### 📝 Explanation

**Upvote if found Useful.**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Simple Combinations
e.g : 10 chairs - 5 people. N.of Arrangements possible are pow(5,10).
Applies same here.
even positions, odd positions and no.of arrangements b/w them.

**Complexity**

- Time complexity:O(log N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-good-numbers/solutions/6644566/)_

```java
import java.util.*;

public class Solution1922_CountGoodNumbers_Approach3 {
    public long helper(long base,long expo,long mod){
        long ans = 1;
        while(expo>0)
        {
            if(expo%2==0)            
            {
                base = (base*base)%mod;
                expo = expo/2;
            }
            else{
                ans = (ans*base)%mod;
                expo-=1;
            }
        }
        return ans;
    }

    public int countGoodNumbers(long n) {
        if(n==1) return 5;
        long even = (n+1)/2;
        long odd = n/2;
        long mod = 1000000007;
        return (int)((helper(5,even,mod)*helper(4,odd,mod))%mod);
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1922_CountGoodNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1922_count_good_numbers/java/Solution1922_CountGoodNumbers_Approach1Test.java)
- [`Solution1922_CountGoodNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1922_count_good_numbers/java/Solution1922_CountGoodNumbers_Approach2Test.java)
- [`Solution1922_CountGoodNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1922_count_good_numbers/java/Solution1922_CountGoodNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
