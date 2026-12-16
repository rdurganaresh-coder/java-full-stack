<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #344 — Reverse String

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#344** | 🟢 Easy | Two Pointers, String | [`Solution0344_ReverseString_Approach1.java`](./Solution0344_ReverseString_Approach1.java) · [`Solution0344_ReverseString_Approach2.java`](./Solution0344_ReverseString_Approach2.java) · [`Solution0344_ReverseString_Approach3.java`](./Solution0344_ReverseString_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array [in-place](https://en.wikipedia.org/wiki/In-place_algorithm) with `O(1)` extra memory.

**Example 1:**
    
    
    **Input:** s = ["h","e","l","l","o"]
    **Output:** ["o","l","l","e","h"]
    

**Example 2:**
    
    
    **Input:** s = ["H","a","n","n","a","h"]
    **Output:** ["h","a","n","n","a","H"]
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is a [printable ascii character](https://en.wikipedia.org/wiki/ASCII#Printable_characters).

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Best Optimal Solution | O(n) | Java | C++ | Python | JavaScript. — [`Solution0344_ReverseString_Approach1.java`](./Solution0344_ReverseString_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

We are given a **character array `s`** and we must **reverse it in-place**.

Important constraint:

So the best approach is to **swap characters from both ends of the array**.

Example:

After reversing:

---

**⚙️ Approach (Two Pointer Technique)**

We use two pointers:

Steps:

1️⃣ Swap characters at `start` and `end`.

2️⃣ Move pointers inward:

3️⃣ Continue until the pointers meet.

This gradually reverses the array.

---

**Step-by-Step Example**

Start:

Swap:

Array becomes:

---

Move pointers:

Swap:

Array becomes:

---

Move pointers again:

Now pointers meet → stop.

Final result:

---

**⏱️ Complexity Analysis**

**Time Complexity**

We traverse half of the array once.

---

**Space Complexity**

No extra memory is used because we reverse the array **in-place**.

---

**💻 Code**

---

**✅ Key Idea**

Using **two pointers from both ends**, we swap characters until the pointers meet.

This allows us to **reverse the array in-place without extra memory**, making it both **efficient and optimal**.

_Explanation source: [original post](https://leetcode.com/problems/reverse-string/solutions/7652076/)_

```java
import java.util.*;

public class Solution0344_ReverseString_Approach1 {
    public void reverseString(char[] s) {

        int start = 0;
        int end = s.length - 1;

        while(start <= end){

            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;

            start++;
            end--;
        }
    }
}
```

### 💡 Approach 2: 🔍 Clear & Simple | 🚀 Beginner-Friendly | ⚡ 100% Efficient | 🧠 Easily Explained — [`Solution0344_ReverseString_Approach2.java`](./Solution0344_ReverseString_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to reverse a string (represented as a list of characters) in-place without using extra space. The most efficient approach is to use two pointers starting from opposite ends and swap characters while moving toward the center. This avoids creating a new array and modifies the original array directly.

**Approach**

We'll use the classic two-pointer technique:
1. **Initialize pointers**: Set left pointer to start (0) and right pointer to end (len-1)
2. **Convergence loop**: Continue while left pointer is less than right pointer
3. **Character swap**: Exchange characters at left and right positions using tuple unpacking
4. **Pointer movement**: Move left pointer forward and right pointer backward
5. **Termination**: Stop when pointers meet or cross (string is fully reversed)

This approach efficiently reverses the string by swapping elements from the outside in, meeting at the center.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the string, as we visit each character exactly once during the swapping process.

- Space complexity: $$O(1)$$
  We only use a constant amount of extra space for the two pointer variables, modifying the array in-place.

_Explanation source: [original post](https://leetcode.com/problems/reverse-string/solutions/7158433/)_

```java
import java.util.*;

public class Solution0344_ReverseString_Approach2 {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;
        
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0344_ReverseString_Approach3.java`](./Solution0344_ReverseString_Approach3.java)

```java
import java.util.*;

public class Solution0344_ReverseString_Approach3 {
    public void reverseString(char[] s) {
        //Do not return anything, modify s in-place instead.
        int l = 0;
        int r = s.length - 1;
        while(l <= r) {
            char tmp = s[l];
            s[l++] = s[r];
            s[r--] = tmp;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0344_ReverseString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0344_reverse_string/java/Solution0344_ReverseString_Approach1Test.java)
- [`Solution0344_ReverseString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0344_reverse_string/java/Solution0344_ReverseString_Approach2Test.java)
- [`Solution0344_ReverseString_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0344_reverse_string/java/Solution0344_ReverseString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
