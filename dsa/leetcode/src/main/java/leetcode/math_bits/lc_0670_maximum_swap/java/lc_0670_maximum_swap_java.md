<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #670 — Maximum Swap

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#670** | 🟡 Medium | Math, Greedy | [`Solution0670_MaximumSwap_Approach1.java`](./Solution0670_MaximumSwap_Approach1.java) · [`Solution0670_MaximumSwap_Approach2.java`](./Solution0670_MaximumSwap_Approach2.java) · [`Solution0670_MaximumSwap_Approach3.java`](./Solution0670_MaximumSwap_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-swap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `num`. You can swap two digits at most once to get the maximum valued number.

Return _the maximum valued number you can get_.

**Example 1:**
    
    
    **Input:** num = 2736
    **Output:** 7236
    **Explanation:** Swap the number 2 and the number 7.
    

**Example 2:**
    
    
    **Input:** num = 9973
    **Output:** 9973
    **Explanation:** No swap.
    

**Constraints:**

  * `0 <= num <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0670_MaximumSwap_Approach1.java`](./Solution0670_MaximumSwap_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83C\uDF1F Access Daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

**Intuition**

The problem asks us to find the maximum possible number by swapping two digits in the given number at most once. Intuitively, to maximize the number, we want to place the largest digits in the most significant positions. By scanning through the digits, we aim to swap the smallest possible significant digit with the largest possible digit that appears after it in the number.

---

**Approach**

1. **Track the last occurrence of each digit**: We store the last position of every digit (from 0 to 9) in an array, allowing us to know where the highest digits appear.
2. **Identify a potential swap**: As we traverse the number, for each digit, we check if there\'s a larger digit appearing later. If we find one, we swap the two digits.
3. **Return the result**: Once the optimal swap is performed (if any), return the new number. If no swap is needed, return the original number.

---

**Complexity**

- **Time complexity**:
  $$O(n)$$, where \\(n\\) is the number of digits in the input number. We traverse the number twice: once to store the last occurrence of each digit, and once to find the optimal swap.

- **Space complexity**:
  $$O(1)$$, since we only use an array of fixed size (10) to store the last occurrences of digits.

---

**Step-by-Step Detailed Explanation**

1. **Tracking last occurrence of digits**:
   We iterate through the number\'s digits and store the **last occurrence** of each digit (0-9). This helps us quickly look up where a larger digit might be located in the number.

2. **Traversing the number**:
   We traverse the digits of the number from left to right. For each digit, we check if there is any larger digit that appears **after** the current digit. If a larger digit exists, we can perform a swap to maximize the number.

3. **Performing a swap**:
   As soon as we find a larger digit that can be swapped with the current digit, we perform the swap. This is done because we are allowed only **one swap** to maximize the number. After the swap, we return the new number immediately.

4. **Returning the result**:
   If no swap was performed (because the number was already in its maximum form), we simply return the original number.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-swap/solutions/5922945/)_

```java
import java.util.*;

public class Solution0670_MaximumSwap_Approach1 {

    public int maximumSwap(int num) {
        String numStr = Integer.toString(num); // Convert num to string for easy manipulation
        int n = numStr.length();
        int maxNum = num; // Track the maximum number found

        // Try all possible swaps
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                char[] numeral = numStr.toCharArray(); // Convert string to char array for swapping

                // Swap digits at index i and j
                char temp = numeral[i];
                numeral[i] = numeral[j];
                numeral[j] = temp;

                int tempNum = Integer.parseInt(new String(numeral)); // Convert the char array back to integer

                maxNum = Math.max(maxNum, tempNum); // Update maxNum if the new number is larger
            }
        }

        return maxNum; // Return the largest number after all possible swaps
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0670_MaximumSwap_Approach2.java`](./Solution0670_MaximumSwap_Approach2.java)

```java
import java.util.*;

public class Solution0670_MaximumSwap_Approach2 {

    public int maximumSwap(int num) {
        char[] numArr = Integer.toString(num).toCharArray();
        int n = numArr.length;
        int[] maxRightIndex = new int[n];

        maxRightIndex[n - 1] = n - 1;
        for (int i = n - 2; i >= 0; --i) {
            maxRightIndex[i] = (numArr[i] > numArr[maxRightIndex[i + 1]])
                ? i
                : maxRightIndex[i + 1];
        }

        for (int i = 0; i < n; ++i) {
            if (numArr[i] < numArr[maxRightIndex[i]]) {
                char temp = numArr[i];
                numArr[i] = numArr[maxRightIndex[i]];
                numArr[maxRightIndex[i]] = temp;
                return Integer.parseInt(new String(numArr));
            }
        }

        return num;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0670_MaximumSwap_Approach3.java`](./Solution0670_MaximumSwap_Approach3.java)

```java
import java.util.*;

public class Solution0670_MaximumSwap_Approach3 {

    public int maximumSwap(int num) {
        String numStr = Integer.toString(num);
        int n = numStr.length();
        int[] lastSeen = new int[10]; // Store the last occurrence of each digit

        // Record the last occurrence of each digit
        for (int i = 0; i < n; ++i) {
            lastSeen[numStr.charAt(i) - '0'] = i;
        }

        // Traverse the string to find the first digit that can be swapped with a larger one
        for (int i = 0; i < n; ++i) {
            for (int d = 9; d > numStr.charAt(i) - '0'; --d) {
                if (lastSeen[d] > i) {
                    //Perform the swap
                    char[] arr = numStr.toCharArray();
                    char temp = arr[i];
                    arr[i] = arr[lastSeen[d]];
                    arr[lastSeen[d]] = temp;
                    numStr = new String(arr);

                    return Integer.parseInt(numStr); // Return the new number immediately after the swap
                }
            }
        }

        return num; // Return the original number if no swap can maximize it
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0670_MaximumSwap_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0670_maximum_swap/java/Solution0670_MaximumSwap_Approach1Test.java)
- [`Solution0670_MaximumSwap_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0670_maximum_swap/java/Solution0670_MaximumSwap_Approach2Test.java)
- [`Solution0670_MaximumSwap_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0670_maximum_swap/java/Solution0670_MaximumSwap_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
