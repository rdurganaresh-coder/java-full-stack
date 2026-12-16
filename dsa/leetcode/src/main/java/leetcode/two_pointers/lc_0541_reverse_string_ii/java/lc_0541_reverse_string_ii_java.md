<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #541 — Reverse String II

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#541** | 🟢 Easy | Two Pointers, String | [`Solution0541_ReverseStringIi_Approach1.java`](./Solution0541_ReverseStringIi_Approach1.java) · [`Solution0541_ReverseStringIi_Approach2.java`](./Solution0541_ReverseStringIi_Approach2.java) · [`Solution0541_ReverseStringIi_Approach3.java`](./Solution0541_ReverseStringIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-string-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an integer `k`, reverse the first `k` characters for every `2k` characters counting from the start of the string.

If there are fewer than `k` characters left, reverse all of them. If there are less than `2k` but greater than or equal to `k` characters, then reverse the first `k` characters and leave the other as original.

**Example 1:**
    
    
    **Input:** s = "abcdefg", k = 2
    **Output:** "bacdfeg"
    

**Example 2:**
    
    
    **Input:** s = "abcd", k = 2
    **Output:** "bacd"
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of only lowercase English letters.
  * `1 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0541_ReverseStringIi_Approach1.java`](./Solution0541_ReverseStringIi_Approach1.java)

```java
import java.util.*;

public class Solution0541_ReverseStringIi_Approach1 {
    public String reverseStr(String s, int k) {
        char[] a = s.toCharArray();
        for (int start = 0; start < a.length; start += 2 * k) {
            int i = start, j = Math.min(start + k - 1, a.length - 1);
            while (i < j) {
                char tmp = a[i];
                a[i++] = a[j];
                a[j--] = tmp;
            }
        }
        return new String(a);
    }
}
```

### 💡 Approach 2: 🚀 Best Solution Optimal | Java | C++ | Python | JavaScript. — [`Solution0541_ReverseStringIi_Approach2.java`](./Solution0541_ReverseStringIi_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

We are given a string `s` and an integer `k`.

The rule is:

- Reverse the **first `k` characters for every `2k` characters**.
- If the remaining characters are **less than `k`**, reverse all of them.
- If the remaining characters are **between `k` and `2k`**, reverse only the first `k`.

Example:

Process:

Result:

---

**⚙️ Approach**

Instead of creating many substrings, we convert the string into a **character array** so we can modify it easily.

Then we process the string in **blocks of size `2k`**.

For every block:

1️⃣ Reverse the first `k` characters.

To handle cases where fewer characters remain, we use:

This prevents index overflow.

---

**Step-by-Step Example**

Initial array:

Iteration 1:

Result:

---

Iteration 2:

Move `2k = 4` steps.

Result:

Final string:

---

**⏱️ Complexity Analysis**

**Time Complexity**

Each character is visited at most once.

---

**Space Complexity**

We convert the string into a character array.

---

**💻 Code**

---

**✅ Key Idea**

Instead of processing every character individually, we move in **blocks of size `2k`** and reverse only the **first `k` characters** of each block.

Using a **character array and two pointers**, we can reverse segments efficiently.

_Explanation source: [original post](https://leetcode.com/problems/reverse-string-ii/solutions/7652063/)_

```java
import java.util.*;

public class Solution0541_ReverseStringIi_Approach2 {
    public String reverseStr(String s, int k) {

        int step = k * 2;
        char[] arr = s.toCharArray();

        for(int i = 0; i < arr.length; i += step){

            int start = i;
            int end = Math.min(i + k - 1, arr.length - 1);

            while(start < end){

                char temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                start++;
                end--;
            }
        }

        return new String(arr);
    }
}
```

### 💡 Approach 3: Reverse String Ⅱ | O(n) Time(💯%) | O(1) Space | Most Efficient C++/Java Solution — [`Solution0541_ReverseStringIi_Approach3.java`](./Solution0541_ReverseStringIi_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**The problem revolves around manipulating a string in blocks of size **2k**. For every such block, the **first** **k** characters should be reversed. This pattern repeats until the **end** of the string. So, we're alternating between reversal and no changes in a predictable stride, using **two pointer** efficient approach.**

**🚀 Approach**

<!-- Describe your approach to solving the problem. -->
1. Iterate over the string in steps of **2k**. For each step:
    - Determine the start index **i**.
    - Calculate the end index for reversal: **min(i + k, s.length())**.
    - Reverse the substring from index **i** to the calculated end using the built-in **reverse()** function.
2. Continue this process until we've covered the entire string.
3. Return the **modified** string.

**This approach works **efficiently** because it**

**- Skips unnecessary characters (every alternate k-segment).**

**- Only touches the characters that need reversing.**

**🕛 Complexity**

- Time complexity: **O(n)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you understood my code & the approach, please give an upvote as it will really motivate me:)**

_Explanation source: [original post](https://leetcode.com/problems/reverse-string-ii/solutions/6998948/)_

```java
import java.util.*;

public class Solution0541_ReverseStringIi_Approach3 {
    public void reverse(char[] arr , int i , int j) {
        while(i <= j) {
            char t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;

            i++;
            j--;
        }
    }

    public String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();
        int n = s.length();

        int i = 0;
        while(i < n) {
            int j = Math.min(i + k - 1 , n - 1);
            reverse(arr , i , j);

            i += 2 * k;
        }
        
        return new String(arr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0541_ReverseStringIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0541_reverse_string_ii/java/Solution0541_ReverseStringIi_Approach1Test.java)
- [`Solution0541_ReverseStringIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0541_reverse_string_ii/java/Solution0541_ReverseStringIi_Approach2Test.java)
- [`Solution0541_ReverseStringIi_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0541_reverse_string_ii/java/Solution0541_ReverseStringIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
