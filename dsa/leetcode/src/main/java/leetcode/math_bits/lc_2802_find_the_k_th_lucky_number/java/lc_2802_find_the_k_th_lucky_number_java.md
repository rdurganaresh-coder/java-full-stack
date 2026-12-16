<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2802 — Find The K-th Lucky Number

### *Bit Manipulation & Math · Math, String, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2802** | 🟡 Medium | Math, String, Bit Manipulation | [`Solution2802_FindTheKThLuckyNumber_Approach1.java`](./Solution2802_FindTheKThLuckyNumber_Approach1.java) · [`Solution2802_FindTheKThLuckyNumber_Approach2.java`](./Solution2802_FindTheKThLuckyNumber_Approach2.java) · [`Solution2802_FindTheKThLuckyNumber_Approach3.java`](./Solution2802_FindTheKThLuckyNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-k-th-lucky-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/find-the-k-th-lucky-number/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2802_FindTheKThLuckyNumber_Approach1.java`](./Solution2802_FindTheKThLuckyNumber_Approach1.java)

```java
import java.util.*;

public class Solution2802_FindTheKThLuckyNumber_Approach1 {

    public String kthLuckyNumber(int k) {
        int c = 0; // The number of digits in the kth lucky number
        int numCount = 0; // The number of lucky numbers with c or fewer digits
        while (numCount < k) {
            c++;
            numCount += Math.pow(2, c);
        }

        // Calculate the number of lucky numbers with c digits before the kth
        // lucky number
        int x = k - 1 - (int) (numCount - Math.pow(2, c));

        // Build result using x by prepending 4 for 0 and 1 for 7
        StringBuilder kthLuckyNum = new StringBuilder();
        for (int i = 0; i < c; i++) {
            char digit;
            if (x % 2 == 1) {
                digit = '7';
            } else {
                digit = '4';
            }
            kthLuckyNum.insert(0, digit);
            x /= 2;
        }

        return kthLuckyNum.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2802_FindTheKThLuckyNumber_Approach2.java`](./Solution2802_FindTheKThLuckyNumber_Approach2.java)

```java
import java.util.*;

public class Solution2802_FindTheKThLuckyNumber_Approach2 {

    public String kthLuckyNumber(int k) {
        // Increment k to account for 1-based indexing
        k = k + 1;

        // For each digit in the binary representation of k except the most significant
        // Prepend 4 to the result if the digit is 0 and 7 otherwise
        StringBuilder kthLuckyNumBuilder = new StringBuilder();
        while (k > 1) {
            kthLuckyNumBuilder.insert(0, ((k & 1) == 1 ? "7" : "4"));
            k >>= 1;
        }
        return kthLuckyNumBuilder.toString();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2802_FindTheKThLuckyNumber_Approach3.java`](./Solution2802_FindTheKThLuckyNumber_Approach3.java)

```java
import java.util.*;

public class Solution2802_FindTheKThLuckyNumber_Approach3 {

    public String kthLuckyNumber(int k) {
        // Increment k to account for 1-based indexing
        k = k + 1;

        // Convert k to a binary string (up to the most significant '1')
        String binaryString = Integer.toBinaryString(k).substring(1);

        char[] kthLuckyNum = binaryString.toCharArray();

        // Replace '0' with '4' and '1' with '7' in the binary string
        for (int i = 0; i < kthLuckyNum.length; i++) {
            kthLuckyNum[i] = (kthLuckyNum[i] == '1') ? '7' : '4';
        }

        return new String(kthLuckyNum);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2802_FindTheKThLuckyNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2802_find_the_k_th_lucky_number/java/Solution2802_FindTheKThLuckyNumber_Approach1Test.java)
- [`Solution2802_FindTheKThLuckyNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2802_find_the_k_th_lucky_number/java/Solution2802_FindTheKThLuckyNumber_Approach2Test.java)
- [`Solution2802_FindTheKThLuckyNumber_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2802_find_the_k_th_lucky_number/java/Solution2802_FindTheKThLuckyNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
