<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #686 — Repeated String Match

### *Strings · String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#686** | 🟡 Medium | String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm | [`Solution0686_RepeatedStringMatch_Approach1.java`](./Solution0686_RepeatedStringMatch_Approach1.java) · [`Solution0686_RepeatedStringMatch_Approach2.java`](./Solution0686_RepeatedStringMatch_Approach2.java) · [`Solution0686_RepeatedStringMatch_Approach3.java`](./Solution0686_RepeatedStringMatch_Approach3.java) | [Open Problem](https://leetcode.com/problems/repeated-string-match/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `a` and `b`​​​​​​​ consisting of lowercase English letters​​​​​​​.

Return the **minimum** number of times you should repeat string `a` so that string `b` is a **substring** of it. If it is **impossible** for `b`​​​​​​ to be a substring of `a` after repeating it, return -1.

**Note:** string `"abc"` repeated 0 times is `""`, repeated 1 time is `"abc"` and repeated 2 times is `"abcabc"`.

A **subarray** is a contiguous sequence of elements within an array. 

**Example 1:**
    
    
    **Input:** a = "abcd", b = "cdabcdab"
    **Output:** 3
    **Explanation:** We return 3 because by repeating a three times "ab**cdabcdab** cd", b is a substring of it.
    

**Example 2:**
    
    
    **Input:** a = "a", b = "aa"
    **Output:** 2
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^4`
  * `a` and `b` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0686_RepeatedStringMatch_Approach1.java`](./Solution0686_RepeatedStringMatch_Approach1.java)

```java
import java.util.*;

public class Solution0686_RepeatedStringMatch_Approach1 {
    public int repeatedStringMatch(String A, String B) {
        int q = 1;
        StringBuilder S = new StringBuilder(A);
        for (; S.length() < B.length(); q++) S.append(A);
        if (S.indexOf(B) >= 0) return q;
        if (S.append(A).indexOf(B) >= 0) return q+1;
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0686_RepeatedStringMatch_Approach2.java`](./Solution0686_RepeatedStringMatch_Approach2.java)

```java
import java.util.*;

import java.math.BigInteger;

public class Solution0686_RepeatedStringMatch_Approach2 {
    public boolean check(int index, String A, String B) {
        for (int i = 0; i < B.length(); i++) {
            if (A.charAt((i + index) % A.length()) != B.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    public int repeatedStringMatch(String A, String B) {
        int q = (B.length() - 1) / A.length() + 1;
        int p = 113, MOD = 1_000_000_007;
        int pInv = BigInteger.valueOf(p).modInverse(BigInteger.valueOf(MOD)).intValue();

        long bHash = 0, power = 1;
        for (int i = 0; i < B.length(); i++) {
            bHash += power * B.codePointAt(i);
            bHash %= MOD;
            power = (power * p) % MOD;
        }

        long aHash = 0; power = 1;
        for (int i = 0; i < B.length(); i++) {
            aHash += power * A.codePointAt(i % A.length());
            aHash %= MOD;
            power = (power * p) % MOD;
        }

        if (aHash == bHash && check(0, A, B)) return q;
        power = (power * pInv) % MOD;

        for (int i = B.length(); i < (q + 1) * A.length(); i++) {
            aHash -= A.codePointAt((i - B.length()) % A.length());
            aHash *= pInv;
            aHash += power * A.codePointAt(i % A.length());
            aHash %= MOD;
            if (aHash == bHash && check(i - B.length() + 1, A, B)) {
                return i < q * A.length() ? q : q + 1;
            }
        }
        return -1;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0686_RepeatedStringMatch_Approach3.java`](./Solution0686_RepeatedStringMatch_Approach3.java)

#### 📝 Explanation

----
**Intuition**

The problem requires determining how many times `a` should be repeated to contain `b` as a substring. If it's impossible, return `-1`.

**Key Observations**

- The minimum number of times `a` must be repeated is **at least `ceil(b.length / a.length)`**, since `b` needs at least that much space.
- In some cases, **one more repetition** might be necessary to fully cover `b`.
- If `b` is not a substring even after a few more repetitions, then it's impossible.

---

**Approach**

1. **Start with `a` and keep appending itself**
   - Initially, `repeatA = a` and `count = 1`.
   - If `repeatA` already contains `b`, return `count`.
2. **Keep repeating `a`**
   - Repeat `a` until its length is at least `b.length`.
   - If `b` is found in `repeatA`, return the count of repetitions.
   - Otherwise, repeat one more time (as `b` might be spanning across two repetitions of `a`).
3. **If `b` is still not a substring, return `-1`**

---

**Complexity Analysis**

- **Time Complexity:**
  - **O(N * M)** in the worst case, where `N` is the length of `a` and `M` is the length of `b`.
  - Checking substring containment (`contains`) takes **O(N * M)** in the worst case (e.g., in cases where `b` is almost fully contained in `a` but missing the last character).
- **Space Complexity:**
  - **O(N + M)** since we store a repeated version of `a` in memory.

---

---

**Summary**

| Language  | Time Complexity | Space Complexity |
|-----------|----------------|----------------|
| **Dart**  | **O(N * M)** | **O(N + M)** |
| **Java**  | **O(N * M)** | **O(N + M)** |
| **Python** | **O(N * M)** | **O(N + M)** |
| **C++**   | **O(N * M)** | **O(N + M)** |
| **JavaScript** | **O(N * M)** | **O(N + M)** |

---

**Final Thoughts**

- This solution works well within reasonable constraints but has a worst-case complexity of **O(N * M)**.
- If `b` is **not contained** even after `ceil(b.length / a.length) + 1` repetitions, then it's **impossible** to form `b`.
- **Alternative Optimization**: Using **Rabin-Karp** or **KMP (Knuth-Morris-Pratt) algorithm** for substring search could optimize checking `contains()` to **O(N + M)**. 🚀

---

Using the **KMP (Knuth-Morris-Pratt) algorithm** will optimize substring searching from **O(NM)** to **O(N + M)**, making it more efficient for large cases. Instead of repeatedly checking `contains()`, we leverage **KMP pattern matching**.

---

**Optimized KMP Approach**

- Instead of using `contains()`, we apply **KMP pattern matching** to efficiently search `b` in `repeatedA`.
- The **longest prefix-suffix (LPS) array** helps us avoid redundant comparisons.
- We concatenate `a` multiple times to ensure `b` can fit within it.

---

**KMP Implementation**

---

**Time Complexity Analysis**

1. **Constructing `repeatedA`**
   - Worst case requires repeating `a` up to **O(b.length / a.length + 2)** times.
   - This results in **O(N + M)** total string construction time.

2. **KMP Substring Search**
   - Preprocessing `b` takes **O(M)**.
   - Searching `b` in `repeatedA` takes **O(N)** in the worst case.

3. **Overall Complexity:**
   - **O(N + M)**, which is much faster than the naive **O(NM)** approach.

---

This implementation ensures **optimal substring matching** using **KMP**, making it highly efficient for larger cases. 🚀

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/repeated-string-match/solutions/6433773/)_

```java
import java.util.*;

public class Solution0686_RepeatedStringMatch_Approach3 {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder repeatA = new StringBuilder(a);
        int count = 1;

        while (repeatA.length() < b.length()) {
            repeatA.append(a);
            count++;
            if (repeatA.toString().contains(b)) return count;
        }

        // Check with one more repetition
        repeatA.append(a);
        count++;
        if (repeatA.toString().contains(b)) return count;

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0686_RepeatedStringMatch_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0686_repeated_string_match/java/Solution0686_RepeatedStringMatch_Approach1Test.java)
- [`Solution0686_RepeatedStringMatch_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0686_repeated_string_match/java/Solution0686_RepeatedStringMatch_Approach2Test.java)
- [`Solution0686_RepeatedStringMatch_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0686_repeated_string_match/java/Solution0686_RepeatedStringMatch_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
