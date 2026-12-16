<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3228 — Maximum Number of Operations to Move Ones to the End

### *Strings · String, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3228** | 🟡 Medium | String, Greedy, Counting | [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1.java`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1.java) · [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2.java`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2.java) · [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3.java`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s`.

You can perform the following operation on the string **any** number of times:

  * Choose **any** index `i` from the string where `i + 1 < s.length` such that `s[i] == '1'` and `s[i + 1] == '0'`.
  * Move the character `s[i]` to the **right** until it reaches the end of the string or another `'1'`. For example, for `s = "010010"`, if we choose `i = 1`, the resulting string will be `s = "0** _001_** 10"`.



Return the **maximum** number of operations that you can perform.

**Example 1:**

**Input:** s = "1001101"

**Output:** 4

**Explanation:**

We can perform the following operations:

  * Choose index `i = 0`. The resulting string is `s = "_**001**_ 1101"`.
  * Choose index `i = 4`. The resulting string is `s = "0011 _**01**_ 1"`.
  * Choose index `i = 3`. The resulting string is `s = "001** _01_** 11"`.
  * Choose index `i = 2`. The resulting string is `s = "00** _01_** 111"`.



**Example 2:**

**Input:** s = "00111"

**Output:** 0

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1.java`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1.java)

```java
import java.util.*;

public class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1 {

    public int maxOperations(String s) {
        int countOne = 0;
        int ans = 0;
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '0') {
                while (i + 1 < s.length() && s.charAt(i + 1) == '0') {
                    i++;
                }
                ans += countOne;
            } else {
                countOne++;
            }
            i++;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Greedy — [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2.java`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2.java)

#### 📝 Explanation

**Approach**

1. A **'1'** in the string can only move if it is immediately followed by a **'0'**. When a **'1'** moves, it continues to shift right until it encounters another **'1'** or reaches the end of the string.
3. To determine the maximum number of operations, follow these steps:

3. In the code, this is achieved by:

- Iterating through the string while maintaining a count of **'1's** (cnt).
- Whenever a **'0'** is encountered, adding the current count of **'1's** to the total number of operations (ans).
- **Skipping** over consecutive **'0's** until the next **'1'** is found or the end of the string is reached.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

**Alternate Loop**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/solutions/5508962/)_

```java
import java.util.*;

public class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2 {
    public int maxOperations(String s) {
        int n = s.length(), cnt = 0, ans = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '0') {
                ans += cnt;
                while (i < n && s.charAt(i) != '1') {
                    i++;
                }
            }
            cnt++;
        }
        return ans;
    }
}
```

### 💡 Approach 3: Greedy Counting|beats 100%|| C, C++, Java, Python, Rust — [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3.java`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done over 1 year ago. Greedy Counting. If encoutering "10", one moves  1's seen before; how many 1's there are, how many steps they are. Why? By previous moves, the string looks like $00\cdots 0 11\cdots 110$!
Implementions: C, C++, Java, Python, Rust
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `cnt=0`, `n=|s|`, `cnt1=(s[0]=='1')`
2. Proceed a loop:

3. `cnt` is the answer
4. Add a branchless version by using the trick `-( some boolean) & x`
5. Test Python code with the bitwise operation trick; loop solution in Python is farely slow even without branches
6. Java is a  strictly typed language; the bitwise trick doesn't work; insteady use ternary
7. Add C code.
8. Add Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C/C++ 0ms**

**Python|Java 7ms|Rust 2ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/solutions/7344907/)_

```java
import java.util.*;

public class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3 {
    static public int maxOperations(String s) {
        int cnt=0, n=s.length(), cnt1=(s.charAt(0)-'0');
        for(int i=1; i<n; i++){
            final int x=s.charAt(i)-'0';
            cnt1+=x;
            cnt+=(x==0 && s.charAt(i-1)-'0'==1)?cnt1:0;
        }
        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3228_maximum_number_of_operations_to_move_ones_to_the_end/java/Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1Test.java)
- [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3228_maximum_number_of_operations_to_move_ones_to_the_end/java/Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2Test.java)
- [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3228_maximum_number_of_operations_to_move_ones_to_the_end/java/Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
