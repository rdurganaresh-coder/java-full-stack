<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #93 — Restore IP Addresses

### *Backtracking · String, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#93** | 🟡 Medium | String, Backtracking | [`Solution0093_RestoreIpAddresses_Approach1.java`](./Solution0093_RestoreIpAddresses_Approach1.java) · [`Solution0093_RestoreIpAddresses_Approach2.java`](./Solution0093_RestoreIpAddresses_Approach2.java) | [Open Problem](https://leetcode.com/problems/restore-ip-addresses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **valid IP address** consists of exactly four integers separated by single dots. Each integer is between `0` and `255` (**inclusive**) and cannot have leading zeros.

  * For example, `"0.1.2.201"` and `"192.168.1.1"` are **valid** IP addresses, but `"0.011.255.245"`, `"192.168.1.312"` and `"192.168@1.1"` are **invalid** IP addresses.



Given a string `s` containing only digits, return _all possible valid IP addresses that can be formed by inserting dots into_`s`. You are **not** allowed to reorder or remove any digits in `s`. You may return the valid IP addresses in **any** order.

**Example 1:**
    
    
    **Input:** s = "25525511135"
    **Output:** ["255.255.11.135","255.255.111.35"]
    

**Example 2:**
    
    
    **Input:** s = "0000"
    **Output:** ["0.0.0.0"]
    

**Example 3:**
    
    
    **Input:** s = "101023"
    **Output:** ["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `s` consists of digits only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0093_RestoreIpAddresses_Approach1.java`](./Solution0093_RestoreIpAddresses_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

Lets take a very simple scenario where we insert just one dot.
Quick Observation: The length of the string can be 1, 2 or 3 as the range is 0,255.

Once the function has inserted the dot it will verify if the string is valid or not, in the above example 355 is not valid, so we can discard it.

However we have one more invalid case i.e 3.555 The approach we can use here is though we are inserting one dot we will make it to insert 2 dots so that the same function will check the validitity of the second part and remove the last dot from ans.

The same approach goes for 3 dots, at each step add a dot --> generate valid answers and pass it down again.

**Approach**

<!-- Describe your approach to solving the problem. -->
Use an additional input to the function that is index, which says the function where the string starts from, it is as good as forgetting the already dotted part of the string.

Additional Improvement: Check if the string length is greater than 12, than its completely invalid, Similarly if already 2 dots inserted and the remaining string length is 7 its invalid as well.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/restore-ip-addresses/solutions/3079183/)_

```java
import java.util.*;

public class Solution0093_RestoreIpAddresses_Approach1 {
    private boolean valid(String s, int start, int length) {
        return (
            length == 1 ||
            (s.charAt(start) != '0' &&
                (length < 3 ||
                    s.substring(start, start + length).compareTo("255") <= 0))
        );
    }

    private void helper(
        String s,
        int startIndex,
        List<Integer> dots,
        List<String> ans
    ) {
        final int remainingLength = s.length() - startIndex;
        final int remainingNumberOfIntegers = 4 - dots.size();
        if (
            remainingLength > remainingNumberOfIntegers * 3 ||
            remainingLength < remainingNumberOfIntegers
        ) {
            return;
        }
        if (dots.size() == 3) {
            if (valid(s, startIndex, remainingLength)) {
                StringBuilder sb = new StringBuilder();
                int last = 0;
                for (Integer dot : dots) {
                    sb.append(s.substring(last, last + dot));
                    last += dot;
                    sb.append('.');
                }
                sb.append(s.substring(startIndex));
                ans.add(sb.toString());
            }
            return;
        }
        for (
            int curPos = 1;
            curPos <= 3 && curPos <= remainingLength;
            ++curPos
        ) {
            // Append a dot at the current position.
            dots.add(curPos);
            // Try making all combinations with the remaining string.
            if (valid(s, startIndex, curPos)) {
                helper(s, startIndex + curPos, dots, ans);
            }
            // Backtrack, i.e. remove the dot to try placing it at the next position.
            dots.remove(dots.size() - 1);
        }
    }

    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        helper(s, 0, new ArrayList<>(), ans);
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0093_RestoreIpAddresses_Approach2.java`](./Solution0093_RestoreIpAddresses_Approach2.java)

```java
import java.util.*;

public class Solution0093_RestoreIpAddresses_Approach2 {
    private boolean isValid(String s, int start, int length) {
        return (
            length == 1 ||
            (s.charAt(start) != '0' &&
                (length < 3 ||
                    s.substring(start, start + length).compareTo("255") <= 0))
        );
    }

    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        for (
            int len1 = Math.max(1, s.length() - 9);
            len1 <= 3 && len1 <= s.length() - 3;
            ++len1
        ) {
            if (!isValid(s, 0, len1)) {
                continue;
            }

            for (
                int len2 = Math.max(1, s.length() - len1 - 6);
                len2 <= 3 && len2 <= s.length() - len1 - 2;
                ++len2
            ) {
                if (!isValid(s, len1, len2)) {
                    continue;
                }
                for (
                    int len3 = Math.max(1, s.length() - len1 - len2 - 3);
                    len3 <= 3 && len3 <= s.length() - len1 - len2 - 1;
                    ++len3
                ) {
                    if (
                        isValid(s, len1 + len2, len3) &&
                        isValid(
                            s,
                            len1 + len2 + len3,
                            s.length() - len1 - len2 - len3
                        )
                    ) {
                        ans.add(
                            String.join(
                                ".",
                                s.substring(0, len1),
                                s.substring(len1, len1 + len2),
                                s.substring(len1 + len2, len1 + len2 + len3),
                                s.substring(len1 + len2 + len3)
                            )
                        );
                    }
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0093_RestoreIpAddresses_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0093_restore_ip_addresses/java/Solution0093_RestoreIpAddresses_Approach1Test.java)
- [`Solution0093_RestoreIpAddresses_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0093_restore_ip_addresses/java/Solution0093_RestoreIpAddresses_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
