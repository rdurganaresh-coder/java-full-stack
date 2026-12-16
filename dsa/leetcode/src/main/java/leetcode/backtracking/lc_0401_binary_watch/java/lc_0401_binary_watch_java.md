<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #401 — Binary Watch

### *Backtracking · Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#401** | 🟢 Easy | Backtracking, Bit Manipulation | [`Solution0401_BinaryWatch_Approach1.java`](./Solution0401_BinaryWatch_Approach1.java) · [`Solution0401_BinaryWatch_Approach2.java`](./Solution0401_BinaryWatch_Approach2.java) · [`Solution0401_BinaryWatch_Approach3.java`](./Solution0401_BinaryWatch_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-watch/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A binary watch has 4 LEDs on the top to represent the hours (0-11), and 6 LEDs on the bottom to represent the minutes (0-59). Each LED represents a zero or one, with the least significant bit on the right.

  * For example, the below binary watch reads `"4:51"`.



![](./images/lc_0401_binary_watch_img1.jpg)

Given an integer `turnedOn` which represents the number of LEDs that are currently on (ignoring the PM), return _all possible times the watch could represent_. You may return the answer in **any order**.

The hour must not contain a leading zero.

  * For example, `"01:00"` is not valid. It should be `"1:00"`.



The minute must consist of two digits and may contain a leading zero.

  * For example, `"10:2"` is not valid. It should be `"10:02"`.



**Example 1:**
    
    
    **Input:** turnedOn = 1
    **Output:** ["0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"]
    

**Example 2:**
    
    
    **Input:** turnedOn = 9
    **Output:** []
    

**Constraints:**

  * `0 <= turnedOn <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0401_BinaryWatch_Approach1.java`](./Solution0401_BinaryWatch_Approach1.java)

```java
import java.util.*;

public class Solution0401_BinaryWatch_Approach1 {

    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<String>();
        for (int h = 0; h < 12; ++h) {
            for (int m = 0; m < 60; ++m) {
                if (Integer.bitCount(h) + Integer.bitCount(m) == turnedOn) {
                    ans.add(h + ":" + (m < 10 ? "0" : "") + m);
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0401_BinaryWatch_Approach2.java`](./Solution0401_BinaryWatch_Approach2.java)

```java
import java.util.*;

public class Solution0401_BinaryWatch_Approach2 {

    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<String>();
        for (int i = 0; i < 1024; ++i) {
            int h = i >> 6;
            int m = i & 63; // Extract the high 4 bits and low 6 bits using bitwise operations
            if (h < 12 && m < 60 && Integer.bitCount(i) == turnedOn) {
                ans.add(h + ":" + (m < 10 ? "0" : "") + m);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0401_BinaryWatch_Approach3.java`](./Solution0401_BinaryWatch_Approach3.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

Here’s exactly how I solved it:

1. I loop hour from `0 to 11`.
2. I loop minute from `0 to 59`.
3. For each (hour, minute):

   * Count number of set bits in hour.
   * Count number of set bits in minute.
4. If total bits == `turnedOn`, I add this time.
5. Format rules:

   * Hour must NOT have leading zero.
   * Minute must always be 2 digits (use leading zero if needed).

That’s it. Clean and simple.

---

_Explanation source: [original post](https://leetcode.com/problems/binary-watch/solutions/7585352/)_

```java
import java.util.*;

public class Solution0401_BinaryWatch_Approach3 {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> result = new ArrayList<>();
        
        for (int hour = 0; hour < 12; hour++) {
            
            for (int minute = 0; minute < 60; minute++) {
                
                int totalBits = Integer.bitCount(hour) + Integer.bitCount(minute);
                
                if (totalBits == turnedOn) {
                    
                    String time = hour + ":" + 
                                  (minute < 10 ? "0" + minute : minute);
                    
                    result.add(time);
                }
            }
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0401_BinaryWatch_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0401_binary_watch/java/Solution0401_BinaryWatch_Approach1Test.java)
- [`Solution0401_BinaryWatch_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0401_binary_watch/java/Solution0401_BinaryWatch_Approach2Test.java)
- [`Solution0401_BinaryWatch_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0401_binary_watch/java/Solution0401_BinaryWatch_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
