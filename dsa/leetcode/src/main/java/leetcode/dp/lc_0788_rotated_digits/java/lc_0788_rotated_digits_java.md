<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #788 — Rotated Digits

### *Dynamic Programming · Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#788** | 🟡 Medium | Math, Dynamic Programming | [`Solution0788_RotatedDigits_Approach1.java`](./Solution0788_RotatedDigits_Approach1.java) · [`Solution0788_RotatedDigits_Approach2.java`](./Solution0788_RotatedDigits_Approach2.java) · [`Solution0788_RotatedDigits_Approach3.java`](./Solution0788_RotatedDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/rotated-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer `x` is a **good** if after rotating each digit individually by 180 degrees, we get a valid number that is different from `x`. Each digit must be rotated - we cannot choose to leave it alone.

A number is valid if each digit remains a digit after rotation. For example:

  * `0`, `1`, and `8` rotate to themselves,
  * `2` and `5` rotate to each other (in this case they are rotated in a different direction, in other words, `2` or `5` gets mirrored),
  * `6` and `9` rotate to each other, and
  * the rest of the numbers do not rotate to any other number and become invalid.



Given an integer `n`, return _the number of**good** integers in the range _`[1, n]`.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 4
    **Explanation:** There are four good numbers in the range [1, 10] : 2, 5, 6, 9.
    Note that 1 and 10 are not good numbers, since they remain unchanged after rotating.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** n = 2
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Digit DP | Explained Brute to Optimal | Video solution available — [`Solution0788_RotatedDigits_Approach1.java`](./Solution0788_RotatedDigits_Approach1.java)

#### 📝 Explanation

**Intuition**

steps:
1. dp state
dp[i] =
0 => invalid number (has 3,4,7)
1 => valid but unchanged (only 0,1,8)
2 => valid and changed (GOOD number)
2. dp transition
For any number i:
a = dp[i / 10]  => result of prefix
b = dp[i % 10] => result of last digit
3. different cases of a and b
if(a == 1 && b == 1) dp[i] = 1 // unchanged digits
else if(a>=1 && b>=1) dp[i] = 2 // both valid and atleast one digit changes, so a good number
else dp[i]=0 // means invalid digit
4. return the count of good numbers

_Explanation source: [original post](https://leetcode.com/problems/rotated-digits/solutions/8126686/)_

```java
import java.util.*;

public class Solution0788_RotatedDigits_Approach1 {
    public int rotatedDigits(int n) {
        int[] dp = new int[n + 1];
        int count = 0;

        for (int i = 0; i <= n; i++) {
            if (i < 10) {
                if (i == 0 || i == 1 || i == 8) {
                    dp[i] = 1;
                } else if (i == 2 || i == 5 || i == 6 || i == 9) {
                    dp[i] = 2;
                    count++;
                } else {
                    dp[i] = 0;
                }
            } else {
                int a = dp[i / 10];
                int b = dp[i % 10];

                if (a == 1 && b == 1) {
                    dp[i] = 1;
                } else if (a >= 1 && b >= 1) {
                    dp[i] = 2;
                    count++;
                } else {
                    dp[i] = 0;
                }
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0788_RotatedDigits_Approach2.java`](./Solution0788_RotatedDigits_Approach2.java)

#### 📝 Explanation

---

**Approach**

I loop from 1 to n.

For each number:

* I break it into digits using modulo and division.
* I track two things:

  * Whether the number is valid.
  * Whether it actually changes after rotation.

For each digit:

* If it's 3, 4, or 7 → invalid → stop checking this number.
* If it's 2, 5, 6, or 9 → mark that it changes.
* Otherwise (0,1,8) → valid but no change.

At the end:

* If the number is valid AND has at least one changing digit → count it.

Finally, return the total count.

---

_Explanation source: [original post](https://leetcode.com/problems/rotated-digits/solutions/8126808/)_

```java
import java.util.*;

public class Solution0788_RotatedDigits_Approach2 {
    public int rotatedDigits(int n) {
        int count = 0;
        
        for (int i = 1; i <= n; i++) {
            int num = i;
            boolean isValid = true;
            boolean hasChange = false;
            
            while (num > 0) {
                int digit = num % 10;
                
                if (digit == 3 || digit == 4 || digit == 7) {
                    isValid = false;
                    break;
                }
                
                if (digit == 2 || digit == 5 || digit == 6 || digit == 9) {
                    hasChange = true;
                }
                
                num /= 10;
            }
            
            if (isValid && hasChange) {
                count++;
            }
        }
        
        return count;
    }
}
```

### 💡 Approach 3: 🔥Super Easy Solution | Beats 100% 🚀 (3 Rules Trick) — [`Solution0788_RotatedDigits_Approach3.java`](./Solution0788_RotatedDigits_Approach3.java)

#### 📝 Explanation

**Intuition**

When we rotate a number by 180°, each digit changes based on fixed rules.
Some digits remain the same (0, 1, 8), some change (2, 5, 6, 9), and some become invalid (3, 4, 7).

A number is called good if:
- All its digits are valid after rotation
- And the number becomes different after rotation

So, instead of actually rotating the number, we can simply:

- Reject numbers containing invalid digits
- Check if at least one digit causes a change

**Approach**

1. Iterate through all numbers from 1 to n
1. For each number:
    - Extract digits one by one
    - If digit is 3, 4, or 7 → mark invalid and skip
    - If digit is 2, 5, 6, or 9 → mark changed
3. After checking all digits:
    - If number is valid AND changed → count it as good
    - Return the total count

**Complexity**

- Time complexity: O(n⋅log10​(n))

- Space complexity:O(1)

_Explanation source: [original post](https://leetcode.com/problems/rotated-digits/solutions/8126816/)_

```java
import java.util.*;

public class Solution0788_RotatedDigits_Approach3 {
    public int rotatedDigits(int n) {
        int count = 0;

        for (int num = 1; num <= n; num++) {
            int x = num;
            boolean valid = true;
            boolean changed = false;

            while (x > 0) {
                int digit = x % 10;

                if (digit == 3 || digit == 4 || digit == 7) {
                    valid = false;
                    break;
                }

                if (digit == 2 || digit == 5 || digit == 6 || digit == 9) {
                    changed = true;
                }

                x /= 10;
            }

            if (valid && changed) {
                count++;
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0788_RotatedDigits_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0788_rotated_digits/java/Solution0788_RotatedDigits_Approach1Test.java)
- [`Solution0788_RotatedDigits_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0788_rotated_digits/java/Solution0788_RotatedDigits_Approach2Test.java)
- [`Solution0788_RotatedDigits_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0788_rotated_digits/java/Solution0788_RotatedDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
