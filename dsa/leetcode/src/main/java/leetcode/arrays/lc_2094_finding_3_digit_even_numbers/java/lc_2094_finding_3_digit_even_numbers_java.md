<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2094 — Finding 3-Digit Even Numbers

### *Arrays, Hashing & Greedy · Array, Hash Table, Recursion, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2094** | 🟢 Easy | Array, Hash Table, Recursion, Sorting, Enumeration | [`Solution2094_Finding3DigitEvenNumbers_Approach1.java`](./Solution2094_Finding3DigitEvenNumbers_Approach1.java) · [`Solution2094_Finding3DigitEvenNumbers_Approach2.java`](./Solution2094_Finding3DigitEvenNumbers_Approach2.java) · [`Solution2094_Finding3DigitEvenNumbers_Approach3.java`](./Solution2094_Finding3DigitEvenNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/finding-3-digit-even-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `digits`, where each element is a digit. The array may contain duplicates.

You need to find **all** the **unique** integers that follow the given requirements:

  * The integer consists of the **concatenation** of **three** elements from `digits` in **any** arbitrary order.
  * The integer does not have **leading zeros**.
  * The integer is **even**.



For example, if the given `digits` were `[1, 2, 3]`, integers `132` and `312` follow the requirements.

Return _a**sorted** array of the unique integers._

**Example 1:**
    
    
    **Input:** digits = [2,1,3,0]
    **Output:** [102,120,130,132,210,230,302,310,312,320]
    **Explanation:** All the possible integers that follow the requirements are in the output array. 
    Notice that there are no **odd** integers or integers with **leading zeros**.
    

**Example 2:**
    
    
    **Input:** digits = [2,2,8,8,2]
    **Output:** [222,228,282,288,822,828,882]
    **Explanation:** The same digit can be used as many times as it appears in digits. 
    In this example, the digit 8 is used twice each time in 288, 828, and 882. 
    

**Example 3:**
    
    
    **Input:** digits = [3,7,5]
    **Output:** []
    **Explanation:** No **even** integers can be formed using the given digits.
    

**Constraints:**

  * `3 <= digits.length <= 100`
  * `0 <= digits[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2094_Finding3DigitEvenNumbers_Approach1.java`](./Solution2094_Finding3DigitEvenNumbers_Approach1.java)

```java
import java.util.*;

public class Solution2094_Finding3DigitEvenNumbers_Approach1 {

    public int[] findEvenNumbers(int[] digits) {
        Set<Integer> nums = new HashSet<>();
        int n = digits.length;
        // Traverse the indices of three digits
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < n; ++k) {
                    // Determine whether it meets the condition of the target even number
                    if (i == j || j == k || i == k) {
                        continue;
                    }
                    int num = digits[i] * 100 + digits[j] * 10 + digits[k];
                    if (num >= 100 && num % 2 == 0) {
                        nums.add(num);
                    }
                }
            }
        }
        // Converted to an array sorted in ascending order
        List<Integer> res = new ArrayList<>(nums);
        Collections.sort(res);
        int[] result = new int[res.size()];
        for (int i = 0; i < res.size(); ++i) {
            result[i] = res.get(i);
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2094_Finding3DigitEvenNumbers_Approach2.java`](./Solution2094_Finding3DigitEvenNumbers_Approach2.java)

```java
import java.util.*;

public class Solution2094_Finding3DigitEvenNumbers_Approach2 {

    public int[] findEvenNumbers(int[] digits) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> freq = new HashMap<>();
        // Count the number of occurrences of each number in the integer array
        for (int d : digits) {
            freq.put(d, freq.getOrDefault(d, 0) + 1);
        }
        // Enumerate all three-digit even numbers
        for (int i = 100; i < 1000; i += 2) {
            Map<Integer, Integer> freq1 = new HashMap<>();
            int num = i;
            // Count the frequency of each digit of the current even number
            while (num > 0) {
                int d = num % 10;
                freq1.put(d, freq1.getOrDefault(d, 0) + 1);
                num /= 10;
            }
            // Check if the conditions are met
            boolean isValid = true;
            for (Map.Entry<Integer, Integer> entry : freq1.entrySet()) {
                if (freq.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                res.add(i);
            }
        }
        // Convert to array
        int[] result = new int[res.size()];
        for (int j = 0; j < res.size(); j++) {
            result[j] = res.get(j);
        }
        return result;
    }
}
```

### 💡 Approach 3: Enumeration |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution2094_Finding3DigitEvenNumbers_Approach3.java`](./Solution2094_Finding3DigitEvenNumbers_Approach3.java)

#### 📝 Explanation

**🚀 Using Enumeration**

- We need to find the 3-digit even numbers that can be formed without reusing digits, using only the digits provided in the input.
- We first store the frequency of digits in a map `mpp`.
- Try to check for all the possible 3 digit numbers by using 3 loops `i`, `j` and `k` where
    - `i` **:** Hundreds digit
    - `j` **:** Tens digit
    - `k` **:** Units digit (only evens)
- We now traverse over all the 3 digit numbers and check whether they're **present in the map or not**.
- We also keep pushing the valid numbers in an array `res` and return it at the end.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/finding-3-digit-even-numbers/solutions/6735640/)_

```java
import java.util.*;

public class Solution2094_Finding3DigitEvenNumbers_Approach3 {
    public int[] findEvenNumbers(int[] digits) {
        int[] mpp = new int[10];
        for (int d : digits) mpp[d]++;
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            if (mpp[i] == 0) continue;
            mpp[i]--;
            for (int j = 0; j <= 9; j++) {
                if (mpp[j] == 0) continue;
                mpp[j]--;
                for (int k = 0; k <= 8; k += 2) {
                    if (mpp[k] == 0) continue;
                    res.add(i*100 + j*10 + k);
                }
                mpp[j]++;
            }
            mpp[i]++;
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2094_Finding3DigitEvenNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2094_finding_3_digit_even_numbers/java/Solution2094_Finding3DigitEvenNumbers_Approach1Test.java)
- [`Solution2094_Finding3DigitEvenNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2094_finding_3_digit_even_numbers/java/Solution2094_Finding3DigitEvenNumbers_Approach2Test.java)
- [`Solution2094_Finding3DigitEvenNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2094_finding_3_digit_even_numbers/java/Solution2094_Finding3DigitEvenNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
