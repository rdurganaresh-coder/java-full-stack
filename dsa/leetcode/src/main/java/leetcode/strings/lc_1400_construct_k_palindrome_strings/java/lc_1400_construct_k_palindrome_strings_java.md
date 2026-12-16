<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1400 — Construct K Palindrome Strings

### *Strings · Hash Table, String, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1400** | 🟡 Medium | Hash Table, String, Greedy, Counting | [`Solution1400_ConstructKPalindromeStrings_Approach1.java`](./Solution1400_ConstructKPalindromeStrings_Approach1.java) · [`Solution1400_ConstructKPalindromeStrings_Approach2.java`](./Solution1400_ConstructKPalindromeStrings_Approach2.java) · [`Solution1400_ConstructKPalindromeStrings_Approach3.java`](./Solution1400_ConstructKPalindromeStrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-k-palindrome-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an integer `k`, return `true` if you can use all the characters in `s` to construct **non-empty** `k` palindrome strings or `false` otherwise.

**Example 1:**
    
    
    **Input:** s = "annabelle", k = 2
    **Output:** true
    **Explanation:** You can construct two palindromes using all characters in s.
    Some possible constructions "anna" + "elble", "anbna" + "elle", "anellena" + "b"
    

**Example 2:**
    
    
    **Input:** s = "leetcode", k = 3
    **Output:** false
    **Explanation:** It is impossible to construct 3 palindromes using all the characters of s.
    

**Example 3:**
    
    
    **Input:** s = "true", k = 4
    **Output:** true
    **Explanation:** The only possible solution is to put each character in a separate string.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1400_ConstructKPalindromeStrings_Approach1.java`](./Solution1400_ConstructKPalindromeStrings_Approach1.java)

```java
import java.util.*;

public class Solution1400_ConstructKPalindromeStrings_Approach1 {

    public boolean canConstruct(String s, int k) {
        // Handle edge cases
        if (s.length() < k) return false;
        if (s.length() == k) return true;

        // Initialize frequency array and oddCount
        int[] freq = new int[26];
        int oddCount = 0;

        // Increment the value of the index corresponding to the current character
        for (char chr : s.toCharArray()) {
            freq[chr - 'a']++;
        }

        // Count the number of characters that appear an odd number of times in s
        for (int count : freq) {
            if (count % 2 == 1) {
                oddCount++;
            }
        }

        // Return if the number of odd frequencies is less than or equal to k
        return oddCount <= k;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1400_ConstructKPalindromeStrings_Approach2.java`](./Solution1400_ConstructKPalindromeStrings_Approach2.java)

```java
import java.util.*;

public class Solution1400_ConstructKPalindromeStrings_Approach2 {

    public boolean canConstruct(String s, int k) {
        // Handle edge cases
        if (s.length() < k) return false;
        if (s.length() == k) return true;

        // Initialize oddCount as an integer bitmask
        int oddCount = 0;

        // Update the bitmask for each character in the string
        for (char chr : s.toCharArray()) {
            oddCount ^= 1 << (chr - 'a');
        }

        // Return if the number of odd frequencies is less than or equal to k
        return Integer.bitCount(oddCount) <= k;
    }
}
```

### 💡 Approach 3: ✅🔥BEATS 99%🔥 || 3 UNIQUE APPROACHES TO Construct K Palindrome Strings 💡|| CONCISE CODE ✅ — [`Solution1400_ConstructKPalindromeStrings_Approach3.java`](./Solution1400_ConstructKPalindromeStrings_Approach3.java)

#### 📝 Explanation

**💡Intuition**

The problem revolves around the frequency of characters in a string. To construct palindromes:
1. Characters with **odd frequencies** must be the centers of palindromes.
2. The number of odd frequencies determines the **minimum number of palindromes** required.
3. If the total odd frequencies ≤ `k`, the task is feasible.

---

**🔍Approach 1: Sorting and Grouping**

**Explanation**

- **Sort the String**: Group identical characters together.
- **Count Odd Frequencies**: Traverse the sorted characters, counting the ones with odd frequencies.
- **Check Feasibility**: Ensure the number of odd frequencies is ≤ `k`.

---

**💻Complexity**

- **Time Complexity**:
  $$O(n \log n)$$ — Sorting the string.

- **Space Complexity**:
  $$O(n)$$ — For storing the sorted characters.

---

**🔍Approach 2: Bitmasking**

**Explanation**

- Each character corresponds to a specific bit in a bitmask (e.g., `'a'` is the 0th bit, `'b'` is the 1st bit, etc.).
- Toggle the bits for each character in the string:
  - If a bit is `1`, it indicates an odd frequency.
  - If a bit is `0`, it indicates an even frequency.
- Count the number of `1`s in the bitmask to determine how many characters have odd frequencies.
- If the number of odd frequencies is ≤ `k`, constructing `k` palindromes is possible.

---

**💻Complexity**

- **Time Complexity**:
  $$O(n)$$ — Iterate through the string and count set bits.
- **Space Complexity**:
  $$O(1)$$ — Constant space used for the bitmask.

---

**🔍Approach 3: Using a Counter**

**Explanation**

- Count the frequency of each character in the string using a `Counter`.
- Determine how many characters have an odd frequency.
- If the number of odd frequencies is greater than `k`, constructing `k` palindromes is not possible.
- Otherwise, it is possible.

---

**💻Complexity**

- **Time Complexity**:
  $$O(n)$$ — Counting characters and calculating the number of odd frequencies.
- **Space Complexity**:
  $$O(1)$$ — Fixed space for the character count (max 26 letters for English alphabet).

---

**✅Conclusion**

---

We explored three distinct approaches to solving the "Construct K Palindrome Strings" problem. Each approach has its unique strengths and trade-offs:

1. **Approach 1: Sorting the String**
   - Simple and intuitive, but has a time complexity of \(O(n \log n)\), making it less efficient for larger inputs.

2. **Approach 2: Bitmasking**
   - Efficient in terms of space (\(O(1)\)) and time (\(O(n)\)) as we utilize bit manipulation to track character frequencies. Best for problems where we're working with small alphabets (like lowercase English letters).

3. **Approach 3: Using a Counter**
   - Very clear and easy to implement using a counter to track character frequencies. Time complexity is linear \(O(n)\) and space complexity is constant \(O(1)\) for the alphabet size.

In practice, **Approach 3 (Using a Counter)** is often the most straightforward and efficient for typical use cases, especially when combined with the simplicity of built-in data structures. However, **Approach 2 (Bitmasking)** shines when optimization is a top priority, particularly with respect to space usage.

Each approach is valid and the best one depends on the problem's constraints and the developer's familiarity with the concepts.

_Explanation source: [original post](https://leetcode.com/problems/construct-k-palindrome-strings/solutions/6262264/)_

```java
import java.util.*;

public class Solution1400_ConstructKPalindromeStrings_Approach3 {
public:
    bool canConstruct(string s, int k) {
        if (s.length() < k) return false;

        sort(s.begin(), s.end());
        int oddCount = 0;

        for (int i = 0; i < s.length(); ) {
            char current = s[i];
            int count = 0;
            while (i < s.length() && s[i] == current) {
                count++;
                i++;
            }
            if (count % 2 != 0) oddCount++;
        }

        return oddCount <= k;
    }
};
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1400_ConstructKPalindromeStrings_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1400_construct_k_palindrome_strings/java/Solution1400_ConstructKPalindromeStrings_Approach1Test.java)
- [`Solution1400_ConstructKPalindromeStrings_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1400_construct_k_palindrome_strings/java/Solution1400_ConstructKPalindromeStrings_Approach2Test.java)
- [`Solution1400_ConstructKPalindromeStrings_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1400_construct_k_palindrome_strings/java/Solution1400_ConstructKPalindromeStrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
