<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #868 — Binary Gap

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#868** | 🟢 Easy | Bit Manipulation | [`Solution0868_BinaryGap_Approach1.java`](./Solution0868_BinaryGap_Approach1.java) · [`Solution0868_BinaryGap_Approach2.java`](./Solution0868_BinaryGap_Approach2.java) · [`Solution0868_BinaryGap_Approach3.java`](./Solution0868_BinaryGap_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-gap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, find and return _the**longest distance** between any two **adjacent** _`1` _'s in the binary representation of_`n` _. If there are no two adjacent_`1` _'s, return_`0` _._

Two `1`'s are **adjacent** if there are only `0`'s separating them (possibly no `0`'s). The **distance** between two `1`'s is the absolute difference between their bit positions. For example, the two `1`'s in `"1001"` have a distance of 3.

**Example 1:**
    
    
    **Input:** n = 22
    **Output:** 2
    **Explanation:** 22 in binary is "10110".
    The first adjacent pair of 1's is "_1_ 0 _1_ 10" with a distance of 2.
    The second adjacent pair of 1's is "10 _11_ 0" with a distance of 1.
    The answer is the largest of these two distances, which is 2.
    Note that "_1_ 01 _1_ 0" is not a valid pair since there is a 1 separating the two 1's underlined.
    

**Example 2:**
    
    
    **Input:** n = 8
    **Output:** 0
    **Explanation:** 8 in binary is "1000".
    There are not any adjacent pairs of 1's in the binary representation of 8, so we return 0.
    

**Example 3:**
    
    
    **Input:** n = 5
    **Output:** 2
    **Explanation:** 5 in binary is "101".
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0868_BinaryGap_Approach1.java`](./Solution0868_BinaryGap_Approach1.java)

```java
import java.util.*;

public class Solution0868_BinaryGap_Approach1 {
    public int binaryGap(int N) {
        int[] A = new int[32];
        int t = 0;
        for (int i = 0; i < 32; ++i)
            if (((N >> i) & 1) != 0)
                A[t++] = i;

        int ans = 0;
        for (int i = 0; i < t - 1; ++i)
            ans = Math.max(ans, A[i+1] - A[i]);
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0868_BinaryGap_Approach2.java`](./Solution0868_BinaryGap_Approach2.java)

```java
import java.util.*;

public class Solution0868_BinaryGap_Approach2 {
    public int binaryGap(int N) {
        int last = -1, ans = 0;
        for (int i = 0; i < 32; ++i)
            if (((N >> i) & 1) > 0) {
                if (last >= 0)
                    ans = Math.max(ans, i - last);
                last = i;
            }

        return ans;
    }
}
```

### 💡 Approach 3:  ❌ No Bit Manipulation | Easiest Explanation | Beats 100% — [`Solution0868_BinaryGap_Approach3.java`](./Solution0868_BinaryGap_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This approach is based on the standard algorithm for converting a decimal number to binary: **repeated division by 2**.
Instead of storing the binary string (which takes extra memory), we process the bits "on the fly" as they are generated.
Think of it as a **One-Pass Simulation** - you are "walking" through the binary representation from the rightmost bit (LSB) to the leftmost bit (MSB).

**Approach**

<!-- Describe your approach to solving the problem. -->
My specific logic is: "*Count consecutive zeros, and when you see a 1, maximize and reset.*"

` Distance = Consecutive Zeros + 1`

* If you have `11`, there are `0` zeros, but the distance is `1`.
* If you have `101`, there is `1` zero, but the distance is `2`.
* If you have `1001`, there are `2` zeros, but the distance is `3`.

So, `curr` should track the distance (steps taken), not just the zero count.

**Complexity**

- Time complexity: $O(log n)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

_Explanation source: [original post](https://leetcode.com/problems/binary-gap/solutions/7598187/)_

```java
import java.util.*;

public class Solution0868_BinaryGap_Approach3 {
    public int binaryGap(int n) {
        int maxdist = 0;
        int currdist = 0;
        boolean found = false;
        
        while (n > 0) {
            int bit = n % 2;
            
            if (bit == 1) {
                if (found) {
                    maxdist = Math.max(maxdist, currdist);
                }
                currdist = 1;
                found = true;
            } else {
                if (found) {
                    currdist++;
                }
            }
            
            n /= 2;
        }
        
        return maxdist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0868_BinaryGap_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0868_binary_gap/java/Solution0868_BinaryGap_Approach1Test.java)
- [`Solution0868_BinaryGap_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0868_binary_gap/java/Solution0868_BinaryGap_Approach2Test.java)
- [`Solution0868_BinaryGap_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0868_binary_gap/java/Solution0868_BinaryGap_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
