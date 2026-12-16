<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #482 — License Key Formatting

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#482** | 🟢 Easy | String | [`Solution0482_LicenseKeyFormatting_Approach1.java`](./Solution0482_LicenseKeyFormatting_Approach1.java) · [`Solution0482_LicenseKeyFormatting_Approach2.java`](./Solution0482_LicenseKeyFormatting_Approach2.java) · [`Solution0482_LicenseKeyFormatting_Approach3.java`](./Solution0482_LicenseKeyFormatting_Approach3.java) | [Open Problem](https://leetcode.com/problems/license-key-formatting/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a license key represented as a string `s` that consists of only alphanumeric characters and dashes. The string is separated into `n + 1` groups by `n` dashes. You are also given an integer `k`.

We want to reformat the string `s` such that each group contains exactly `k` characters, except for the first group, which could be shorter than `k` but still must contain at least one character. Furthermore, there must be a dash inserted between two groups, and you should convert all lowercase letters to uppercase.

Return _the reformatted license key_.

**Example 1:**
    
    
    **Input:** s = "5F3Z-2e-9-w", k = 4
    **Output:** "5F3Z-2E9W"
    **Explanation:** The string s has been split into two parts, each part has 4 characters.
    Note that the two extra dashes are not needed and can be removed.
    

**Example 2:**
    
    
    **Input:** s = "2-5g-3-J", k = 2
    **Output:** "2-5G-3J"
    **Explanation:** The string s has been split into three parts, each part has 2 characters except the first part as it could be shorter as mentioned above.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of English letters, digits, and dashes `'-'`.
  * `1 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0482_LicenseKeyFormatting_Approach1.java`](./Solution0482_LicenseKeyFormatting_Approach1.java)

```java
import java.util.*;

public class Solution0482_LicenseKeyFormatting_Approach1 {
    public String licenseKeyFormatting(String s, int k) {
        int count = 0;
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) != '-') {
                ans.append(Character.toUpperCase(s.charAt(i)));
                count++;
                if (count == k) {
                    ans.append('-');
                    count = 0;
                }
            }
        }
        // Make sure that the last character is not a dash
        if (ans.length() > 0 && ans.charAt(ans.length()-1) == '-') { 
            ans = new StringBuilder(ans.substring(0, ans.length()-1));
        }
        // Reversing the string
        ans.reverse();
        return ans.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0482_LicenseKeyFormatting_Approach2.java`](./Solution0482_LicenseKeyFormatting_Approach2.java)

```java
import java.util.*;

public class Solution0482_LicenseKeyFormatting_Approach2 {
    public String licenseKeyFormatting(String s, int k) {
        int totalChars = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '-') {
                totalChars++;
            }
        }
        int sizeOfFirstGroup = (totalChars % k);
        if (sizeOfFirstGroup == 0) {
            sizeOfFirstGroup = k;
        }
        StringBuilder ans = new StringBuilder();
        int i = 0;
        int count = 0;
        
        while (i < s.length()) {
            if (count == sizeOfFirstGroup) {
                count = 0;
                break;
            }
            if (s.charAt(i) != '-') {
                count++;
                ans.append(Character.toUpperCase(s.charAt(i)));
            }
            i++;
        }
        /* This case will only appear if the value of k is greater than or equal to the total number 
           of alphanumeric characters in string s */
        if (i >= s.length()) {
            return ans.toString();
        }
        ans.append('-');
        while (i < s.length()) {
            if (s.charAt(i) != '-') {
                /* Whenever the count is equal to k, we put a '-' after each group */
                if (count == k) {
                    ans.append('-');
                    count = 0;
                }
                ans.append(Character.toUpperCase(s.charAt(i)));
                count++;
            }
            i++;
        }
        return ans.toString();
    }
}
```

### 💡 Approach 3: StringBuilder JAVA Solution 🔥🔥 — [`Solution0482_LicenseKeyFormatting_Approach3.java`](./Solution0482_LicenseKeyFormatting_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/license-key-formatting/solutions/7283020/)_

```java
import java.util.*;

public class Solution0482_LicenseKeyFormatting_Approach3 {
    public String licenseKeyFormatting(String s, int k) {
        
        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            
            char ch = s.charAt(i);
            
            if (ch != '-') {
                
                if (sb.length() % (k + 1) == k) {
                    sb.append('-');
                }
                
                sb.append(Character.toUpperCase(ch));
            }
        }

        return sb.reverse().toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0482_LicenseKeyFormatting_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0482_license_key_formatting/java/Solution0482_LicenseKeyFormatting_Approach1Test.java)
- [`Solution0482_LicenseKeyFormatting_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0482_license_key_formatting/java/Solution0482_LicenseKeyFormatting_Approach2Test.java)
- [`Solution0482_LicenseKeyFormatting_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0482_license_key_formatting/java/Solution0482_LicenseKeyFormatting_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
