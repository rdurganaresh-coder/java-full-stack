<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1371 — Find the Longest Substring Containing Vowels in Even Counts

### *Bit Manipulation & Math · Hash Table, String, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1371** | 🟡 Medium | Hash Table, String, Bit Manipulation, Prefix Sum | [`Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1.java`](./Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1.java) · [`Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2.java`](./Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the string `s`, return the size of the longest substring containing each vowel an even number of times. That is, 'a', 'e', 'i', 'o', and 'u' must appear an even number of times.

**Example 1:**
    
    
    **Input:** s = "eleetminicoworoep"
    **Output:** 13
    **Explanation:** The longest substring is "leetminicowor" which contains two each of the vowels: **e** , **i** and **o** and zero of the vowels: **a** and **u**.
    

**Example 2:**
    
    
    **Input:** s = "leetcodeisgreat"
    **Output:** 5
    **Explanation:** The longest substring is "leetc" which contains two e's.
    

**Example 3:**
    
    
    **Input:** s = "bcbcbc"
    **Output:** 6
    **Explanation:** In this case, the given string "bcbcbc" is the longest because all vowels: **a** , **e** , **i** , **o** and **u** appear zero times.
    

**Constraints:**

  * `1 <= s.length <= 5 x 10^5`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1.java`](./Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Imagine you have a string and you want to find the longest chunk where every vowel (`a`, `e`, `i`, `o`, `u`) appears an even number of times. Let\'s break it down step by step with a simple approach:

**What We Do**

1. **Track Vowel Counts**: We\u2019ll keep a bitmask to track the even or odd count of each vowel. Think of this as a way to remember which vowels have been seen an odd number of times and which have been seen an even number of times.

2. **Use an Array ( Map ) for Tracking**: We\u2019ll use an array to store the first time we see each possible bitmask. This way, we can easily find the longest substring by comparing the current position with where we first saw the same bitmask before.

**How It Works**

1. **Bitmask Basics**:
   - We use a bitmask where each bit represents whether a vowel has been seen an odd number of times. For example, if the bit for `a` is set, it means `a` has been seen an odd number of times.

2. **Array Initialization**:
   - We start with an array that has 32 slots (because we have 5 vowels and we need to represent all combinations of odd/even counts for these vowels).
   - Initially, set all values to `-2` which means we haven\u2019t seen that bitmask before. Set `mapy[0]` to `-1` to handle the case where the whole substring from the start is valid.

3. **Processing the String**:
   - Loop through each character in the string.
   - Update the bitmask based on the character (toggle the corresponding bit if it\u2019s a vowel).
   - Check if we\u2019ve seen this bitmask before. If yes, calculate the length of the substring between the previous and current indices. If not, store the current index as the first occurrence of this bitmask.

4. **Finding the Longest Substring**:
   - Track the maximum length of valid substrings where all vowels appear an even number of times by comparing the lengths of valid substrings found.

**Time Complexity (TC)**

The overall time complexity of the solution is `O(n)`, where `n` is the length of the string `s`.

- **Processing Each Character**: The loop processes each character in the string exactly once, updating the bitmask and checking the array. This takes `O(n)` time.

- **Array Operations**: Accessing and updating the array `mapy` is done in constant time `O(1)` for each character.

**Space Complexity (SC)**

The space complexity is `O(1)`, which is constant space complexity.

- **Array Size**: The array `mapy` has a fixed size of 32, regardless of the input size. This size is constant and does not depend on the length of the string.

- **Other Variables**: The variables `max`, `mask`, and `prev` use constant space.

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/solutions/5784707/)_

```java
import java.util.*;

public class Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1 {

    public int findTheLongestSubstring(String s) {
        int prefixXOR = 0;
        int[] characterMap = new int[26];
        characterMap['a' - 'a'] = 1;
        characterMap['e' - 'a'] = 2;
        characterMap['i' - 'a'] = 4;
        characterMap['o' - 'a'] = 8;
        characterMap['u' - 'a'] = 16;
        int[] mp = new int[32];
        for (int i = 0; i < 32; i++) mp[i] = -1;
        int longestSubstring = 0;
        for (int i = 0; i < s.length(); i++) {
            prefixXOR ^= characterMap[s.charAt(i) - 'a'];
            if (mp[prefixXOR] == -1 && prefixXOR != 0) mp[prefixXOR] = i;
            longestSubstring = Math.max(longestSubstring, i - mp[prefixXOR]);
        }
        return longestSubstring;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2.java`](./Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2.java)

```java
import java.util.*;

public class Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2 {
    public int findTheLongestSubstring(String s) {
        char[] char_mask = {1,0,0,0,2,0,0,0,4,0,0,0,0,0,8,0,0,0,0,0,16,0,0,0,0,0};
        int crr_mask = 0, res = 0;
        int[] mask_map = new int[32];
        Arrays.fill(mask_map, -1);

        for(int i = 0; i < s.length(); i++){
            crr_mask ^= char_mask[s.charAt(i) - 'a'];
            if(crr_mask != 0 && mask_map[crr_mask] == -1){
                mask_map[crr_mask] = i;
            }
            res = Math.max(res, i - mask_map[crr_mask]);
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1371_find_the_longest_substring_containing_vowels_in_even_counts/java/Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1Test.java)
- [`Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1371_find_the_longest_substring_containing_vowels_in_even_counts/java/Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
