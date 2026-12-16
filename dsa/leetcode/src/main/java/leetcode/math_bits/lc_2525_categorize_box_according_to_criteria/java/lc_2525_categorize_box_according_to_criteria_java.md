<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2525 — Categorize Box According to Criteria

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2525** | 🟢 Easy | Math | [`Solution2525_CategorizeBoxAccordingToCriteria_Approach1.java`](./Solution2525_CategorizeBoxAccordingToCriteria_Approach1.java) · [`Solution2525_CategorizeBoxAccordingToCriteria_Approach2.java`](./Solution2525_CategorizeBoxAccordingToCriteria_Approach2.java) | [Open Problem](https://leetcode.com/problems/categorize-box-according-to-criteria/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given four integers `length`, `width`, `height`, and `mass`, representing the dimensions and mass of a box, respectively, return _a string representing the**category** of the box_.

  * The box is `"Bulky"` if: 
    * **Any** of the dimensions of the box is greater or equal to `10^4`.
    * Or, the **volume** of the box is greater or equal to `10^9`.
  * If the mass of the box is greater or equal to `100`, it is `"Heavy".`
  * If the box is both `"Bulky"` and `"Heavy"`, then its category is `"Both"`.
  * If the box is neither `"Bulky"` nor `"Heavy"`, then its category is `"Neither"`.
  * If the box is `"Bulky"` but not `"Heavy"`, then its category is `"Bulky"`.
  * If the box is `"Heavy"` but not `"Bulky"`, then its category is `"Heavy"`.



**Note** that the volume of the box is the product of its length, width and height.

**Example 1:**
    
    
    **Input:** length = 1000, width = 35, height = 700, mass = 300
    **Output:** "Heavy"
    **Explanation:** 
    None of the dimensions of the box is greater or equal to 10^4. 
    Its volume = 24500000 <= 10^9. So it cannot be categorized as "Bulky".
    However mass >= 100, so the box is "Heavy".
    Since the box is not "Bulky" but "Heavy", we return "Heavy".

**Example 2:**
    
    
    **Input:** length = 200, width = 50, height = 800, mass = 50
    **Output:** "Neither"
    **Explanation:** 
    None of the dimensions of the box is greater or equal to 10^4.
    Its volume = 8 * 10^6 <= 10^9. So it cannot be categorized as "Bulky".
    Its mass is also less than 100, so it cannot be categorized as "Heavy" either. 
    Since its neither of the two above categories, we return "Neither".

**Constraints:**

  * `1 <= length, width, height <= 10^5`
  * `1 <= mass <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 Readable and Intuitive Java Solution — [`Solution2525_CategorizeBoxAccordingToCriteria_Approach1.java`](./Solution2525_CategorizeBoxAccordingToCriteria_Approach1.java)

#### 📝 Explanation

**Intuition & Approach**

The only pitfall is an integer overflow. We need to use `long` and always cast 1 argument of a caluclation to it. For readability we also:
 - Use `static final` values for the magic literals
 - Assign `isBulky` and `isHeavy` for readability

The **volume** is obtained by multiplying `length`, `width` and `height`.

_Explanation source: [original post](https://leetcode.com/problems/categorize-box-according-to-criteria/solutions/8611624/)_

```java
import java.util.*;

public class Solution2525_CategorizeBoxAccordingToCriteria_Approach1 {
    private static final int BULKY_DIMENSION = 10000;
    private static final int BULKY_VOLUME = 1000000000;
    private static final int HEAVY_MASS = 100;

    public String categorizeBox(int length, int width, int height, int mass) {
        long volume = length*width*(long)height;

        boolean isBulky =
            (length >= BULKY_DIMENSION) ||
            (width >= BULKY_DIMENSION) ||
            (height >= BULKY_DIMENSION) ||
            (volume >= BULKY_VOLUME);
        boolean isHeavy = (mass >= HEAVY_MASS);

        if(isBulky && isHeavy) return "Both";
        if(isBulky) return "Bulky";
        if(isHeavy) return "Heavy";
        return "Neither";
    }
}
```

### 💡 Approach 2: 📦✨ Categorize the Box Based on Size & Weight  💡🔍 — [`Solution2525_CategorizeBoxAccordingToCriteria_Approach2.java`](./Solution2525_CategorizeBoxAccordingToCriteria_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Check two things**

- **Bulky**: Any dimension ≥ 10,000 or volume ≥ 1,000,000,000

- **Heavy**: Mass ≥ 100

**Then, determine the final label using those flags.**

---
**🧩 Approach**

<!-- Describe your approach to solving the problem. -->
**1. **Calculate Volume** = `length * width * height`**

**2. **Check "Bulky"**

- Any dimension ≥ 10,000

- Or volume ≥ 1e9

**3. **Check "Heavy"**

- Mass ≥ 100

**4. **Return Category**

- Both flags true → `"Both"`

- Both false → `"Neither"`

- Only Bulky → `"Bulky"`

- Only Heavy → `"Heavy"`

---
**Complexity**

- **Time complexity:** $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- **Space complexity:** $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
---

_Explanation source: [original post](https://leetcode.com/problems/categorize-box-according-to-criteria/solutions/6662933/)_

```java
import java.util.*;

public class Solution2525_CategorizeBoxAccordingToCriteria_Approach2 {
    public String categorizeBox(int length, int width, int height, int mass) {
        boolean Heavy = false, Bulky = false;
        double volume = (double)length * width * height;
        if (mass >= 100)
            Heavy = true;

        if (length >= 10000 || width >= 10000 || height >= 10000 ||
            volume >= 1000000000)
            Bulky = true;

        if (Bulky && Heavy)
            return "Both";
        else if (!Bulky && !Heavy)
            return "Neither";
        else if (Bulky && !Heavy)
            return "Bulky";
        else
            return "Heavy";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2525_CategorizeBoxAccordingToCriteria_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2525_categorize_box_according_to_criteria/java/Solution2525_CategorizeBoxAccordingToCriteria_Approach1Test.java)
- [`Solution2525_CategorizeBoxAccordingToCriteria_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2525_categorize_box_according_to_criteria/java/Solution2525_CategorizeBoxAccordingToCriteria_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
