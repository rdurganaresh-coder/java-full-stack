<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3151 — Special Array I

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3151** | 🟢 Easy | Array | [`Solution3151_SpecialArrayI_Approach1.java`](./Solution3151_SpecialArrayI_Approach1.java) · [`Solution3151_SpecialArrayI_Approach2.java`](./Solution3151_SpecialArrayI_Approach2.java) · [`Solution3151_SpecialArrayI_Approach3.java`](./Solution3151_SpecialArrayI_Approach3.java) | [Open Problem](https://leetcode.com/problems/special-array-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An array is considered **special** if the _parity_ of every pair of adjacent elements is different. In other words, one element in each pair **must** be even, and the other **must** be odd.

You are given an array of integers `nums`. Return `true` if `nums` is a **special** array, otherwise, return `false`.

**Example 1:**

**Input:** nums = [1]

**Output:** true

**Explanation:**

There is only one element. So the answer is `true`.

**Example 2:**

**Input:** nums = [2,1,4]

**Output:** true

**Explanation:**

There is only two pairs: `(2,1)` and `(1,4)`, and both of them contain numbers with different parity. So the answer is `true`.

**Example 3:**

**Input:** nums = [4,3,1,6]

**Output:** false

**Explanation:**

`nums[1]` and `nums[2]` are both odd. So the answer is `false`.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3151_SpecialArrayI_Approach1.java`](./Solution3151_SpecialArrayI_Approach1.java)

```java
import java.util.*;

public class Solution3151_SpecialArrayI_Approach1 {

    public boolean isArraySpecial(int[] nums) {
        // Iterate through indexes 0 to n - 1
        for (int index = 0; index < nums.length - 1; index++) {
            // Compare the parities of the current and next number
            if (nums[index] % 2 == nums[index + 1] % 2) {
                // If the two adjacent numbers have the same parity, return false
                return false;
            }
        }

        // Return true if no pair of adjacent numbers with the same parity are found
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3151_SpecialArrayI_Approach2.java`](./Solution3151_SpecialArrayI_Approach2.java)

```java
import java.util.*;

public class Solution3151_SpecialArrayI_Approach2 {

    public boolean isArraySpecial(int[] nums) {
        // Iterate through indexes 0 to n - 1
        for (int index = 0; index < nums.length - 1; index++) {
            // Compare the parities using bitwise operations
            if (((nums[index] & 1) ^ (nums[index + 1] & 1)) == 0) {
                // If the two adjacent numbers have the same parity, return false
                return false;
            }
        }

        // Return true if no pair of adjacent numbers with the same parity are found
        return true;
    }
}
```

### 💡 Approach 3: 🚀 Bitwise XOR | Crush Time with 100% BEATS 🔥 — [`Solution3151_SpecialArrayI_Approach3.java`](./Solution3151_SpecialArrayI_Approach3.java)

#### 📝 Explanation

**🔑 Parity XOR Rules (CP Secret Sauce)**

- **Even** = last bit **`0`** | **Odd** = last bit **`1`**
- **XOR Truth Table:**
  - `0 (Even) ^ 1 (Odd) = 1` → ✅ Valid (different parity)
  - `1 (Odd) ^ 0 (Even) = 1` → ✅ Valid
  - `0 ^ 0 = 0` → ❌ Invalid (both even)
  - `1 ^ 1 = 0` → ❌ Invalid (both odd)

---

**📊 Example Breakdown**

| Test Case      | Pair       | Parities     | XOR (Binary) | Last Bit | Result         |
|----------------|------------|--------------|--------------|----------|----------------|
| **Example 1:**<br>`[1]`       | None       | —            | —            | —        | ✅ **True**     |
| **Example 2:**<br>`[2, 1, 4]` | 2 (Even) & 1 (Odd) | `0 ^ 1` | `11`         | **1**    | ✅ **True**     |
|                | 1 (Odd) & 4 (Even) | `1 ^ 0` | `101`        | **1**    |                |
| **Example 3:**<br>`[4,3,1,6]` | 3 (Odd) & 1 (Odd) | `1 ^ 1` | `10`         | **0**    | ❌ **False**    |

---

**⚡ Why This Works**

The last bit of `a ^ b` is **`1`** **iff** one number is even and the other is odd.
- **`(a ^ b) & 1`** extracts this bit → **0 means same parity → reject!**
- *No divisions, no modulo → pure bitwise speed!* ⚡

*CP Tip: Use bitwise ops for parity checks to crush time constraints!* 🚀

_Explanation source: [original post](https://leetcode.com/problems/special-array-i/solutions/6354330/)_

```java
import java.util.*;

public class Solution3151_SpecialArrayI_Approach3 {
    public boolean isArraySpecial(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (((nums[i] ^ nums[i-1]) & 1) == 0)  // Check if XOR's last bit is 0
                return false;  // 🚫 Same parity → invalid
        }
        return true;  // ✅ Valid special array
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3151_SpecialArrayI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3151_special_array_i/java/Solution3151_SpecialArrayI_Approach1Test.java)
- [`Solution3151_SpecialArrayI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3151_special_array_i/java/Solution3151_SpecialArrayI_Approach2Test.java)
- [`Solution3151_SpecialArrayI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3151_special_array_i/java/Solution3151_SpecialArrayI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
