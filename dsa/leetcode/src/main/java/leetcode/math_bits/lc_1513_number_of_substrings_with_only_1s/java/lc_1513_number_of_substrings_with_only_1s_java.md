<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1513 — Number of Substrings With Only 1s

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1513** | 🟡 Medium | Math, String | [`Solution1513_NumberOfSubstringsWithOnly1s_Approach1.java`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach1.java) · [`Solution1513_NumberOfSubstringsWithOnly1s_Approach2.java`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach2.java) · [`Solution1513_NumberOfSubstringsWithOnly1s_Approach3.java`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-substrings-with-only-1s/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s`, return _the number of substrings with all characters_ `1` _'s_. Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "0110111"
    **Output:** 9
    **Explanation:** There are 9 substring in total with only 1's characters.
    "1" -> 5 times.
    "11" -> 3 times.
    "111" -> 1 time.

**Example 2:**
    
    
    **Input:** s = "101"
    **Output:** 2
    **Explanation:** Substring "1" is shown 2 times in s.
    

**Example 3:**
    
    
    **Input:** s = "111111"
    **Output:** 21
    **Explanation:** Each substring contains only 1's characters.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1513_NumberOfSubstringsWithOnly1s_Approach1.java`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach1.java)

```java
import java.util.*;

public class Solution1513_NumberOfSubstringsWithOnly1s_Approach1 {

    public int numSub(String s) {
        final int MODULO = 1000000007;
        long total = 0;
        int length = s.length();
        long consecutive = 0;
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if (c == '0') {
                total += (consecutive * (consecutive + 1)) / 2;
                total %= MODULO;
                consecutive = 0;
            } else {
                consecutive++;
            }
        }
        total += (consecutive * (consecutive + 1)) / 2;
        total %= MODULO;
        return (int) total;
    }
}
```

### 💡 Approach 2: ✅Short & Clean Greedy O(n) [C++/Python/Java] — [`Solution1513_NumberOfSubstringsWithOnly1s_Approach2.java`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

- The goal is to **count all contiguous substrings** that consist solely of **'1's** in the given string.
- For each **'1'** encountered, the number of valid substrings ending at that position is equal to the count of consecutive **'1's** up to that point.
- By using a **sliding window** approach, we can efficiently keep track of this count.
- Whenever we encounter a **'0'**, we reset our count since the substring cannot continue.
- The total number of substrings can then be obtained by summing the contributions of all consecutive **'1's** found in the string.
---
**🔥 Approach**

1. **Initialization:** Start with two variables: `cnt` to track the number of consecutive **'1's** and `total` to accumulate the total count of valid substrings.
2. **Iteration:** Loop through each character in the string:
   - If the character is **'1'**, increment the `cnt`.
   - If the character is **'0'**, reset `cnt` to zero since the substring cannot continue.
   - Use modular addition function to safely add the current count of substrings to `total`, ensuring to take modulo **\(10^9 + 7\)** to prevent overflow.
3. **Return the total:** At the end of the loop, return the accumulated value of `total`.
---
**🕒 Complexity**

- **Time complexity:** $$O(n)$$
- **Space complexity:** $$O(1)$$
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-substrings-with-only-1s/solutions/7351247/)_

```java
import java.util.*;

public class Solution1513_NumberOfSubstringsWithOnly1s_Approach2 {
    public int numSub(String s) {
        long cnt = 0, total = 0, mod = 1000000007;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                cnt++;
            } else {
                cnt = 0;
            }
            total = (total + cnt) % mod;
        }
        return (int) total;
    }
}
```

### 💡 Approach 3: single loop-> branchless|beats 100% — [`Solution1513_NumberOfSubstringsWithOnly1s_Approach3.java`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When a segment of length k with all 1's it has
$$1+2+\cdots+k=\frac{k(k+1)}{2}$$
number of substrings  with all 1's.
[This video explains the 2nd approach, & uses -1 mask to achieve a branchless code. Please turn on the English subtitles if necessary]
Other approach  is just `ans+=++cnt if c=='1' else cnt=0`; this approach has Py3 1-liner.
Implementations: C, C++, Py3, Java
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Set `mod=1e9+7`
2. let `ans=0`
3. proceed the loop

4. don't forget the last one segment of all 1's if its tail is the tail of s: `ans=(ans+(long long)count*(count+1)/2%mod)`
5. return `ans`
6. Use -1 mask trick to achieve a branchless code.
7. Add Py3
8. Add C
9. Add Java
10. Add C++ 3rd code by using other approach: `ans+=++cnt if c=='1' else cnt=0`
11. Add Py3 1-liner
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Branchless Code|C/C++ 0ms**

**Other approach+ branchless|C++ 0ms**

**Py3 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/number-of-substrings-with-only-1s/solutions/7351052/)_

```java
import java.util.*;

public class Solution1513_NumberOfSubstringsWithOnly1s_Approach3 {
    public int numSub(String s) {
        final int mod=1000000007;
        long cnt=0, ans=0;
        for(char c: s.toCharArray()){
            ans+=((c-'1') & (cnt*(cnt+1)/2));
            cnt=(('0'-c) & (cnt+1));
        }
        ans+=cnt*(cnt+1)/2;// last one
        return (int)(ans%mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1513_NumberOfSubstringsWithOnly1s_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1513_number_of_substrings_with_only_1s/java/Solution1513_NumberOfSubstringsWithOnly1s_Approach1Test.java)
- [`Solution1513_NumberOfSubstringsWithOnly1s_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1513_number_of_substrings_with_only_1s/java/Solution1513_NumberOfSubstringsWithOnly1s_Approach2Test.java)
- [`Solution1513_NumberOfSubstringsWithOnly1s_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1513_number_of_substrings_with_only_1s/java/Solution1513_NumberOfSubstringsWithOnly1s_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
