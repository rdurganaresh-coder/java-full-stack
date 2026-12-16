<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2840 — Check if Strings Can be Made Equal With Operations II

### *Strings · Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2840** | 🟡 Medium | Hash Table, String, Sorting | [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1.java`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1.java) · [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2.java`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2.java) · [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3.java`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s1` and `s2`, both of length `n`, consisting of **lowercase** English letters.

You can apply the following operation on **any** of the two strings **any** number of times:

  * Choose any two indices `i` and `j` such that `i < j` and the difference `j - i` is **even** , then **swap** the two characters at those indices in the string.



Return `true` _if you can make the strings_`s1` _and_`s2` _equal, and_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s1 = "abcdba", s2 = "cabdab"
    **Output:** true
    **Explanation:** We can apply the following operations on s1:
    - Choose the indices i = 0, j = 2. The resulting string is s1 = "cbadba".
    - Choose the indices i = 2, j = 4. The resulting string is s1 = "cbbdaa".
    - Choose the indices i = 1, j = 5. The resulting string is s1 = "cabdab" = s2.
    

**Example 2:**
    
    
    **Input:** s1 = "abe", s2 = "bea"
    **Output:** false
    **Explanation:** It is not possible to make the two strings equal.
    

**Constraints:**

  * `n == s1.length == s2.length`
  * `1 <= n <= 10^5`
  * `s1` and `s2` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1.java`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1.java)

```java
import java.util.*;

public class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1 {

    public boolean checkStrings(String s1, String s2) {
        int[] count = new int[256];

        for (int i = 0; i < s1.length(); i++) {
            int offset = (i & 1) << 7;
            count[offset + s1.charAt(i)]++;
            count[offset + s2.charAt(i)]--;
        }

        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
```

### 💡 Approach 2: Solved using frequency counting without sorting  |video solution available — [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2.java`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Steps:
1. j-i should be even that means we can swap 0,2,4.. and 1,3,5 ... values with each other and we can swap them at any index that means we can swap same parity elements independently
2. now to make s1=s2 we should have same elements at even positions and same elements at odd positions

**Please upvote if you get the solution**

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/solutions/7712116/)_

```java
import java.util.*;

public class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2 {
    public boolean checkStrings(String s1, String s2) {
        int[] even = new int[26];
        int[] odd = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            if (i % 2 == 0) {
                even[s1.charAt(i) - 'a']++;
                even[s2.charAt(i) - 'a']--;
            } else {
                odd[s1.charAt(i) - 'a']++;
                odd[s2.charAt(i) - 'a']--;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (even[i] != 0 || odd[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
```

### 💡 Approach 3: All Approaches Explained | Brute Force → Optimal | Parity & Counting — [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3.java`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3.java)

#### 📝 Explanation

**Approach 1: Sorting by Parity (Brute Force)**

**Intuition**

The core idea relies on a simple mathematical observation about the operation: we can only swap characters at indices `i` and `j` if `j - i` is an even number.
If the difference between two numbers is even, it means they share the same parity—they are either both even or both odd.

This means a character at an even index can only ever be swapped with another character at an even index. The same goes for odd indices. The strings act as two completely independent sets of characters! So, the simplest way to check if `s1` can become `s2` is to extract all the characters at even indices, sort them, and see if they match. Then do the exact same thing for the odd indices.

**Step-by-Step Walkthrough**

**Complexity**

- Time complexity:
$O(N \log N)$

- Space complexity:
$$O(N)$$

**Approach 2: Double Frequency Arrays (Better)**

**Intuition**

Do we actually need to sort the characters? No! To know if two collections of characters are identical (a valid anagram), we just need to know if the count (frequency) of each character is the exact same.

Since the problem explicitly states the strings consist of only lowercase English letters, we can use fixed-size integer arrays of length 26 to act as lightning-fast hash maps. We'll count the frequencies of characters at even indices and odd indices separately for both `s1` and `s2`, and then just check if our frequency arrays match.

**Step-by-Step Walkthrough**

**Complexity**

- Time complexity:
$O(N)$

- Space complexity:
$O(1)$

**Approach 3: Single Pass Array Optimization (Optimal)**

**Intuition**

We can squeeze even more efficiency out of our frequency array approach. Instead of keeping completely separate tracking arrays for `s1` and `s2`, we can use a single "balance" array for even indices, and one for odd indices.

When we encounter a character in `s1`, we increment its tally. When we encounter a character in `s2`, we decrement its tally. If the strings can be made equal, then every character added by `s1` will be perfectly cancelled out by a character subtracted by `s2`, leaving the final arrays completely filled with zeros.

**Step-by-Step Walkthrough**

**Complexity**

- Time complexity:
$O(N)$

- Space complexity:
$O(1)$

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/solutions/7717167/)_

```java
import java.util.*;

public class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3 {
    public boolean checkStrings(String s1, String s2) {
        int n = s1.length();
        StringBuilder s1Even = new StringBuilder(), s1Odd = new StringBuilder();
        StringBuilder s2Even = new StringBuilder(), s2Odd = new StringBuilder();
        
        // Extract characters
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                s1Even.append(s1.charAt(i));
                s2Even.append(s2.charAt(i));
            } else {
                s1Odd.append(s1.charAt(i));
                s2Odd.append(s2.charAt(i));
            }
        }
        
        // Convert to arrays to sort
        char[] e1 = s1Even.toString().toCharArray();
        char[] e2 = s2Even.toString().toCharArray();
        char[] o1 = s1Odd.toString().toCharArray();
        char[] o2 = s2Odd.toString().toCharArray();
        
        Arrays.sort(e1); Arrays.sort(e2);
        Arrays.sort(o1); Arrays.sort(o2);
        
        return Arrays.equals(e1, e2) && Arrays.equals(o1, o2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2840_check_if_strings_can_be_made_equal_with_operations_ii/java/Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1Test.java)
- [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2840_check_if_strings_can_be_made_equal_with_operations_ii/java/Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2Test.java)
- [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2840_check_if_strings_can_be_made_equal_with_operations_ii/java/Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
