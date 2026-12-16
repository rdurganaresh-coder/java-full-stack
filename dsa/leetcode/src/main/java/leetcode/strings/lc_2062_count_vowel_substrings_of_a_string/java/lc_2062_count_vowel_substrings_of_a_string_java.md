<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2062 — Count Vowel Substrings of a String

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2062** | 🟢 Easy | Hash Table, String | [`Solution2062_CountVowelSubstringsOfAString.java`](./Solution2062_CountVowelSubstringsOfAString.java) | [Open Problem](https://leetcode.com/problems/count-vowel-substrings-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **substring** is a contiguous (non-empty) sequence of characters within a string.

A **vowel substring** is a substring that **only** consists of vowels (`'a'`, `'e'`, `'i'`, `'o'`, and `'u'`) and has **all five** vowels present in it.

Given a string `word`, return _the number of**vowel substrings** in_ `word`.

**Example 1:**
    
    
    **Input:** word = "aeiouu"
    **Output:** 2
    **Explanation:** The vowel substrings of word are as follows (underlined):
    - "**_aeiou_** u"
    - "**_aeiouu_** "
    

**Example 2:**
    
    
    **Input:** word = "unicornarihan"
    **Output:** 0
    **Explanation:** Not all 5 vowels are present, so there are no vowel substrings.
    

**Example 3:**
    
    
    **Input:** word = "cuaieuouac"
    **Output:** 7
    **Explanation:** The vowel substrings of word are as follows (underlined):
    - "c** _uaieuo_** uac"
    - "c** _uaieuou_** ac"
    - "c** _uaieuoua_** c"
    - "cu** _aieuo_** uac"
    - "cu** _aieuou_** ac"
    - "cu** _aieuoua_** c"
    - "cua** _ieuoua_** c"
    

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Java | Sliding Window | Explained — [`Solution2062_CountVowelSubstringsOfAString.java`](./Solution2062_CountVowelSubstringsOfAString.java)

#### 📝 Explanation

**Idea:**
* Have a variable sized window
* Keep track of the last consonant (C) and last indices of each vowel seen (V)
* Once this window reaches a state where all 5 vowels have been seen, the vowel substrings count will increment by min(V) - C
* This is because the next character to C is a vowel which can be included in a vowel substring starting at C + 1 and ending at the current vowel
* Example:

>**T/S:** O(n)/O(1), where n = size(word)

**Method 2:** An easier to understand solution. Same time and space complexities.

**Method 3:**: Same as [LC 3305. Count of Substrings Containing Every Vowel and K Consonants I](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/solutions/6521923/sliding-window-template-reuse-lc-3306/) but k = 0

_Explanation source: [original post](https://leetcode.com/problems/count-vowel-substrings-of-a-string/solutions/3714749/)_

```java
import java.util.*;

public class Solution2062_CountVowelSubstringsOfAString {
    public int countVowelSubstrings(String word) {
    	var totalSubs = 0;
    	var lastConsonant = -1;
    	var lastIndex = new HashMap<>(Map.of('a', -1,
    										 'e', -1,
    										 'i', -1,
    										 'o', -1,
    										 'u', -1));
    
    	for (var i = 0; i < word.length(); i++) {
    		var ch = word.charAt(i);
    
    		if (lastIndex.containsKey(ch)) {
    			lastIndex.put(ch, i);
    			var firstVowel = Collections.min(lastIndex.values());
    			var subs = firstVowel - lastConsonant;
    
    			// the first condition checks whether all 5 vowels have been seen in this window
    			// the second condition checks whether the first vowel in the window occurs after the last consonant seen
    			// Although in the presence of second condition, the first condition is redundant, I've still kept it for a better understanding
    			if (firstVowel != -1 && subs > 0) 
    				totalSubs += subs;
    		} else {
    			lastConsonant = i;
    		}
    	}
    
    	return totalSubs;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2062_CountVowelSubstringsOfAStringTest.java`](../../../../../../test/java/leetcode/strings/lc_2062_count_vowel_substrings_of_a_string/java/Solution2062_CountVowelSubstringsOfAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
