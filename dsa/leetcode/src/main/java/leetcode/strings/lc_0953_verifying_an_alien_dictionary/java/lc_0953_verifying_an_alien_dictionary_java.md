<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #953 — Verifying an Alien Dictionary

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#953** | 🟢 Easy | Array, Hash Table, String | [`Solution0953_VerifyingAnAlienDictionary_Approach1.java`](./Solution0953_VerifyingAnAlienDictionary_Approach1.java) · [`Solution0953_VerifyingAnAlienDictionary_Approach2.java`](./Solution0953_VerifyingAnAlienDictionary_Approach2.java) | [Open Problem](https://leetcode.com/problems/verifying-an-alien-dictionary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In an alien language, surprisingly, they also use English lowercase letters, but possibly in a different `order`. The `order` of the alphabet is some permutation of lowercase letters.

Given a sequence of `words` written in the alien language, and the `order` of the alphabet, return `true` if and only if the given `words` are sorted lexicographically in this alien language.

**Example 1:**
    
    
    **Input:** words = ["hello","leetcode"], order = "hlabcdefgijkmnopqrstuvwxyz"
    **Output:** true
    **Explanation:** As 'h' comes before 'l' in this language, then the sequence is sorted.
    

**Example 2:**
    
    
    **Input:** words = ["word","world","row"], order = "worldabcefghijkmnpqstuvxyz"
    **Output:** false
    **Explanation:** As 'd' comes after 'l' in this language, then words[0] > words[1], hence the sequence is unsorted.
    

**Example 3:**
    
    
    **Input:** words = ["apple","app"], order = "abcdefghijklmnopqrstuvwxyz"
    **Output:** false
    **Explanation:** The first three characters "app" match, and the second string is shorter (in size.) According to lexicographical rules "apple" > "app", because 'l' > '∅', where '∅' is defined as the blank character which is less than any other character ([More info](https://en.wikipedia.org/wiki/Lexicographical_order)).
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 20`
  * `order.length == 26`
  * All characters in `words[i]` and `order` are English lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0953_VerifyingAnAlienDictionary_Approach1.java`](./Solution0953_VerifyingAnAlienDictionary_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
Initialize a HashMap "order" to store the order of characters in the alien language. This is done by looping through the string "O" and storing each character and its corresponding index in the HashMap.

Loop through the array of words "W", comparing adjacent words. For each pair of words, loop through their characters.

Compare the current characters in both words. If the order of the characters is incorrect according to the order stored in the HashMap "order", return false.

If the current characters are in the correct order, move on to the next character in both words.

If all characters in the first word have been compared, and the second word is not yet finished, return false as the second word is longer and therefore not sorted.

If the loop has gone through all words without returning false, return true, indicating that the words are sorted lexicographically in the alien language.

**Video Explanation**

**In English**

**In Hindi**
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/verifying-an-alien-dictionary/solutions/3129155/)_

```java
import java.util.*;

public class Solution0953_VerifyingAnAlienDictionary_Approach1 {
    public boolean isAlienSorted(String[] words, String order) {
        int[] orderMap = new int[26];
        for (int i = 0; i < order.length(); i++){
            orderMap[order.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < words.length - 1; i++) {

            for (int j = 0; j < words[i].length(); j++) {
                // If we do not find a mismatch letter between words[i] and words[i + 1],
                // we need to examine the case when words are like ("apple", "app").
                if (j >= words[i + 1].length()) return false;

                if (words[i].charAt(j) != words[i + 1].charAt(j)) {
int currentWordChar = words[i].charAt(j) - 'a';
int nextWordChar = words[i + 1].charAt(j) - 'a';
                    if (orderMap[currentWordChar] > orderMap[nextWordChar]) return false;
                    // if we find the first different letter and they are sorted,
                    // then there's no need to check remaining letters
                    else break;
                }
            }
        }

        return true;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0953_VerifyingAnAlienDictionary_Approach2.java`](./Solution0953_VerifyingAnAlienDictionary_Approach2.java)

```java
import java.util.*;

public class Solution0953_VerifyingAnAlienDictionary_Approach2 {
    public boolean isAlienSorted(String[] words, String order) {
        Map<Character, Integer> orderInd = new HashMap<>(); {
            int ind = 0;
            for(char c: order.toCharArray())
                orderInd.put(c, ind++);
        }
        
        for(int i = 0; i < words.length - 1; i++) {
            String w1 = words[i], w2 = words[i + 1];
            
            for(int j = 0; j < w1.length(); j++)
                if(j == w2.length())
                    return false;
                else if(w1.charAt(j) != w2.charAt(j))
                    if(orderInd.get(w2.charAt(j)) < orderInd.get(w1.charAt(j)))
                        return false;
                    else
                        break;
        }
        
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0953_VerifyingAnAlienDictionary_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0953_verifying_an_alien_dictionary/java/Solution0953_VerifyingAnAlienDictionary_Approach1Test.java)
- [`Solution0953_VerifyingAnAlienDictionary_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0953_verifying_an_alien_dictionary/java/Solution0953_VerifyingAnAlienDictionary_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
