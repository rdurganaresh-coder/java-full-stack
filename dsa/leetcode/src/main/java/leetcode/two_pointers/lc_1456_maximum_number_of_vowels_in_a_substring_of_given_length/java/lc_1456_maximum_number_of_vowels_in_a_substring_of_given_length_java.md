<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1456 — Maximum Number of Vowels in a Substring of Given Length

### *Sliding Window & Two Pointers · String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1456** | 🟡 Medium | String, Sliding Window | [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1.java`](./Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1.java) · [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2.java`](./Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an integer `k`, return _the maximum number of vowel letters in any substring of_`s` _with length_`k`.

**Vowel letters** in English are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

**Example 1:**
    
    
    **Input:** s = "abciiidef", k = 3
    **Output:** 3
    **Explanation:** The substring "iii" contains 3 vowel letters.
    

**Example 2:**
    
    
    **Input:** s = "aeiou", k = 2
    **Output:** 2
    **Explanation:** Any substring of length 2 contains 2 vowels.
    

**Example 3:**
    
    
    **Input:** s = "leetcode", k = 3
    **Output:** 2
    **Explanation:** "lee", "eet" and "ode" contain 2 vowels.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `1 <= k <= s.length`

---

## ☕ Java Solutions

### 💡 Approach 1: ✔️ Easiest Solution ✔️ | 🔥 Sliding Window 🔥| — [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1.java`](./Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1.java)

#### 📝 Explanation

**Intuition**

We want to find the maximum number of vowels in any continuous substring of length k. Instead of checking every possible substring (which would be slow), we use a sliding window to efficiently track vowels as we move through the string.

**Approach**

1. Initialize maxVowels, left, vowel as 0 first.
2. Iterate through the string:
 * If current character is a vowel, increment vowel.
 * If size of the window becomes k, update the maxVowel as maximum of the vowel and maxVowel.
 * If first character is vowel, decrement vowel and increment left.
3. return maxVowel.
**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/solutions/6512218/)_

```java
import java.util.*;

public class Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1 {
    public boolean isVowel(char c){
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    public int maxVowels(String s, int k) {
        int maxVowel=0;
        int left=0;
        int vowel=0;
        for(int right=0;right<s.length();right++){
            if(isVowel(s.charAt(right)))vowel++;
            if((right-left+1) == k){
                maxVowel=Math.max(maxVowel,vowel);
                if(isVowel(s.charAt(left)))vowel--;
                left++;
            }
        }
        return maxVowel;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2.java`](./Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2.java)

```java
import java.util.*;

public class Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2 {
    public int maxVowels(String s, int k) {
        Set<Character> set = new HashSet<>();
        Collections.addAll(set, 'a', 'e', 'i', 'o', 'u');

        int l=0, cnt=0, res=0;

        for(int r=0; r<s.length(); r++){
            cnt += set.contains(s.charAt(r))?1:0;
            if(r-l+1 > k){
                cnt -= set.contains(s.charAt(l))?1:0;
                l++;
            }
            res = Math.max(res, cnt);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1456_maximum_number_of_vowels_in_a_substring_of_given_length/java/Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1Test.java)
- [`Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1456_maximum_number_of_vowels_in_a_substring_of_given_length/java/Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
