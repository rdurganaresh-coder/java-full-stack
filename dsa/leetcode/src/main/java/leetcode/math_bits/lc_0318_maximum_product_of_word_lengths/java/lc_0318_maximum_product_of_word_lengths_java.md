<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #318 — Maximum Product of Word Lengths

### *Bit Manipulation & Math · Array, String, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#318** | 🟡 Medium | Array, String, Bit Manipulation | [`Solution0318_MaximumProductOfWordLengths.java`](./Solution0318_MaximumProductOfWordLengths.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-word-lengths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string array `words`, return _the maximum value of_ `length(word[i]) * length(word[j])` _where the two words do not share common letters_. If no such two words exist, return `0`.

**Example 1:**
    
    
    **Input:** words = ["abcw","baz","foo","bar","xtfn","abcdef"]
    **Output:** 16
    **Explanation:** The two words can be "abcw", "xtfn".
    

**Example 2:**
    
    
    **Input:** words = ["a","ab","abc","d","cd","bcd","abcd"]
    **Output:** 4
    **Explanation:** The two words can be "ab", "cd".
    

**Example 3:**
    
    
    **Input:** words = ["a","aa","aaa","aaaa"]
    **Output:** 0
    **Explanation:** No such pair of words.
    

**Constraints:**

  * `2 <= words.length <= 1000`
  * `1 <= words[i].length <= 1000`
  * `words[i]` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0318_MaximumProductOfWordLengths.java`](./Solution0318_MaximumProductOfWordLengths.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public class Solution {
        public int maxProduct(String[] words) {
            int max = 0;

            Arrays.sort(words, new Comparator<String>(){
                public int compare(String a, String b){
                    return b.length() - a.length();
                }
            });

            int[] masks = new int[words.length]; // alphabet masks

            for(int i = 0; i < masks.length; i++){
                for(char c: words[i].toCharArray()){
                    masks[i] |= 1 << (c - 'a');
                }
            }

            for(int i = 0; i < masks.length; i++){
                if(words[i].length() * words[i].length() <= max) break; //prunning
                for(int j = i + 1; j < masks.length; j++){
                    if((masks[i] & masks[j]) == 0){
                        max = Math.max(max, words[i].length() * words[j].length());
                        break; //prunning
                    }
                }
            }

            return max;
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-word-lengths/solutions/77021/)_

```java
import java.util.*;

public class Solution0318_MaximumProductOfWordLengths {
    public int maxProduct(String[] words) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0318_MaximumProductOfWordLengthsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0318_maximum_product_of_word_lengths/java/Solution0318_MaximumProductOfWordLengthsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
