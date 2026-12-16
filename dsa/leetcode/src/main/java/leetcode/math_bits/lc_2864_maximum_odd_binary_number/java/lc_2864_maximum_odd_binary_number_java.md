<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2864 — Maximum Odd Binary Number

### *Bit Manipulation & Math · Math, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2864** | 🟢 Easy | Math, String, Greedy | [`Solution2864_MaximumOddBinaryNumber_Approach1.java`](./Solution2864_MaximumOddBinaryNumber_Approach1.java) · [`Solution2864_MaximumOddBinaryNumber_Approach2.java`](./Solution2864_MaximumOddBinaryNumber_Approach2.java) · [`Solution2864_MaximumOddBinaryNumber_Approach3.java`](./Solution2864_MaximumOddBinaryNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-odd-binary-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **binary** string `s` that contains at least one `'1'`.

You have to **rearrange** the bits in such a way that the resulting binary number is the **maximum odd binary number** that can be created from this combination.

Return _a string representing the maximum odd binary number that can be created from the given combination._

**Note** that the resulting string **can** have leading zeros.

**Example 1:**
    
    
    **Input:** s = "010"
    **Output:** "001"
    **Explanation:** Because there is just one '1', it must be in the last position. So the answer is "001".
    

**Example 2:**
    
    
    **Input:** s = "0101"
    **Output:** "1001"
    **Explanation:** One of the '1's must be in the last position. The maximum number that can be made with the remaining digits is "100". So the answer is "1001".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of `'0'` and `'1'`.
  * `s` contains at least one `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2864_MaximumOddBinaryNumber_Approach1.java`](./Solution2864_MaximumOddBinaryNumber_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**DO GIVE IT A LIKE IF THAT WAS HELPFUL\uD83E\uDEE1\uD83D\uDC47**

---

---

**Approaches**

(Also explained in the code)
**Approach 1**

**Lets work with examples :)**

**Complexity**

- Time complexity:
   $$O(nlogn)$$

- Space complexity:
   $$O(1)$$

**Approach 2**

**Lets work with examples :)**

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**DO GIVE IT A LIKE IF THAT WAS HELPFUL\uD83E\uDEE1\uD83D\uDC47**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-odd-binary-number/solutions/4802354/)_

```java
import java.util.*;

public class Solution2864_MaximumOddBinaryNumber_Approach1 {
    public String maximumOddBinaryNumber(String s) {
        char[] arr = s.toCharArray();
        int N = arr.length;
        
        Arrays.sort(arr);

        // Reverse order for the first N - 1 elements of the array
        // Because we want to keep a 1 at the last index
        // The last element of the array is index N - 1, and the second to last element is at N - 2
        int secondLast = N - 2;
        for (int i = 0; i < N / 2; i++) {
            char temp = arr[i];
            arr[i] = arr[secondLast - i];
            arr[secondLast - i] = temp;
        }

        // Return result
        return new String(arr);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2864_MaximumOddBinaryNumber_Approach2.java`](./Solution2864_MaximumOddBinaryNumber_Approach2.java)

```java
import java.util.*;

public class Solution2864_MaximumOddBinaryNumber_Approach2 {
    public String maximumOddBinaryNumber(String s) {
        int N = s.length();
        
        // Find ones_cnt
        int ones_cnt = 0;
        for (int i = 0; i < N; i++) {
            ones_cnt += s.charAt(i) - '0';
        }

        // Use StringBuilder for fast concatenation
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ones_cnt - 1; i++) {
            sb.append("1");
        }
        for (int i = 0; i < N - ones_cnt; i++) {
            sb.append("0");
        }
        sb.append("1");

        // Return result
        return sb.toString();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2864_MaximumOddBinaryNumber_Approach3.java`](./Solution2864_MaximumOddBinaryNumber_Approach3.java)

```java
import java.util.*;

public class Solution2864_MaximumOddBinaryNumber_Approach3 {
    public String maximumOddBinaryNumber(String s) {
        // Create char array
        char[] arr = s.toCharArray();
        int N = arr.length;
        
        // Initialize two pointers
        int left = 0;
        int right = N - 1;

        while (left <= right) {
            
            // Increment left if equals 1
            if (arr[left] == '1') {
                left++;
            }
            // Decrement right if equals 0
            if (arr[right] == '0') {
                right--;
            }
            // Swap if neither pointer can be iterated
            if (left <= right && arr[left] == '0' && arr[right] == '1') {
                arr[left] = '1';
                arr[right] = '0';
            }
        }

        // Swap rightmost 1 bit to the end
        arr[left - 1] = '0';
        arr[N - 1] = '1';

        return new String(arr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2864_MaximumOddBinaryNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2864_maximum_odd_binary_number/java/Solution2864_MaximumOddBinaryNumber_Approach1Test.java)
- [`Solution2864_MaximumOddBinaryNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2864_maximum_odd_binary_number/java/Solution2864_MaximumOddBinaryNumber_Approach2Test.java)
- [`Solution2864_MaximumOddBinaryNumber_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2864_maximum_odd_binary_number/java/Solution2864_MaximumOddBinaryNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
