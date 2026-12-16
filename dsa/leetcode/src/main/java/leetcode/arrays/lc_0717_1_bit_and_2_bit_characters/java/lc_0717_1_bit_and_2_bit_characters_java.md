<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #717 — 1-bit and 2-bit Characters

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#717** | 🟢 Easy | Array | [`Solution0717_Problem1BitAnd2BitCharacters_Approach1.java`](./Solution0717_Problem1BitAnd2BitCharacters_Approach1.java) · [`Solution0717_Problem1BitAnd2BitCharacters_Approach2.java`](./Solution0717_Problem1BitAnd2BitCharacters_Approach2.java) · [`Solution0717_Problem1BitAnd2BitCharacters_Approach3.java`](./Solution0717_Problem1BitAnd2BitCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/1-bit-and-2-bit-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We have two special characters:

  * The first character can be represented by one bit `0`.
  * The second character can be represented by two bits (`10` or `11`).



Given a binary array `bits` that ends with `0`, return `true` if the last character must be a one-bit character.

**Example 1:**
    
    
    **Input:** bits = [1,0,0]
    **Output:** true
    **Explanation:** The only way to decode it is two-bit character and one-bit character.
    So the last character is one-bit character.
    

**Example 2:**
    
    
    **Input:** bits = [1,1,1,0]
    **Output:** false
    **Explanation:** The only way to decode it is two-bit character and two-bit character.
    So the last character is not one-bit character.
    

**Constraints:**

  * `1 <= bits.length <= 1000`
  * `bits[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0717_Problem1BitAnd2BitCharacters_Approach1.java`](./Solution0717_Problem1BitAnd2BitCharacters_Approach1.java)

```java
import java.util.*;

public class Solution0717_Problem1BitAnd2BitCharacters_Approach1 {

    public boolean isOneBitCharacter(int[] bits) {
        int i = 0;
        while (i < bits.length - 1) {
            i += bits[i] + 1;
        }
        return i == bits.length - 1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0717_Problem1BitAnd2BitCharacters_Approach2.java`](./Solution0717_Problem1BitAnd2BitCharacters_Approach2.java)

```java
import java.util.*;

public class Solution0717_Problem1BitAnd2BitCharacters_Approach2 {

    public boolean isOneBitCharacter(int[] bits) {
        int i = bits.length - 2;
        while (i >= 0 && bits[i] > 0) {
            i--;
        }
        return (bits.length - i) % 2 == 0;
    }
}
```

### 💡 Approach 3: understanding then solved-> 1-liner|beats 100% — [`Solution0717_Problem1BitAnd2BitCharacters_Approach3.java`](./Solution0717_Problem1BitAnd2BitCharacters_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It took me more than 10 minutes to understand what the question wants.

In fact, there are only 3 valid segments, i.e. "0", "10", "11", in the input `bits`. The question wants to know whether the last valid segment is "0".

Implementation: C, C++, Python, Java, Rust
Add a C++ greedy 1-liner
**Approach**

<!-- Describe your approach to solving the problem. -->
The coding needs below 2 mins.
1. let `n=|bits|`
2. let `i=0`
3. Proceed the loop

4. Add Python code without branches.
5. Add C code
6. Add Java code
7. Add Rust code
8. Thanks to @nodeforce, add a Greedy C++ 1-liner in which `std::find` with reverse iterator is in use.
**Real RUN for testcase**

For better understanding what the question really wants, let's consider the following custome testcase `bits=[1,0,0,1,1,0,1,0, 0, 1, 1, 0, 0]`
The valid segments received are in following

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C C++ Python Java  Rust 0ms**

**C++ Greedy 1-liner|0ms**

_Explanation source: [original post](https://leetcode.com/problems/1-bit-and-2-bit-characters/solutions/7356289/)_

```java
import java.util.*;

public class Solution0717_Problem1BitAnd2BitCharacters_Approach3 {
    public boolean isOneBitCharacter(int[] bits) {
        final int n=bits.length;
        int i=0;
        while(i<n-1){
            i+=1+bits[i];
        }
        return i==n-1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0717_Problem1BitAnd2BitCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0717_1_bit_and_2_bit_characters/java/Solution0717_Problem1BitAnd2BitCharacters_Approach1Test.java)
- [`Solution0717_Problem1BitAnd2BitCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0717_1_bit_and_2_bit_characters/java/Solution0717_Problem1BitAnd2BitCharacters_Approach2Test.java)
- [`Solution0717_Problem1BitAnd2BitCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0717_1_bit_and_2_bit_characters/java/Solution0717_Problem1BitAnd2BitCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
