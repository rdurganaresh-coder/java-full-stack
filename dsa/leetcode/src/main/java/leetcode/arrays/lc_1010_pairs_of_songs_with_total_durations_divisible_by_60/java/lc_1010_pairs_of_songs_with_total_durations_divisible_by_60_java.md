<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1010 — Pairs of Songs With Total Durations Divisible by 60

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1010** | 🟡 Medium | Array, Hash Table, Counting | [`Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60.java`](./Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60.java) | [Open Problem](https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a list of songs where the `i^th` song has a duration of `time[i]` seconds.

Return _the number of pairs of songs for which their total duration in seconds is divisible by_ `60`. Formally, we want the number of indices `i`, `j` such that `i < j` with `(time[i] + time[j]) % 60 == 0`.

**Example 1:**
    
    
    **Input:** time = [30,20,150,100,40]
    **Output:** 3
    **Explanation:** Three pairs have a total duration divisible by 60:
    (time[0] = 30, time[2] = 150): total duration 180
    (time[1] = 20, time[3] = 100): total duration 120
    (time[1] = 20, time[4] = 40): total duration 60
    

**Example 2:**
    
    
    **Input:** time = [60,60,60]
    **Output:** 3
    **Explanation:** All three pairs have a total duration of 120, which is divisible by 60.
    

**Constraints:**

  * `1 <= time.length <= 6 * 10^4`
  * `1 <= time[i] <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: 1 ms Beats 97.68% || with INDIAN tAdka || [CPP/JAVA/PY]  --code || Pure Intution — [`Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60.java`](./Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The core idea is to simplify the problem using modular arithmetic. The condition `(a + b) % 60 == 0 `is equivalent to` (a % 60 + b % 60) % 60 == 0`. This means we don't need to work with the actual song durations, but only with their remainders when ` divided by 60`.

- This transforms the problem into finding pairs of remainders that sum up to `either 0 or 60`.

- A remainder `r = 0` must be paired with another `r = 0`.

- A non-zero remainder r must be paired with `60 - r`.

Instead of a brute-force check of all pairs which would be O(n²), we can simply count the frequency of each remainder from 0 to 59 and then construct the pairs based on these counts. This is a much more efficient approach.

**Approach**

<!-- Describe your approach to solving the problem. -->
Our strategy is to use a frequency map (an array of size 60) to count occurrences of each remainder. The solution is then built in three main steps:

1. Build Frequency Map:

    - Create an integer array, let's call it remainders, of size 60, initialized to all zeros.

    - Iterate through the input time array. For each song duration t, we calculate t % 60 and increment the count at that index in our remainders array.

    - Count Pairs for Special Cases (Remainders 0 and 30):

2. Remainder 0:
    - Songs with a remainder of 0 can only be paired with other songs with a remainder of 0. If we have n such songs (remainders[0]), the number of unique pairs is n * (n - 1) / 2.

    - Remainder 30: Similarly, songs with a remainder of 30 must pair with each other (30 + 30 = 60). If we have m such songs (remainders[30]), the number of pairs is m * (m - 1) / 2.

3. Count Pairs for Complementary Remainders:

    - We iterate from i = 1 up to 29.

    - For each i, its complement is 60 - i. The number of pairs we can form is the product of their frequencies: remainders[i] * remainders[60 - i].

    - We only loop up to 29 to avoid double-counting. For example, when i = 20, we count pairs of (20, 40). If we were to continue to i = 40, we would incorrectly count the same pairs again as (40, 20).

By summing the counts from these steps, we get the total number of valid pairs.

**Complexity**

- Time complexity: $$O(n)$$ ,We iterate through the input list once to build the frequency map. The subsequent loop for counting pairs runs a constant 29 times. Thus, the overall time complexity is dominated by the initial pass.
<!-- Add your time complexity here, e.g.  -->

- Space complexity:$$O(1)$$ , We use an auxiliary array of a fixed size (60) to store the frequencies. This space does not grow with the size of the input, making it constant.
<!-- Add your space complexity here, e.g. -->

**Indian Tadka ;)**

- Toh bhai, scene simple hai. Humein aise gaano ke jode (pairs) dhundne hain jinka total time 60 se divide ho jaaye.

Main Funda (Intuition):
- Socho, agar (gaana1 + gaana2) 60 se divide hota hai, toh iska matlab (gaana1 % 60 + gaana2 % 60) bhi 60 se ya 0 se divide hoga. Toh humein gaano ki actual length se matlab hi nahi hai, bas unke 60 se divide karne par bache hue remainder se matlab hai.

- Jaise party mein entry ke liye couple chahiye, waise hi yahan har gaane ko ek "partner" gaana chahiye jiske saath milkar uska remainder total 60 ban jaaye.

Approach - Step by Step:

Sabka Hisaab Rakho (Frequency Map):
- Ek 60 size ka array vec bana lo. Yeh hamara "munim" hai. Hum har gaane ke time ko 60 se divide karke uska remainder nikalenge aur vec array mein uss remainder waale index ka count badha denge. vec[20] ka matlab hai kitne gaano ka remainder 20 hai.

Jodi Banao (Counting Pairs):
- Ab jodiyaan banate hain. Teen special case hain:

- Case 1: Jinka remainder 0 hai (Yeh "Perfect" log hain):
    Inka time pehle se hi 60 ka multiple hai (e.g., 60, 120, 180). Inko partner bhi waisa hi chahiye jiska remainder 0 ho. Agar aise n gaane hain, toh total n * (n - 1) / 2 jodiyaan banengi. Yeh combination ka formula hai, jaise n logo mein se kitne handshake ho sakte hain.

- Case 2: Jinka remainder 30 hai (Yeh "Adhe-Adhe" log hain):
Inko bhi apne jaisa hi partner chahiye, kyunki 30 + 30 = 60. Toh inka bhi same hisaab hai. Agar m gaane hain jinka remainder 30 hai, toh m * (m - 1) / 2 jodiyaan banengi.

- Case 3: Baaki sab "Complementary" log:
Agar ek gaane ka remainder i hai (jaise 20), toh usko 60 - i (matlab 40) remainder waala partner chahiye. Toh hum vec[i] mein jitne gaane hain unko vec[60 - i] waale gaano se multiply kar denge. Simple! cnt += vec[i] * vec[60 - i].
Aur haan, hum loop sirf 1 se 29 tak chalayenge. Kyunki i=20 par humne (20, 40) ki jodi ginn li, toh i=40 par (40, 20) ko wapas ginne ki zaroorat nahi, warna double counting ho jaayegi.

Bas, in teeno cases ke counts ko jod do, mil gaya final answer! 😎

_Explanation source: [original post](https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/solutions/7181474/)_

```java
import java.util.*;

public class Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60 {
    public int numPairsDivisibleBy60(int[] time) {
        int[] remainders = new int[60];
        for (int t : time) {
            remainders[t % 60]++;
        }

        long count = 0;

        // Case 1: Songs with remainder 0
        count += (long)remainders[0] * (remainders[0] - 1) / 2;

        // Case 2: Songs with remainder 30
        count += (long)remainders[30] * (remainders[30] - 1) / 2;

        // Case 3: Complementary pairs (i and 60 - i)
        for (int i = 1; i < 30; i++) {
            count += (long)remainders[i] * remainders[60 - i];
        }

        return (int)count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60Test.java`](../../../../../../test/java/leetcode/arrays/lc_1010_pairs_of_songs_with_total_durations_divisible_by_60/java/Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
