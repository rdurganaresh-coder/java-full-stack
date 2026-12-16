<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1773 — Count Items Matching a Rule

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1773** | 🟢 Easy | Array, String | [`Solution1773_CountItemsMatchingARule.java`](./Solution1773_CountItemsMatchingARule.java) | [Open Problem](https://leetcode.com/problems/count-items-matching-a-rule/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `items`, where each `items[i] = [type_i, color_i, name_i]` describes the type, color, and name of the `i^th` item. You are also given a rule represented by two strings, `ruleKey` and `ruleValue`.

The `i^th` item is said to match the rule if **one** of the following is true:

  * `ruleKey == "type"` and `ruleValue == type_i`.
  * `ruleKey == "color"` and `ruleValue == color_i`.
  * `ruleKey == "name"` and `ruleValue == name_i`.



Return _the number of items that match the given rule_.

**Example 1:**
    
    
    **Input:** items = [["phone","blue","pixel"],["computer","silver","lenovo"],["phone","gold","iphone"]], ruleKey = "color", ruleValue = "silver"
    **Output:** 1
    **Explanation:** There is only one item matching the given rule, which is ["computer","silver","lenovo"].
    

**Example 2:**
    
    
    **Input:** items = [["phone","blue","pixel"],["computer","silver","phone"],["phone","gold","iphone"]], ruleKey = "type", ruleValue = "phone"
    **Output:** 2
    **Explanation:** There are only two items matching the given rule, which are ["phone","blue","pixel"] and ["phone","gold","iphone"]. Note that the item ["computer","silver","phone"] does not match.

**Constraints:**

  * `1 <= items.length <= 10^4`
  * `1 <= type_i.length, color_i.length, name_i.length, ruleValue.length <= 10`
  * `ruleKey` is equal to either `"type"`, `"color"`, or `"name"`.
  * All strings consist only of lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1773_CountItemsMatchingARule.java`](./Solution1773_CountItemsMatchingARule.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

```
public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int index = -1, count =0;
\t\t//Using switch case identify against which index in the List, ruleValue has to be matched
        switch(ruleKey){
            case "type" : index = 0;
            break;
            case "color" : index = 1;
            break;
            default : index = 2;
        }
        for (List<String> item : items) {
\t\t//Comparing the value at index i with ruleValue & incrementing count
            if (item.get(index).equals(ruleValue))
            count += 1;
            }
        return count;
    }

_Explanation source: [original post](https://leetcode.com/problems/count-items-matching-a-rule/solutions/1443784/)_

```java
import java.util.*;

public class Solution1773_CountItemsMatchingARule {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1773_CountItemsMatchingARuleTest.java`](../../../../../../test/java/leetcode/strings/lc_1773_count_items_matching_a_rule/java/Solution1773_CountItemsMatchingARuleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
