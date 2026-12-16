<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1624 — Largest Substring Between Two Equal Characters

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1624** | 🟢 Easy | Hash Table, String | [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1.java`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1.java) · [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2.java`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2.java) · [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach3.java`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-substring-between-two-equal-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the length of the longest substring between two equal characters, excluding the two characters._ If there is no such substring return `-1`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "aa"
    **Output:** 0
    **Explanation:** The optimal substring here is an empty substring between the two 'a's.

**Example 2:**
    
    
    **Input:** s = "abca"
    **Output:** 2
    **Explanation:** The optimal substring here is "bc".
    

**Example 3:**
    
    
    **Input:** s = "cbzxy"
    **Output:** -1
    **Explanation:** There are no characters that appear twice in s.
    

**Constraints:**

  * `1 <= s.length <= 300`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1.java`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---
**Approaches**

(Also explained in the code)

**Approach 1(Brute Force)**

1. The function initializes a variable `ans` to `-1`. This variable will store the maximum distance found between two equal characters in the string.
1. It uses two nested loops to iterate through the string characters. The outer loop starts from the first character and moves to the end of the string.
1. For each character in the string (`s[left]`), the inner loop checks subsequent characters (`s[right]`) to see if any of them match the character at `s[left]`.
1. If a matching character is found at position `right`, it calculates the distance between the matching characters using (`right - left - 1`) and updates the `ans` variable to store the maximum distance found so far.
1. The function continues to explore all possible pairs of equal characters, updating `ans` whenever it finds a pair with a greater distance.

**Complexity**

- Time complexity:
   $$O(n^2)$$

- Space complexity:
   $$O(1)$$

**Approach 2(With Maps)**

1. The function initializes an unordered map `firstIndex`, where the keys are characters from the string `s`, and the values are the indices (positions) of their first occurrences.
1. It also initializes `ans` as `-1`, which will store the maximum distance between equal characters found in the string.
1. The function iterates through each character in the string using a loop.
1. For each character `s[i]`, it checks if `s[i]` exists in the firstIndex map. If it does:
    - It calculates the distance between the current index `i` and the index of the first occurrence of `s[i]` stored in `firstIndex[s[i]]`.
    - It updates `ans` with the maximum of its current value and the calculated distance (`i - firstIndex[s[i]] - 1`).
1. If the character `s[i]` is not found in the `firstIndex` map, it means it\'s encountered for the first time, so it adds it to the map with its index `i`.
1. Finally, the function returns the maximum distance (`ans`) found between two equal characters in the input string. If no equal characters are found or there\'s only one occurrence of a character, the function returns `-1`.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(1)$$

**Approach 3(Using Array)**

1. It  initializes ans as `-1`, which will store the maximum distance between equal characters found in the string.
1. The function iterates through each character in the string using a loop.
1. For each character `s[i]`, it converts the character to an index in the range 0-25 by subtracting `a` from it (`s[i] - \'a\'`). This index is used to access positions in `v1` and `v2` for that specific character.
1. If the first occurrence of the character is encountered (`v1[temp] == -1`), it records its index `i` in `v1[temp]`.
1. If a subsequent occurrence of the same character is encountered, it records its index `i` in `v2[temp]` and calculates the distance between the current occurrence and the first occurrence of the character (`v2[temp] - v1[temp] - 1`). It updates `ans` with the maximum of its current value and the calculated distance.
1. The function continues to iterate through the string, updating the indices in `v1` and `v2` for each character encountered and updating `ans` whenever it finds a pair of equal characters with a greater distance between them.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(1)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/largest-substring-between-two-equal-characters/solutions/4480466/)_

```java
import java.util.*;

public class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1 {
    public int maxLengthBetweenEqualCharacters(String s) {
        int ans = -1;
        for (int left = 0; left < s.length(); left++) {
            for (int right = left + 1; right < s.length(); right++) {
                if (s.charAt(left) == s.charAt(right)) {
                    ans = Math.max(ans, right - left - 1);
                }
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2.java`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2.java)

```java
import java.util.*;

public class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2 {
    public int maxLengthBetweenEqualCharacters(String s) {
        Map<Character, Integer> firstIndex = new HashMap();
        int ans = -1;
        
        for (int i = 0; i < s.length(); i++) {
            if (firstIndex.containsKey(s.charAt(i))) {
                ans = Math.max(ans, i - firstIndex.get(s.charAt(i)) - 1);
            } else {
                firstIndex.put(s.charAt(i), i);
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach3.java`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach3.java)

```java
import java.util.*;

/*---------------------------
  Time Complexity: O(n)
  Space Complexity: O(1)
-----------------------------*/  
public class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach3 {
    public int maxLengthBetweenEqualCharacters(String s) {
        Map<Character, Integer> char_index = new HashMap<>();
        int res = -1;

        for(int i = 0; i < s.length(); i++){
            if(char_index.containsKey(s.charAt(i))){
                res = Math.max(res, i - char_index.get(s.charAt(i)) - 1);
            }
            else
                char_index.put(s.charAt(i), i);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1624_largest_substring_between_two_equal_characters/java/Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1Test.java)
- [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1624_largest_substring_between_two_equal_characters/java/Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2Test.java)
- [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1624_largest_substring_between_two_equal_characters/java/Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
