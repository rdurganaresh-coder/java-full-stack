<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2108 — Find First Palindromic String in the Array

### *Sliding Window & Two Pointers · Array, Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2108** | 🟢 Easy | Array, Two Pointers, String | [`Solution2108_FindFirstPalindromicStringInTheArray_Approach1.java`](./Solution2108_FindFirstPalindromicStringInTheArray_Approach1.java) · [`Solution2108_FindFirstPalindromicStringInTheArray_Approach2.java`](./Solution2108_FindFirstPalindromicStringInTheArray_Approach2.java) · [`Solution2108_FindFirstPalindromicStringInTheArray_Approach3.java`](./Solution2108_FindFirstPalindromicStringInTheArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-first-palindromic-string-in-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words`, return _the first**palindromic** string in the array_. If there is no such string, return _an**empty string** _`""`.

A string is **palindromic** if it reads the same forward and backward.

**Example 1:**
    
    
    **Input:** words = ["abc","car","ada","racecar","cool"]
    **Output:** "ada"
    **Explanation:** The first string that is palindromic is "ada".
    Note that "racecar" is also palindromic, but it is not the first.
    

**Example 2:**
    
    
    **Input:** words = ["notapalindrome","racecar"]
    **Output:** "racecar"
    **Explanation:** The first and only string that is palindromic is "racecar".
    

**Example 3:**
    
    
    **Input:** words = ["def","ghi"]
    **Output:** ""
    **Explanation:** There are no palindromic strings, so the empty string is returned.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2108_FindFirstPalindromicStringInTheArray_Approach1.java`](./Solution2108_FindFirstPalindromicStringInTheArray_Approach1.java)

```java
import java.util.*;

public class Solution2108_FindFirstPalindromicStringInTheArray_Approach1 {
    public String firstPalindrome(String[] words) {
        for (String s : words) {
            String reversed = new StringBuilder(s).reverse().toString();

            if (s.equals(reversed)) {
                return s;
            }
        }
        return "";
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2108_FindFirstPalindromicStringInTheArray_Approach2.java`](./Solution2108_FindFirstPalindromicStringInTheArray_Approach2.java)

```java
import java.util.*;

public class Solution2108_FindFirstPalindromicStringInTheArray_Approach2 {
    private boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;
        
        while (start <= end) {
            // Return false if the characters are not the same.
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            
            start++;
            end--;
        }
        
        return true;
    }
    
    public String firstPalindrome(String[] words) {
        for (String s : words) {
            if (isPalindrome(s)) {
                return s;
            }
        }
        
        return "";
    }
}
```

### 💡 Approach 3: Beat 100% || 2 Simple Solution || C++ || Java || Python || With Explanation — [`Solution2108_FindFirstPalindromicStringInTheArray_Approach3.java`](./Solution2108_FindFirstPalindromicStringInTheArray_Approach3.java)

#### 📝 Explanation

**Objective**: Find the first palindrome in a vector of strings.
**Method 1**

**Explanation**
1. **For Loop**: Iterates through each string in the vector.

2. **String Reversal**: Reverses the string using the `reverse()` function.

3. **Palindrome Check**: Compares the reversed string with the original.

4. **Result Handling**: Returns the first palindrome or an empty string.

**Time Complexity-O(n⋅max_len)**
**n= size of vector**
**max_len=max len of the string**

**Method 2**

**Explanation**

1. **Function - firstPalindrome**: Returns the first palindrome found in the vector.

2. **Function - isPalindrome**: Checks if a string is a palindrome.

3. **Checking Palindrome in Loop**: Calls "isPalindrome" for each word in the vector.

4. **Result Handling**: Returns the first palindrome found, or an empty string if none exists or the vector is empty.

**Time Complexity-O(n⋅max_len)**
**n= size of vector**
**max_len=max len of the string**

_Explanation source: [original post](https://leetcode.com/problems/find-first-palindromic-string-in-the-array/solutions/4717844/)_

```java
import java.util.*;

public class Solution2108_FindFirstPalindromicStringInTheArray_Approach3 {
    public static String firstPalindrome(String[] words) {
        for (String word : words) {
            StringBuilder reversed = new StringBuilder(word).reverse();
            if (word.equals(reversed.toString())) {
                return word;
            }
        }
        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2108_FindFirstPalindromicStringInTheArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2108_find_first_palindromic_string_in_the_array/java/Solution2108_FindFirstPalindromicStringInTheArray_Approach1Test.java)
- [`Solution2108_FindFirstPalindromicStringInTheArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2108_find_first_palindromic_string_in_the_array/java/Solution2108_FindFirstPalindromicStringInTheArray_Approach2Test.java)
- [`Solution2108_FindFirstPalindromicStringInTheArray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2108_find_first_palindromic_string_in_the_array/java/Solution2108_FindFirstPalindromicStringInTheArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
