<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3448 — Count Substrings Divisible By Last Digit

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3448** | 🔴 Hard | String, Dynamic Programming | [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach1.java`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach1.java) · [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach2.java`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach2.java) · [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach3.java`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-substrings-divisible-by-last-digit/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of digits.

Return the **number** of substrings of `s` **divisible** by their **non-zero** last digit.

**Note** : A substring may contain leading zeros.

**Example 1:**

**Input:** s = "12936"

**Output:** 11

**Explanation:**

Substrings `"29"`, `"129"`, `"293"` and `"2936"` are not divisible by their last digit. There are 15 substrings in total, so the answer is `15 - 4 = 11`.

**Example 2:**

**Input:** s = "5701283"

**Output:** 18

**Explanation:**

Substrings `"01"`, `"12"`, `"701"`, `"012"`, `"128"`, `"5701"`, `"7012"`, `"0128"`, `"57012"`, `"70128"`, `"570128"`, and `"701283"` are all divisible by their last digit. Additionally, all substrings that are just 1 non-zero digit are divisible by themselves. Since there are 6 such digits, the answer is `12 + 6 = 18`.

**Example 3:**

**Input:** s = "1010101010"

**Output:** 25

**Explanation:**

Only substrings that end with digit `'1'` are divisible by their last digit. There are 25 such substrings.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of digits only.

---

## ☕ Java Solutions

### 💡 Approach 1: O (n) | 2 Pass Solution | Prefix Sum | Modulo | Mathematical — [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach1.java`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach1.java)

#### 📝 Explanation

**Intuition**

- **Key Observation:**
  For a substring ending with a nonzero digit **d**, we must check if the number (formed by the substring) is divisible by **d**. The divisibility rule varies with **d**:
  - **1, 2, 5:**
    - Every substring ending with these digits is valid!
    - 👉 **Add all possible starting positions:** count = **(j + 1)**.
  - **4:**
    - A number is divisible by 4 if its **last two digits** form a number divisible by 4.
  - **8:**
    - Divisibility by 8 depends on the **last two or three digits**.
  - **3, 6, 9:**
    - Since **10 ≡ 1 (mod 3)** (and mod 9), divisibility depends on the sum of digits.
    - 👉 We precompute prefix remainders modulo 3 (or 9) and count matching remainders.
  - **7:**
    - Because **10 ≡ 3 (mod 7)** and 3 has a **cycle of 6 modulo 7**, we precompute prefix remainders modulo 7.
    - 👉 We maintain a 2D frequency table based on **index mod 6** to adjust for the power-of-10 effect.

- **What to Count:**
  For each ending index **j**, count the number of starting positions **i** such that the substring **s[i…j]** is divisible by its last digit **d** (if **d ≠ 0**).

---

**Example**

Consider **s = "5701283"**
*(Digit emojis are used for fun: 5️⃣, 7️⃣, 0️⃣, 1️⃣, 2️⃣, 8️⃣, 3️⃣)*

| **Index (j)** | **Digit (d)** | **Rule Applied**                                     | **Contribution**          |
|:-------------:|:-------------:|------------------------------------------------------|---------------------------|
| 0             | 5️⃣           | **d = 5:** Always valid → **(0 + 1 = 1)**            | **1**                   |
| 1             | 7️⃣           | **d = 7:** Use prefix mod7 with cycle adjustment     | (Depends on frequency)    |
| 2             | 0️⃣           | **d = 0:** Skip                                      | **0**                     |
| 3             | 1️⃣           | **d = 1:** Always valid → **(3 + 1 = 4)**            | **4**                   |
| 4             | 2️⃣           | **d = 2:** Always valid → **(4 + 1 = 5)**            | **5**                   |
| 5             | 8️⃣           | **d = 8:** Check last 2–3 digits (e.g. "128")         | (E.g. 5 substrings)       |
| 6             | 3️⃣           | **d = 3:** Use prefix mod3 frequency                 | (E.g. 2 substrings)       |
| **Total**     |               |                                                      | **18 Valid Substrings** ✅ |

---

**Approach**

- **Precompute Prefix Remainders:**
  - **P3:** Remainders modulo 3
  - **P7:** Remainders modulo 7
  - **P9:** Remainders modulo 9

- **Frequency Counting:**
  - For **mod 3** and **mod 9**, use simple 1D arrays.
  - For **mod 7**, use a 2D array indexed by **(index % 6)** to handle the cycle from **10^m mod 7**.
  - **inv7:** Precomputed inverses to adjust the effect of the power-of-10.

- **Iterate over each ending index (j):**
  - **Skip** if the digit is **0**.
  - Apply the rule based on **d** and update the answer accordingly.
  - **Update** the frequency arrays with the current prefix remainder.

---

**Complexity**

- **Time Complexity:** O(n)
  - We iterate through the string once.
- **Space Complexity:** O(n)
  - For the prefix arrays and frequency arrays.

---

---

**Happy coding! 🎉**

---

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-divisible-by-last-digit/solutions/6396113/)_

```java
import java.util.*;

public class Solution3448_CountSubstringsDivisibleByLastDigit_Approach1 {
    public long countSubstrings(String s) {
        int n = s.length();
        long ans = 0;
        int[] P3 = new int[n], P7 = new int[n], P9 = new int[n];
        P3[0] = (s.charAt(0) - '0') % 3;
        P7[0] = (s.charAt(0) - '0') % 7;
        P9[0] = (s.charAt(0) - '0') % 9;
        for (int i = 1; i < n; i++) {
            int dig = s.charAt(i) - '0';
            P3[i] = (P3[i - 1] * 10 + dig) % 3;
            P7[i] = (P7[i - 1] * 10 + dig) % 7;
            P9[i] = (P9[i - 1] * 10 + dig) % 9;
        }
        long[] freq3 = new long[3], freq9 = new long[9];
        long[][] freq7 = new long[6][7];
        int[] inv7 = {1, 5, 4, 6, 2, 3};
        for (int j = 0; j < n; j++) {
            int d = s.charAt(j) - '0';
            if (d == 0) {
                // Skip 0 as last digit
            } else if (d == 1 || d == 2 || d == 5)
                ans += (j + 1);
            else if (d == 4) {
                if (j == 0) ans += 1;
                else {
                    int num = (s.charAt(j - 1) - '0') * 10 + d;
                    ans += (num % 4 == 0 ? (j + 1) : 1);
                }
            } else if (d == 8) {
                if (j == 0) ans += 1;
                else if (j == 1) {
                    int num = (s.charAt(0) - '0') * 10 + 8;
                    ans += (num % 8 == 0 ? 2 : 1);
                } else {
                    int num3 = (s.charAt(j - 2) - '0') * 100 + (s.charAt(j - 1) - '0') * 10 + 8;
                    int num2 = (s.charAt(j - 1) - '0') * 10 + 8;
                    ans += ((num3 % 8 == 0 ? (j - 1) : 0) + (num2 % 8 == 0 ? 1 : 0) + 1);
                }
            } else if (d == 3 || d == 6)
                ans += (P3[j] == 0 ? 1L : 0L) + freq3[P3[j]];
            else if (d == 7) {
                ans += (P7[j] == 0 ? 1L : 0L);
                for (int m = 0; m < 6; m++) {
                    int idx = ((j % 6) - m + 6) % 6;
                    int req = (P7[j] * inv7[m]) % 7;
                    ans += freq7[idx][req];
                }
            } else if (d == 9)
                ans += (P9[j] == 0 ? 1L : 0L) + freq9[P9[j]];
            freq3[P3[j]]++;
            freq7[j % 6][P7[j]]++;
            freq9[P9[j]]++;
        }
        return ans;
    }
}
```

### 💡 Approach 2: [Java/C++/Python] DP, Space O(1) — [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach2.java`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach2.java)

#### 📝 Explanation

----------------------------------------------

**Explanation**

`dp[i][m][r]` means the count of substrings:
- ending at `s[i]`
- module by `m`
- with remainder `r`

`dp[i][m][r] += dp[i - 1][m][(r * 10 + s[i]) % m]`
where `m = 1,2,..,9` and `r = 0,1,2,..,r-1`

**Complexity**

Time `O(100n)`
Space `O(100)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-divisible-by-last-digit/solutions/6401144/)_

```java
import java.util.*;

public class Solution3448_CountSubstringsDivisibleByLastDigit_Approach2 {
    public long countSubstrings(String s) {
            int[][] dp = new int[10][10];
            long res = 0;
            for (int i = 0; i < s.length(); ++i) {
                int d = s.charAt(i) - '0';
                for (int m = 1; m < 10; m++) {
                    int[] c = new int[m];
                    c[d % m]++;
                    for (int r = 0; r < m; r++) {
                        c[(r * 10 + d) % m] += dp[m][r];
                    }
                    dp[m] = c;
                }
                res += dp[d][0];
            }
            return res;
        }
}
```

### 💡 Approach 3: Prefix count substring(0,i) with same modulo — [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach3.java`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach3.java)

#### 📝 Explanation

**Intuition**

The task involves looping through all characters of a string s, calculating the modulo of each number (from 1 to 9), and for each position i, counting how many substrings (0, j) with j < i have the same modulo, adjusted by multiplying it with 10^(i-j) modulo a specified digit. The goal is to find all substrings j..i that are divisible by the given digit.

**Approach**

- Initiate numMod[10][10], where numMod[i][j] is number subtring devide i modulo j
- Every position i, we plus each number modulo * 10 and + lastDigit a, modulo it to all digit j from 1 -> 9.
- We plus numMod[j][a % j] += 1 sothat substring (i, i + 1) will be add
- ans will be plus to numMod[a][0] means number of substring end at i, and have modulo to a (lastDigit). we don't need to handle a = 0 because, numMod[0][0] = 0

**Complexity**

- Time complexity: O(n*100)

- Space complexity: O(100)

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-divisible-by-last-digit/solutions/6396898/)_

```java
import java.util.*;

public class Solution3448_CountSubstringsDivisibleByLastDigit_Approach3 {
    public long countSubstrings(String s) {
        long ans = 0;
        int n = s.length();
        int[][] numMod = new int[10][10];
        int lastNum = 0;
        for (int i = 0; i < n; i++) {
            int a = (int) (s.charAt(i) - '0');
            for (int j = 1; j < 10; j++) {
                int[] newM = new int[10];
                for (int x = 0; x < j; x++) {
                    int newMod = (x * 10 + a) % j;
                    newM[newMod] += numMod[j][x];
                }
                numMod[j] = newM;
                numMod[j][a % j] += 1;
            }
            ans += (long) numMod[a][0];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3448_count_substrings_divisible_by_last_digit/java/Solution3448_CountSubstringsDivisibleByLastDigit_Approach1Test.java)
- [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3448_count_substrings_divisible_by_last_digit/java/Solution3448_CountSubstringsDivisibleByLastDigit_Approach2Test.java)
- [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3448_count_substrings_divisible_by_last_digit/java/Solution3448_CountSubstringsDivisibleByLastDigit_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
