<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2306 — Naming a Company

### *Bit Manipulation & Math · Array, Hash Table, String, Bit Manipulation, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2306** | 🔴 Hard | Array, Hash Table, String, Bit Manipulation, Enumeration | [`Solution2306_NamingACompany.java`](./Solution2306_NamingACompany.java) | [Open Problem](https://leetcode.com/problems/naming-a-company/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `ideas` that represents a list of names to be used in the process of naming a company. The process of naming a company is as follows:

  1. Choose 2 **distinct** names from `ideas`, call them `idea_A` and `idea_B`.
  2. Swap the first letters of `idea_A` and `idea_B` with each other.
  3. If **both** of the new names are not found in the original `ideas`, then the name `idea_A idea_B` (the **concatenation** of `idea_A` and `idea_B`, separated by a space) is a valid company name.
  4. Otherwise, it is not a valid name.



Return _the number of**distinct** valid names for the company_.

**Example 1:**
    
    
    **Input:** ideas = ["coffee","donuts","time","toffee"]
    **Output:** 6
    **Explanation:** The following selections are valid:
    - ("coffee", "donuts"): The company name created is "doffee conuts".
    - ("donuts", "coffee"): The company name created is "conuts doffee".
    - ("donuts", "time"): The company name created is "tonuts dime".
    - ("donuts", "toffee"): The company name created is "tonuts doffee".
    - ("time", "donuts"): The company name created is "dime tonuts".
    - ("toffee", "donuts"): The company name created is "doffee tonuts".
    Therefore, there are a total of 6 distinct company names.
    
    The following are some examples of invalid selections:
    - ("coffee", "time"): The name "toffee" formed after swapping already exists in the original array.
    - ("time", "toffee"): Both names are still the same after swapping and exist in the original array.
    - ("coffee", "toffee"): Both names formed after swapping already exist in the original array.
    

**Example 2:**
    
    
    **Input:** ideas = ["lack","back"]
    **Output:** 0
    **Explanation:** There are no valid selections. Therefore, 0 is returned.
    

**Constraints:**

  * `2 <= ideas.length <= 5 * 10^4`
  * `1 <= ideas[i].length <= 10`
  * `ideas[i]` consists of lowercase English letters.
  * All the strings in `ideas` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2306_NamingACompany.java`](./Solution2306_NamingACompany.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Any `idea = first letter + postfix string`.
We can group all ideas by their first letter.

If two ideas `ideas[i]` and `ideas[j]` share a common postfix string,
then `ideas[i]` can not pair with any idea starts with `ideas[j][0]`
and  `ideas[j]` can not pair with any idea starts with `ideas[i][0]`.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/naming-a-company/solutions/2141172/)_

```java
import java.util.*;

public class Solution2306_NamingACompany {
    public long distinctNames(String[] ideas) {
        Map<Character, Set<String>> map = new HashMap<>();
        for (String s : ideas) {
            char key = s.charAt(0);
            String val = s.substring(1, s.length());
            Set<String> set = map.getOrDefault(key, new HashSet<>());
            set.add(val);
            map.put(key, set);
        }

        long res = 0;
        for (char key1 : map.keySet()) {
            Set<String> set1 = map.get(key1);
            for (char key2 : map.keySet()) {
                if (key1 == key2) continue;
                Set<String> set2 = map.get(key2);
                int overlap = 0;
                for (String s : set1) {
                    if (set2.contains(s)) overlap++;
                }
                res += (set1.size() - overlap) * (set2.size() - overlap);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2306_NamingACompanyTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2306_naming_a_company/java/Solution2306_NamingACompanyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
