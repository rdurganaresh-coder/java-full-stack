<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2710 — Remove Trailing Zeros From a String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2710** | 🟢 Easy | String | [`Solution2710_RemoveTrailingZerosFromAString_Approach1.java`](./Solution2710_RemoveTrailingZerosFromAString_Approach1.java) · [`Solution2710_RemoveTrailingZerosFromAString_Approach2.java`](./Solution2710_RemoveTrailingZerosFromAString_Approach2.java) · [`Solution2710_RemoveTrailingZerosFromAString_Approach3.java`](./Solution2710_RemoveTrailingZerosFromAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-trailing-zeros-from-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **positive** integer `num` represented as a string, return _the integer_`num` _without trailing zeros as a string_.

**Example 1:**
    
    
    **Input:** num = "51230100"
    **Output:** "512301"
    **Explanation:** Integer "51230100" has 2 trailing zeros, we remove them and return integer "512301".
    

**Example 2:**
    
    
    **Input:** num = "123"
    **Output:** "123"
    **Explanation:** Integer "123" has no trailing zeros, we return integer "123".
    

**Constraints:**

  * `1 <= num.length <= 1000`
  * `num` consists of only digits.
  * `num` doesn't have any leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beats | optimal approach — [`Solution2710_RemoveTrailingZerosFromAString_Approach1.java`](./Solution2710_RemoveTrailingZerosFromAString_Approach1.java)

#### 📝 Explanation

**Intuition**

Trailing zeros are always located at the end of the string.

So instead of scanning the whole string unnecessarily, we can start from the back and skip all '0' characters.

The moment we hit a non-zero digit, we know:
-> everything before it should be kept
-> everything after it (zeros) should be removed

**Approach**

1. Start from the last index of the string.
3. Move backward while the current character is '0'.
3. Stop when:
     - You find a non-zero character, or
     - You reach the beginning of the string.
4. Return the substring from index 0 to i + 1.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/remove-trailing-zeros-from-a-string/solutions/7871362/)_

```java
import java.util.*;

public class Solution2710_RemoveTrailingZerosFromAString_Approach1 {
    public String removeTrailingZeros(String num) {
        int n = num.length();
        int i=n-1;
        while(i>=0)
        {
            if(num.charAt(i)=='0')
            {
                i--;
            }
            else
            {
                break;
            }
        }
        return num.substring(0,i+1);
    }
}
```

### 💡 Approach 2: ✅✨Easy Java Solution | Beats 100% 🚀 — [`Solution2710_RemoveTrailingZerosFromAString_Approach2.java`](./Solution2710_RemoveTrailingZerosFromAString_Approach2.java)

```java
import java.util.*;

public class Solution2710_RemoveTrailingZerosFromAString_Approach2 {
    public String removeTrailingZeros(String num) {
        int i=num.length()-1;
        for(;i>=0;i--)
        {
            if(num.charAt(i)!='0')
            {
                break;
            }
        }
        return num.substring(0,i+1);
    }
}
```

### 💡 Approach 3: Solution in Java and C — [`Solution2710_RemoveTrailingZerosFromAString_Approach3.java`](./Solution2710_RemoveTrailingZerosFromAString_Approach3.java)

```java
import java.util.*;

public class Solution2710_RemoveTrailingZerosFromAString_Approach3 {
    public String removeTrailingZeros(String num) {
        int len = num.length();
        for (int i = len - 1; i >= 0; i--) {
            if (num.charAt(i) != '0') {
                return num.substring(0, i + 1);
            }
        }
        return num;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2710_RemoveTrailingZerosFromAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2710_remove_trailing_zeros_from_a_string/java/Solution2710_RemoveTrailingZerosFromAString_Approach1Test.java)
- [`Solution2710_RemoveTrailingZerosFromAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2710_remove_trailing_zeros_from_a_string/java/Solution2710_RemoveTrailingZerosFromAString_Approach2Test.java)
- [`Solution2710_RemoveTrailingZerosFromAString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2710_remove_trailing_zeros_from_a_string/java/Solution2710_RemoveTrailingZerosFromAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
