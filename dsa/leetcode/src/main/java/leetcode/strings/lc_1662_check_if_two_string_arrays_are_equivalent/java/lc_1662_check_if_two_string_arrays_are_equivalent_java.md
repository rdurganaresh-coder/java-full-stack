<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1662 — Check If Two String Arrays are Equivalent

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1662** | 🟢 Easy | Array, String | [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1.java`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1.java) · [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2.java`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2.java) · [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3.java`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two string arrays `word1` and `word2`, return __`true` _if the two arrays**represent** the same string, and _`false` _otherwise._

A string is **represented** by an array if the array elements concatenated **in order** forms the string.

**Example 1:**
    
    
    **Input:** word1 = ["ab", "c"], word2 = ["a", "bc"]
    **Output:** true
    **Explanation:**
    word1 represents string "ab" + "c" -> "abc"
    word2 represents string "a" + "bc" -> "abc"
    The strings are the same, so return true.

**Example 2:**
    
    
    **Input:** word1 = ["a", "cb"], word2 = ["ab", "c"]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** word1  = ["abc", "d", "defg"], word2 = ["abcddefg"]
    **Output:** true
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 10^3`
  * `1 <= word1[i].length, word2[i].length <= 10^3`
  * `1 <= sum(word1[i].length), sum(word2[i].length) <= 10^3`
  * `word1[i]` and `word2[i]` consist of lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1.java`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Use two pointers for each input array

---

**Solution Video**

\u25A0 Timeline of the video

`0:05` Simple way to solve this question
`1:07` Demonstrate how it works
`4:55` Coding
`8:00` Time Complexity and Space Complexity
`8:26` Step by step algorithm with my solution code

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My first goal is 10,000 (It\'s far from done \uD83D\uDE05)
Thank you for your support!

---

**Approach**

**How we think about a solution**

Simply, we can solve this question like this.

But LeetCode is coding/algorithm platform, so I will take anoter away.

Looking at the given examples, in the cases where the result is True, the order of characters from the first to the last is the same.

The difference lies in the positions of the word boundaries.

So my stragegy is

---

\u2B50\uFE0F Points

Use two pointers for each input array. One is for index of words in the input array and the other is for characters of each word.

Iterate through from the beginning. Every time we check if we reach end of word. If so, update both indices for the next word.

---

Let\'s see one by one.

`pointer1` and `pointer2` are index for each word. `idx1` and `idx` are index of character of each word.

The first characters are the same. so update `idx1` and `idx2`.

In array2, we reach end of the word, so

So now

So now we reach end of word in array1.

Now we reach end of the word in both `array1` and `array2`. update indices.

Finish iteration.

At last, if `pointer1` and `pointer2` are the same as length of input `array1` and `array2`, we should return `true`, if not, return  `false`.

---

Algorithm Step by Step:

1. **Initialization:** Initialize pointers and indices for both words (`pointer1`, `idx1`, `pointer2`, `idx2`) to 0.

2. **Iteration:** Use a while loop to iterate as long as both pointers are within the bounds of their respective word arrays (`word1` and `word2`).

3. **Character Comparison:**
   - Retrieve the current characters (`char1` and `char2`) from the words using the pointers and indices.
   - Compare the characters. If they are not equal, return `False` as the words are not equivalent.

4. **Move to Next Character:**
   - Move to the next character in the current word by incrementing `idx1` and `idx2`.

5. **Move to Next Word:**
   - Check if the end of the current word is reached for either word.
   - If the end of `word1` is reached, reset `idx1` to 0 and increment `pointer1` to move to the next word in `word1`.
   - If the end of `word2` is reached, reset `idx2` to 0 and increment `pointer2` to move to the next word in `word2`.

6. **Check End of Arrays:**
   - After the loop, check if both pointers have reached the end of their respective arrays (`len(word1)` and `len(word2)`).
   - If yes, return `True`; otherwise, return `False`.

---

**Complexity**

- Time complexity: $$O(N)$$
N is the total number of characters across both words. This is because each character is visited exactly once during the while loop.

- Space complexity: $$O(1)$$

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/solutions/4354470/video-give-me-5-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:05` How we can solve "Find Words That Can Be Formed by Characters"
`3:48` What if we have extra character when specific character was already 0 in HashMap?
`4:17` Coding
`7:45` Time Complexity and Space Complexity
`8:17` Step by step algorithm with my solution code

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/number-of-1-bits/solutions/4343578/video-give-me-5-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:03` Right shift
`1:36` Bitwise AND
`3:09` Demonstrate how it works
`6:03` Coding
`6:38` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/solutions/6097978/)_

```java
import java.util.*;

public class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1 {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        return (String.join("", word1)).equals(String.join("", word2));
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2.java`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2.java)

```java
import java.util.*;

public class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2 {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        List<Character> list1 = new ArrayList<>();
        for (String s : word1) {
            for (char c : s.toCharArray()) {
                list1.add(c);
            }
        }
        List<Character> list2 = new ArrayList<>();
        for (String s : word2) {
            for (char c : s.toCharArray()) {
                list2.add(c);
            }
        }
        if (list1.size() != list2.size()) {
            return false;
        }
        int size = list1.size();
        for (int i = 0; i < size; i++) {
            if (list1.get(i) != list2.get(i)) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3.java`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3.java)

```java
import java.util.*;

public class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3 {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int stringIndex = 0;
        int characterIndex = 0;
        int word2Length = word2.length;
        List<Integer> word2LengthList = new ArrayList<>();
        for (String s : word2) {
            word2LengthList.add(s.length());
        }
        for (String s : word1) {
            for (char c : s.toCharArray()) {
                if (stringIndex >= word2Length || 
                    c != word2[stringIndex].charAt(characterIndex)) {
                    return false;
                }
                characterIndex++;
                if (characterIndex == word2LengthList.get(stringIndex)) {
                    stringIndex++;
                    characterIndex = 0;
                }
            }
        }
        return stringIndex == word2Length;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1662_check_if_two_string_arrays_are_equivalent/java/Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1Test.java)
- [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1662_check_if_two_string_arrays_are_equivalent/java/Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2Test.java)
- [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1662_check_if_two_string_arrays_are_equivalent/java/Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
