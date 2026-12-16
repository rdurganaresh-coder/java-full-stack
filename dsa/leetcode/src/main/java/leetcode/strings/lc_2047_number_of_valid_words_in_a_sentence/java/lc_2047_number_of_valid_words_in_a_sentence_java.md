<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2047 — Number of Valid Words in a Sentence

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2047** | 🟢 Easy | String | [`Solution2047_NumberOfValidWordsInASentence.java`](./Solution2047_NumberOfValidWordsInASentence.java) | [Open Problem](https://leetcode.com/problems/number-of-valid-words-in-a-sentence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A sentence consists of lowercase letters (`'a'` to `'z'`), digits (`'0'` to `'9'`), hyphens (`'-'`), punctuation marks (`'!'`, `'.'`, and `','`), and spaces (`' '`) only. Each sentence can be broken down into **one or more tokens** separated by one or more spaces `' '`.

A token is a valid word if **all three** of the following are true:

  * It only contains lowercase letters, hyphens, and/or punctuation (**no** digits).
  * There is **at most one** hyphen `'-'`. If present, it **must** be surrounded by lowercase characters (`"a-b"` is valid, but `"-ab"` and `"ab-"` are not valid).
  * There is **at most one** punctuation mark. If present, it **must** be at the **end** of the token (`"ab,"`, `"cd!"`, and `"."` are valid, but `"a!b"` and `"c.,"` are not valid).



Examples of valid words include `"a-b."`, `"afad"`, `"ba-c"`, `"a!"`, and `"!"`.

Given a string `sentence`, return _the**number** of valid words in _`sentence`.

**Example 1:**
    
    
    **Input:** sentence = "_cat_ _and_  _dog_ "
    **Output:** 3
    **Explanation:** The valid words in the sentence are "cat", "and", and "dog".
    

**Example 2:**
    
    
    **Input:** sentence = "!this  1-s b8d!"
    **Output:** 0
    **Explanation:** There are no valid words in the sentence.
    "!this" is invalid because it starts with a punctuation mark.
    "1-s" and "b8d" are invalid because they contain digits.
    

**Example 3:**
    
    
    **Input:** sentence = "_alice_ _and_  _bob_ _are_ _playing_ stone-game10"
    **Output:** 5
    **Explanation:** The valid words in the sentence are "alice", "and", "bob", "are", and "playing".
    "stone-game10" is invalid because it contains digits.
    

**Constraints:**

  * `1 <= sentence.length <= 1000`
  * `sentence` only contains lowercase English letters, digits, `' '`, `'-'`, `'!'`, `'.'`, and `','`.
  * There will be at least `1` token.

---

## ☕ Java Solutions

### 💡 Approach 1: Java 📝 || Beats 100% ⚡|| 3-Checks🧠 — [`Solution2047_NumberOfValidWordsInASentence.java`](./Solution2047_NumberOfValidWordsInASentence.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
                        Array + String + 3 Checks
**Approach**

<!-- Describe your approach to solving the problem. -->
- In Problem statement we have given 3 condition for a word to be valid
**Design 3 Method To Check All the condition given**

**CHECK 1: Hyphen Shoudn't be at end or start and a word shouldn't have more than one hyphen**

- Traverse over the string and once we have - found here is the 3 check for a hypen
    1. - count shouldn't be more than 1
    2. - shouldn't be at start and end
    3. if - comes there should be lowercase words before and after

**Check 2: Digit check**

- For a string to be valid, It shouldn't have digits

**Punchuation Check**

- Traverse over string and check till length-1 last words dosen't need to check
- It shouldn't have stop sentence characters before last index
    1. stop characters('.',    ',',     '!')

**Calls**

- Convert given string to to word array this word array will havae
Sentence: "he bought 2 pencils, 3 erasers, and 1  pencil-sharpener."
[]word=["he","Bought","2","pencils","3","erasers,","and","1","pencil-sharpener."]

- we have string sperated by ' ', '  ' now traverse over the array word

- Call all the method hypencheck, digitcheck, punchutaioncheck if all is true do count this word as one

- Once traversal end return the no of valid words

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-words-in-a-sentence/solutions/7370341/)_

```java
import java.util.*;

public class Solution2047_NumberOfValidWordsInASentence {
    public int countValidWords(String sentence) {
      String []words=sentence.trim().split("\\s+");
        int count=0;
        for(String word:words){
            if(hyphenCheck(word)&&digitCheck(word)&&puchuationCheck(word))count++;
        }
        return count;
    }
    public static boolean hyphenCheck(String s){
        int hypenCount=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='-'){
                hypenCount++;
                if(hypenCount>1)return false;
                if(i==0||i==s.length()-1)return false;
                // this given me to much BT
                if(!Character.isLowerCase(s.charAt(i-1))||!Character.isLowerCase(s.charAt(i+1)))return false;
            }
        }
        return true;
    }
    public static boolean digitCheck(String s){
        for(char c:s.toCharArray())if(c>='0'&& c<='9')return false;
        return true;
    }
    public static boolean puchuationCheck(String s){
//        int index=s.length()-1;
//        int i=0;
//        for(char c:s.toCharArray()){
//            if(i!=index&&(c=='.'||c=='!'))return false;
//            i++;
//        }
        //don't check last one
        for(int i=0;i<s.length()-1;i++)if(s.charAt(i)=='.'||s.charAt(i)=='!'||s.charAt(i)==',')return false;
        return true;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2047_NumberOfValidWordsInASentenceTest.java`](../../../../../../test/java/leetcode/strings/lc_2047_number_of_valid_words_in_a_sentence/java/Solution2047_NumberOfValidWordsInASentenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
