<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1805 — Number of Different Integers in a String

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1805** | 🟢 Easy | Hash Table, String | [`Solution1805_NumberOfDifferentIntegersInAString.java`](./Solution1805_NumberOfDifferentIntegersInAString.java) | [Open Problem](https://leetcode.com/problems/number-of-different-integers-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` that consists of digits and lowercase English letters.

You will replace every non-digit character with a space. For example, `"a123bc34d8ef34"` will become `" 123 34 8 34"`. Notice that you are left with some integers that are separated by at least one space: `"123"`, `"34"`, `"8"`, and `"34"`.

Return _the number of**different** integers after performing the replacement operations on _`word`.

Two integers are considered different if their decimal representations **without any leading zeros** are different.

**Example 1:**
    
    
    **Input:** word = "a _123_ bc _34_ d _8_ ef _34_ "
    **Output:** 3
    **Explanation:** The three different integers are "123", "34", and "8". Notice that "34" is only counted once.
    

**Example 2:**
    
    
    **Input:** word = "leet _1234_ code _234_ "
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** word = "a _1_ b _01_ c _001_ "
    **Output:** 1
    **Explanation:** The three integers "1", "01", and "001" all represent the same integer because
    the leading zeros are ignored when comparing their decimal values.
    

**Constraints:**

  * `1 <= word.length <= 1000`
  * `word` consists of digits and lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution1805_NumberOfDifferentIntegersInAString.java`](./Solution1805_NumberOfDifferentIntegersInAString.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The Problem**

Imagine you have a mixed bag of letters and numbers (a string). Our job is to fish out all the different numbers from that bag and count how many *unique* ones we found. The catch?  Numbers can have leading zeros (like "007"), and we only want to count "7" once. Think of it like sorting your candy stash after Halloween – you only care about the different types, not how many of each you have! 🍬

**Code Breakdown, Line by Line 🚶‍♀️**

**Step-by-Step Example: Let's Walk Through It! 👣**

Let's say `word = "a123bc000123d"`.  Here's how the code would work, step by step:

| i | c     | currNumB     | currNum | numWz | set                               |
|---|-------|---------------|---------|-------|-----------------------------------|
| 0 | 'a'   |               |         |       | {}                                |
| 1 | '1'   | "1"           |         |       |                                   |
| 2 | '2'   | "12"          |         |       |                                   |
| 3 | '3'   | "123"         | "123"   |       |                                   |
| 4 | 'b'   |               |         |       |                                   |
| 5 | 'c'   |               |         |       |                                   |
| 6 | '0'   | "0"           |         |       |                                   |
| 7 | '0'   | "00"          |         |       |                                   |
| 8 | '0'   | "000"         |         |       |                                   |
| 9 | '1'   | "0001"        | "0001"  | "1"   | {1}                               |
| 10| '2'   | "00012"       |         |       |                                   |
| 11| '3'   | "000123"      | "123"   |       |                                   |
| 12| 'd'   |               |         |       |                                   |
|   |       |               |         |       | {1, 123}                          |

**Final Result: 2** (The set contains `1` and `123`, so we have 2 unique numbers)

**Time and Space Complexity**

*   **Time Complexity: O(N\*M)**  where N is the length of the input string 'word', and M is the maximum length of the number substrings.
    *   Think of it like this: We walk through the word *once* (the outer loop, O(N)). For each potential number, we might look at multiple digits (the inner while loop, O(M)). In the worst case, we might have a very long number.
*   **Space Complexity: O(K)**  where K is the number of unique numbers found in the string.
    *   We use a `HashSet` to store the unique numbers. The space used by the set will depend on how many distinct numbers there are.  If we have a string full of different numbers, the set will grow.

**Actions**

Here's the overall plan of attack:

1.  **Initialization:** Set up a `HashSet` to store unique numbers and a temporary string builder to store current number..
2.  **Iterate through the string:** Go through the input string, character by character.
3.  **Identify numbers:** When you find a digit, start building a number.
4.  **Remove leading zeros:**  Clean up the number by removing any leading zeros.
5.  **Add to the set:** Add the cleaned-up number to the set (as a `BigInteger`).
6.  **Repeat:** Continue until you've processed the entire string.
7.  **Return the count:** Return the size of the set – that's your answer!

_Explanation source: [original post](https://leetcode.com/problems/number-of-different-integers-in-a-string/solutions/7023278/)_

```java
import java.util.*;

import java.math.BigInteger; // Import the BigInteger class - we'll need it for potentially large numbers

public class Solution1805_NumberOfDifferentIntegersInAString {
    public int numDifferentIntegers(String word) {
        Set<BigInteger> set = new HashSet<>(); // 👵🏼 We create a set to store the unique numbers. A set is like a special container that only holds one of each item (no duplicates!). We use BigInteger because our numbers might be huge.
        String currNum = ""; // This variable will hold the current number we're building as we go through the string.

        for (int i = 0; i < word.length(); i++) { // 🚶‍♀️ We start a loop that goes through each character in the input string 'word'.
            char c = word.charAt(i); // We grab the current character and call it 'c'.
            StringBuilder currNumB = new StringBuilder(); // We initialize string builder to store the number.
            
            while (i < word.length() && Character.isDigit(c)) { // 🤓 This is the core! While we're still within the string *and* the current character 'c' is a digit (0-9)...
                currNumB.append(c); // ...we add the digit to our current number ('currNum').
                i++; if (i < word.length()) c = word.charAt(i); // We move to the next character in the string. It is to prevent errors.
            }
            currNum = currNumB.toString(); //Convert the number builder to string to replace the first zero.
            
            if (!currNum.isEmpty()) { // If we actually found a number (it's not empty)...
                String numWz = currNum.replaceFirst("^0+", ""); // We remove leading zeros from our string, so "007" becomes "7". This is the secret sauce to make sure we only count "7" once.
                if (numWz.isEmpty()) { // If after removing the zeros the string is empty it means the string was "0000"
                    set.add(BigInteger.ZERO); // if after removing the zeros the string is "" we add the number zero
                } else {
                    set.add(new BigInteger(numWz)); // We convert the cleaned-up number (as a string) into a BigInteger (because numbers can be big), and we add it to our set.
                }
                currNum = ""; // Reset currNum for the next number.
            }
        }

        return set.size(); // Finally, we return the size of the set. This tells us how many unique numbers we found.  Ta-da! 🎉
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1805_NumberOfDifferentIntegersInAStringTest.java`](../../../../../../test/java/leetcode/strings/lc_1805_number_of_different_integers_in_a_string/java/Solution1805_NumberOfDifferentIntegersInAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
