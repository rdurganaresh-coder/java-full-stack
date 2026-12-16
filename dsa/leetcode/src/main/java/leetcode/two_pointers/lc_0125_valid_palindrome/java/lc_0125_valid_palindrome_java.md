<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #125 — Valid Palindrome

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#125** | 🟢 Easy | Two Pointers, String | [`Solution0125_ValidPalindrome_Approach1.java`](./Solution0125_ValidPalindrome_Approach1.java) · [`Solution0125_ValidPalindrome_Approach2.java`](./Solution0125_ValidPalindrome_Approach2.java) · [`Solution0125_ValidPalindrome_Approach3.java`](./Solution0125_ValidPalindrome_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A phrase is a **palindrome** if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` _if it is a**palindrome** , or _`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s = "A man, a plan, a canal: Panama"
    **Output:** true
    **Explanation:** "amanaplanacanalpanama" is a palindrome.
    

**Example 2:**
    
    
    **Input:** s = "race a car"
    **Output:** false
    **Explanation:** "raceacar" is not a palindrome.
    

**Example 3:**
    
    
    **Input:** s = " "
    **Output:** true
    **Explanation:** s is an empty string "" after removing non-alphanumeric characters.
    Since an empty string reads the same forward and backward, it is a palindrome.
    

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `s` consists only of printable ASCII characters.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Transforming the input string — [`Solution0125_ValidPalindrome_Approach1.java`](./Solution0125_ValidPalindrome_Approach1.java)

#### 📝 Explanation

**Intuition**

Transforming the input string.

---

**Solution Video Link**

**[⭐️ Valid Palindrome video is available from here](https://youtu.be/Q5qiN_Dx4Qs)**

Thank you for your support!

---

**Approach**

Simply, We change each alphabet character into lowercase and connect them.

Then, we use two pointers and itrate through from beginning and the last.

If two characters are the same, move both pointers to next, if not, we will return false immediately.

In the end left is greater than right, we stop itretation.

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Bonus**

For Python users, what if we can't use `isalnum` in real interview? In that case, we can use `regular expression`.

⭐️ Point1

`[^a-zA-Z0-9]` is a regular expression pattern that matches any single character except for those in the range `a-z`, `A-Z`, or `0-9`. In other words, it matches all characters except alphabets and numbers.

If a matching character is found, we will replace it with an empty string.

⭐️ Point2

We can reverse the string with `s[::-1]`.

Actually, you can use it for the first solution.

Thank you for reading!

---

Thank you for reading my post.

---

**Other Palindrome video**

**[⭐️ 9. Palindrome Number is available from here](https://youtu.be/CijisxopxqM)**

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome/solutions/6170976/)_

```java
import java.util.*;

public class Solution0125_ValidPalindrome_Approach1 {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;        
    }
}
```

### 💡 Approach 2: Clean & Simple ✨ | Efficient ⚡ | Beginner-Friendly 👶 | Easy Explanation 🧠 — [`Solution0125_ValidPalindrome_Approach2.java`](./Solution0125_ValidPalindrome_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if a string is a palindrome after removing non-alphanumeric characters and converting to lowercase. We need to filter out spaces, punctuation, and other special characters, then check if the cleaned string reads the same forwards and backwards.

**Approach**

We'll use a filtration and comparison strategy:
1. **Character filtering**: Iterate through each character and keep only alphanumeric ones
2. **Case normalization**: Convert uppercase letters to lowercase for consistent comparison
3. **String building**: Construct a cleaned version containing only normalized alphanumeric characters
4. **Palindrome check**: Compare the cleaned string with its reverse using slicing
5. **Boolean result**: Return true if they match, false otherwise

This approach handles all the preprocessing requirements before performing the actual palindrome verification.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the input string, for character processing and string reversal.

- Space complexity: $$O(n)$$
  We create a new cleaned string that could be up to n characters long in the worst case.

**Code (Efficient)**

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome/solutions/7197820/)_

```java
import java.util.*;

public class Solution0125_ValidPalindrome_Approach2 {
    public boolean isPalindrome(String s) {
        StringBuilder newStr = new StringBuilder();
        for (char i : s.toCharArray()) {
            if (Character.isLetterOrDigit(i)) {
                newStr.append(Character.toLowerCase(i));
            }
        }
        int l = 0, r = newStr.length() - 1;
        while (l < r) {
            if (newStr.charAt(l++) != newStr.charAt(r--)) return false;
        }
        return true;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0125_ValidPalindrome_Approach3.java`](./Solution0125_ValidPalindrome_Approach3.java)

```java
import java.util.*;

public class Solution0125_ValidPalindrome_Approach3 {
    public boolean isPalindrome(String s) {
            
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            
            Character start = s.charAt(i);
            Character end = s.charAt(j);
            
            if (!Character.isLetterOrDigit(start)) {
                i++;
                continue;
            }
            
            if (!Character.isLetterOrDigit(end)) {
                j--;
                continue;
            }
            
            if (Character.toLowerCase(start) != Character.toLowerCase(end)) {
                return false;
            }
            
            i++;
            j--;    
        }
        
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0125_ValidPalindrome_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0125_valid_palindrome/java/Solution0125_ValidPalindrome_Approach1Test.java)
- [`Solution0125_ValidPalindrome_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0125_valid_palindrome/java/Solution0125_ValidPalindrome_Approach2Test.java)
- [`Solution0125_ValidPalindrome_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0125_valid_palindrome/java/Solution0125_ValidPalindrome_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
