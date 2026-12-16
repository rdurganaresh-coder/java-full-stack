<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3223 — Minimum Length of String After Operations

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3223** | 🟡 Medium | Hash Table, String, Counting | [`Solution3223_MinimumLengthOfStringAfterOperations_Approach1.java`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach1.java) · [`Solution3223_MinimumLengthOfStringAfterOperations_Approach2.java`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach2.java) · [`Solution3223_MinimumLengthOfStringAfterOperations_Approach3.java`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-length-of-string-after-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`.

You can perform the following process on `s` **any** number of times:

  * Choose an index `i` in the string such that there is **at least** one character to the left of index `i` that is equal to `s[i]`, and **at least** one character to the right that is also equal to `s[i]`.
  * Delete the **closest** occurrence of `s[i]` located to the **left** of `i`.
  * Delete the **closest** occurrence of `s[i]` located to the **right** of `i`.



Return the **minimum** length of the final string `s` that you can achieve.

**Example 1:**

**Input:** s = "abaacbcbb"

**Output:** 5

**Explanation:**  
We do the following operations:

  * Choose index 2, then remove the characters at indices 0 and 3. The resulting string is `s = "bacbcbb"`.
  * Choose index 3, then remove the characters at indices 0 and 5. The resulting string is `s = "acbcb"`.



**Example 2:**

**Input:** s = "aa"

**Output:** 2

**Explanation:**  
We cannot perform any operations, so we return the length of the original string.

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3223_MinimumLengthOfStringAfterOperations_Approach1.java`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🚀 3223. Minimum Length of String After Operations | Multiple Approaches (Python, C++, Java, JavaScript, Ruby, Go, C# Solutions)**

**🧩 Problem**

You are given a string `s`. You can perform the following operation repeatedly:
1. Choose an index `i` such that there is at least one identical character to the left **and** right of `s[i]`.
2. Remove the closest identical characters on both sides of `s[i]`.

The task is to return the **minimum length** of the string after all possible operations.

---

**💡 Intuition**

The problem boils down to efficiently handling characters' frequencies:
1. **Characters with even frequencies:** These can be fully removed in pairs.
2. **Characters with odd frequencies ≥ 3:** We remove pairs until one remains.
3. We don’t need to simulate the operations, just analyze how much of the string is left after applying these rules.

---

**🛠️ Approach 1: **One-Liner Using Counter**

- Leverage Python's `Counter` to count character frequencies.
- Add `1` for odd frequencies and `2` for even ones to get the effective length.

🔑 **Key Idea:**
Iterate through the frequency counts:

- For **odd counts**, one character remains.
- For **even counts**, all characters can be removed in pairs.

⏱️ **Complexity:**
- **Time:** O(n) for counting characters.
- **Space:** O(1) (constant space for 26 English letters).

---
**🛠️ Approach 2: **Using a Frequency Array**

- Use an array of size 26 to count occurrences of each character.
- For each character frequency:
  - If the frequency is even, add 2 to the total length.
  - If the frequency is odd, add 1 to the total length.

🔑 **Key Idea:**
Track each character's frequency:

- For even frequencies, characters can be removed in pairs.
- For odd frequencies, one character remains.

⏱️ **Complexity:**
- **Time:** O(n) for counting characters.
- **Space:** O(1) (constant space for 26 English letters).

---

**🛠️ Approach 3: **Optimized Pair Reduction**

- Count character frequencies.
- For each frequency ≥ 3, reduce pairs (`-2`) iteratively until the frequency is < 3.

🔑 **Key Idea:**
For each character:

- Subtract 2 for every removable pair until no more pairs can be removed.

⏱️ **Complexity:**
- **Time:** O(n) for counting + constant pair reductions.
- **Space:** O(1).

---

**📝 Comparison of Approaches**

| **Approach**      | **Advantages**                     | **Drawbacks**                  |
|--------------------|-------------------------------------|---------------------------------|
| **1. One-Liner**   | Compact, clean, and easy to read.  | May not be intuitive for beginners. |
| **2. Frequency Count with Odd/Even Check**  | Simple logic with efficient time complexity, easy to understand. | Requires more lines of code compared to Approach 1. |
| **3. Optimized Pair Reduction**   | Directly reduces pairs in an optimized manner. | Looping through counts with large frequencies could seem less elegant. |

---

**🏆 Conclusion**

All three approaches solve the problem efficiently. If you prefer readability, **Approach 2** is a good balance. For compact solutions, go with **Approach 1**. Meanwhile, **Approach 3** directly emphasizes pair reduction logic.

Feel free to ask questions or share improvements in the comments! 🚀

_Explanation source: [original post](https://leetcode.com/problems/minimum-length-of-string-after-operations/solutions/6271284/)_

```java
import java.util.*;

public class Solution3223_MinimumLengthOfStringAfterOperations_Approach1 {

    public int minimumLength(String s) {
        // Step 1: Count the frequency of each character in the string
        HashMap<Character, Integer> charFrequencyMap = new HashMap<>();
        for (char currentChar : s.toCharArray()) {
            charFrequencyMap.put(
                currentChar,
                charFrequencyMap.getOrDefault(currentChar, 0) + 1
            );
        }

        // Step 2: Calculate the number of characters to delete
        int deleteCount = 0;
        for (int frequency : charFrequencyMap.values()) {
            if (frequency % 2 == 1) {
                // If frequency is odd, delete all except one
                deleteCount += frequency - 1;
            } else {
                // If frequency is even, delete all except two
                deleteCount += frequency - 2;
            }
        }

        // Step 3: Return the minimum length after deletions
        return s.length() - deleteCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3223_MinimumLengthOfStringAfterOperations_Approach2.java`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach2.java)

```java
import java.util.*;

public class Solution3223_MinimumLengthOfStringAfterOperations_Approach2 {

    public int minimumLength(String s) {
        // Step 1: Initialize a frequency array to count occurrences of each character
        int[] charFrequency = new int[26];
        int totalLength = 0;

        // Step 2: Count the frequency of each character in the string
        for (char currentChar : s.toCharArray()) {
            charFrequency[currentChar - 'a']++;
        }

        // Step 3: Calculate the total length after deletions count
        for (int frequency : charFrequency) {
            if (frequency == 0) continue; // Skip characters that don't appear
            if (frequency % 2 == 0) {
                totalLength += 2; // If frequency is even, add 2 characters
            } else {
                totalLength += 1; // If frequency is odd, add 1 character
            }
        }

        // Step 4: Return the minimum length after deletions count
        return totalLength;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3223_MinimumLengthOfStringAfterOperations_Approach3.java`](./Solution3223_MinimumLengthOfStringAfterOperations_Approach3.java)

```java
import java.util.*;

public class Solution3223_MinimumLengthOfStringAfterOperations_Approach3 {

    public int minimumLength(String s) {
        int present = 0;
        int parity = 0;
        int placeValue;

        // Iterate through the string and update the present and parity bitmasks
        for (int k = 0; k < s.length(); k++) {
            // Calculate the bit position for the character
            placeValue = 1 << (s.charAt(k) - 'a');
            // Set the corresponding bit in the present bitmask
            present |= placeValue;
            // Toggle the corresponding bit in the parity bitmask
            parity ^= placeValue;
        }

        int totalLength = 0;

        // Process the present bitmask and check the parity bitmask to calculate
        // the minimum length
        while (present > 0) {
            // Clear the least significant bit in present
            placeValue = present & (present - 1);
            // If the corresponding parity bit is set, it indicates an odd
            // occurrence, so add 1
            totalLength += 2 - ((parity & (present - placeValue)) != 0 ? 1 : 0);
            present = placeValue;
        }

        return totalLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3223_MinimumLengthOfStringAfterOperations_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3223_minimum_length_of_string_after_operations/java/Solution3223_MinimumLengthOfStringAfterOperations_Approach1Test.java)
- [`Solution3223_MinimumLengthOfStringAfterOperations_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3223_minimum_length_of_string_after_operations/java/Solution3223_MinimumLengthOfStringAfterOperations_Approach2Test.java)
- [`Solution3223_MinimumLengthOfStringAfterOperations_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3223_minimum_length_of_string_after_operations/java/Solution3223_MinimumLengthOfStringAfterOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
