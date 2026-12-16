<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #28 — Find the Index of the First Occurrence in a String

### *Sliding Window & Two Pointers · Two Pointers, String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#28** | 🟢 Easy | Two Pointers, String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm | [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1.java`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1.java) · [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2.java`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2.java) · [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3.java`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

**Example 1:**
    
    
    **Input:** haystack = "sadbutsad", needle = "sad"
    **Output:** 0
    **Explanation:** "sad" occurs at index 0 and 6.
    The first occurrence is at index 0, so we return 0.
    

**Example 2:**
    
    
    **Input:** haystack = "leetcode", needle = "leeto"
    **Output:** -1
    **Explanation:** "leeto" did not occur in "leetcode", so we return -1.
    

**Constraints:**

  * `1 <= haystack.length, needle.length <= 10^4`
  * `haystack` and `needle` consist of only lowercase English characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Think as a sliding window | code like a pro | 🚀 Beats 100% — [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1.java`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1.java)

#### 📝 Explanation

**Approach**

**I can solve it using substrings. But can I do it without using substrings? Just by iterating the loop manually?**
This thinking introduced me to use some kind of sliding window approach.
When, the characters are equal, increase the window. When they are not, reinitialize the window from the immediate next index of the previous window's start.

`haystack = "mississippi", needle = "issip"`

The window matching will start from first "i". Then it will proceed.
Matching:

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(N*M)$$
N is the length of haystack, M is the length of needle. In worst case, the `haystack.charAt(i)==needle.charAt(nIndex)` comparison runs for **M-1** times. Where the last character of the **needle** mismatch.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
Well, guess what! We haven't performed `substring.equals()` or any other operation. The space complexity is really good in a sense.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/solutions/3250360/)_

```java
import java.util.*;

public class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1 {
    public int strStr(String haystack, String needle) {
        int hLen = haystack.length();
        int nLen = needle.length();
        int nIndex = 0;
        for(int i=0; i<hLen; i++){
            // as long as the characters are equal, increment needleIndex
            if(haystack.charAt(i)==needle.charAt(nIndex)){
                nIndex++;
            }
            else{
                // start from the next index of previous start index
                i=i-nIndex;
                // needle should start from index 0
                nIndex=0;
            }
            // check if needleIndex reached needle length
            if(nIndex==nLen){
                // return the first index
                return i-nLen+1;
            }
        }
        return -1;
    }
}
```

### 💡 Approach 2: 【Video】Slicing approach — [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2.java`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2.java)

#### 📝 Explanation

**Intuition**

Slice a string of haystack.

---

**Solution Video**

**[⭐️ 28. Find the Index of the First Occurrence in a String video is available from here](https://youtu.be/lnTAVa8A7XI)**

Thank you for your support!

---

**Approach**

Problem here is that we don't know where to start. That's why we iterate through all characters one by one.

We start from index `0`.

My strategy is to check a part of string. Formula for the part is

---

⭐️ Points

Why?

That's because we need to find a part of string which is length `3`, since length of needle is `3`.

One more important thing is that in Python ending number is not included. If current index is `0`, slicing range should be from index `0` to index  `2` in this case.

---

Let's see how it works!

Easy!😄
Let's see solution codes and step by step algorithm!

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n * m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Check Lengths**:
    - Before proceeding with the search, the function checks if the length of `haystack` is less than the length of `needle`.
    - If `haystack` is shorter, it's impossible for `needle` to be found within `haystack`, so the function returns `-1` immediately.

2. **Loop Through `haystack`**:
    - The function uses a `for` loop to iterate through `haystack`.
    - The loop runs from the beginning of `haystack` to the point where the remaining substring is at least as long as `needle`.
    - This is achieved by setting the loop condition to `range(len(haystack) - len(needle) + 1)`, ensuring that we do not run out of characters to compare.

3. **Compare Substrings**:
    - Inside the loop, a substring of `haystack` starting at the current index `i` and of length equal to `needle` is extracted and compared to `needle`.
    - If they match, the function returns the current index `i`, which is the starting position of the first occurrence of `needle` in `haystack`.

4. **Return -1 if Not Found**:
    - If the loop completes without finding a match, the function returns `-1`.
    - This indicates that `needle` was not found in `haystack`.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**⭐️ My Recent Video**

**[54. Spiral Matrix is available from here](https://youtu.be/RSjo4A8WfQ8)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/solutions/6750826/)_

```java
import java.util.*;

public class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2 {
    public int strStr(String haystack, String needle) {
        if (haystack.length() < needle.length()) {
            return -1;
        }
        
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            if (haystack.substring(i, i + needle.length()).equals(needle)) {
                return i;
            }
        }
        
        return -1;        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3.java`](./Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3.java)

```java
import java.util.*;

// Solution One
public class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3 {
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty()) {
            return 0;
        }
        int[] lps = new int[needle.length()];

        int prevLPS = 0, i = 1;
        while (i < needle.length()) {
            if (needle.charAt(i) == needle.charAt(prevLPS)) {
                lps[i] = ++prevLPS;
                i++;
            } else {
                if (prevLPS == 0) {
                    lps[i] = 0;
                    i++;
                } else {
                    prevLPS = lps[prevLPS - 1];
                }
            }
        }

        int j = 0;  // ptr for needle
        for (i = 0; i < haystack.length(); ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
            } else {
                if (j == 0) {
                    i++;
                } else {
                    j = lps[j - 1];
                }
            }
            if (j == needle.length()) {
                return i - j;
            }
        }
        return -1;
    }
}

// Solution Two (Linear search using indexOf method for arrays)
class Solution {
    public int strStr(String haystack, String needle) {
        int result = 0;
        if (haystack.length() <= 0 && needle.length() > 0) return -1;
        if (haystack.length() != 0) {
            int occurence = haystack.indexOf(needle);
            if (occurence == -1) 
                return occurence;
            result = occurence;
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0028_find_the_index_of_the_first_occurrence_in_a_string/java/Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1Test.java)
- [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0028_find_the_index_of_the_first_occurrence_in_a_string/java/Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2Test.java)
- [`Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0028_find_the_index_of_the_first_occurrence_in_a_string/java/Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
