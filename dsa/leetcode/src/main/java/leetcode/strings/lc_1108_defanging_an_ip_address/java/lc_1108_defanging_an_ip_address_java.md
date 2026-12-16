<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1108 — Defanging an IP Address

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1108** | 🟢 Easy | String | [`Solution1108_DefangingAnIpAddress.java`](./Solution1108_DefangingAnIpAddress.java) | [Open Problem](https://leetcode.com/problems/defanging-an-ip-address/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a valid (IPv4) IP `address`, return a defanged version of that IP address.

A _defanged IP address_ replaces every period `"."` with `"[.]"`.

**Example 1:**
    
    
    **Input:** address = "1.1.1.1"
    **Output:** "1[.]1[.]1[.]1"
    

**Example 2:**
    
    
    **Input:** address = "255.100.50.0"
    **Output:** "255[.]100[.]50[.]0"
    

**Constraints:**

  * The given `address` is a valid IPv4 address.

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 6 Major Languages + A little secret — [`Solution1108_DefangingAnIpAddress.java`](./Solution1108_DefangingAnIpAddress.java)

#### 📝 Explanation

**Is this question a joke?**

Idk but feel free to checkout my playlist, sorting problems on Leetcode by their rating [here](https://leetcode.com/problem-list/dk422ra2/). Make sure to save it! (That's the secret)

**Anyways here's the code for 6 major languages**

---
**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/defanging-an-ip-address/solutions/8467048/)_

```java
import java.util.*;

public class Solution1108_DefangingAnIpAddress {
    public String defangIPaddr(String address) {
        return address.replace(".","[.]");
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1108_DefangingAnIpAddressTest.java`](../../../../../../test/java/leetcode/strings/lc_1108_defanging_an_ip_address/java/Solution1108_DefangingAnIpAddressTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
