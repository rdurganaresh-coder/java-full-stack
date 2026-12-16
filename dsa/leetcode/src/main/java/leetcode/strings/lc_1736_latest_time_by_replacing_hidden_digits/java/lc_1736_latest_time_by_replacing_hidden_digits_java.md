<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1736 — Latest Time by Replacing Hidden Digits

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1736** | 🟢 Easy | String, Greedy | [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach1.java`](./Solution1736_LatestTimeByReplacingHiddenDigits_Approach1.java) · [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach2.java`](./Solution1736_LatestTimeByReplacingHiddenDigits_Approach2.java) | [Open Problem](https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `time` in the form of ` hh:mm`, where some of the digits in the string are hidden (represented by `?`).

The valid times are those inclusively between `00:00` and `23:59`.

Return _the latest valid time you can get from_ `time` _by replacing the hidden_ _digits_.

**Example 1:**
    
    
    **Input:** time = "2?:?0"
    **Output:** "23:50"
    **Explanation:** The latest hour beginning with the digit '2' is 23 and the latest minute ending with the digit '0' is 50.
    

**Example 2:**
    
    
    **Input:** time = "0?:3?"
    **Output:** "09:39"
    

**Example 3:**
    
    
    **Input:** time = "1?:22"
    **Output:** "19:22"
    

**Constraints:**

  * `time` is in the format `hh:mm`.
  * It is guaranteed that you can produce a valid time from the given string.

---

## ☕ Java Solutions

### 💡 Approach 1: Optimal Solution in Python, Java, C# (Beats 100%) — [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach1.java`](./Solution1736_LatestTimeByReplacingHiddenDigits_Approach1.java)

#### 📝 Explanation

It's just labyrinth of `if-else` statements

**Complexity**

- Time complexity: $O(1)$ there's always 5 characters including ":" in `time`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/solutions/7234949/)_

```java
import java.util.*;

public class Solution1736_LatestTimeByReplacingHiddenDigits_Approach1 {
    public String maximumTime(String time) {
        StringBuilder result = new StringBuilder();

        // First digit
        if (time.charAt(0) == '?') {
            if (time.charAt(1) >= '4' && time.charAt(1) <= '9') {
                result.append('1');
            } else {
                result.append('2');
            }
        } else {
            result.append(time.charAt(0));
        }

        // Second digit
        if (time.charAt(1) == '?') {
            if (result.charAt(0) == '2') {
                result.append('3');
            } else {
                result.append('9');
            }
        } else {
            result.append(time.charAt(1));
        }

        result.append(':');

        // Third digit
        if (time.charAt(3) == '?') {
            result.append('5');
        } else {
            result.append(time.charAt(3));
        }

        // Fourth digit
        if (time.charAt(4) == '?') {
            result.append('9');
        } else {
            result.append(time.charAt(4));
        }

        return result.toString();
    }
}
```

### 💡 Approach 2: 0MS 🏆 || 100% BEAT ⛳ || 🌟JAVA ☕ — [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach2.java`](./Solution1736_LatestTimeByReplacingHiddenDigits_Approach2.java)

```java
import java.util.*;

public class Solution1736_LatestTimeByReplacingHiddenDigits_Approach2 {
    public String maximumTime(String time) {
        char[] times = time.toCharArray();
        
        if(times[0]=='?')
            times[0]= (times[1]<='3' || times[1]=='?') ? '2' : '1';
        
        if(times[1]=='?')
            times[1]= times[0]=='2' ? '3' : '9';
       
        if(times[3]=='?')
            times[3]='5';
       
        if(times[4]=='?')
            times[4]='9';
            
        return new String(times);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1736_latest_time_by_replacing_hidden_digits/java/Solution1736_LatestTimeByReplacingHiddenDigits_Approach1Test.java)
- [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1736_latest_time_by_replacing_hidden_digits/java/Solution1736_LatestTimeByReplacingHiddenDigits_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
