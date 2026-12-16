<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #824 — Goat Latin

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#824** | 🟢 Easy | String | [`Solution0824_GoatLatin.java`](./Solution0824_GoatLatin.java) | [Open Problem](https://leetcode.com/problems/goat-latin/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `sentence` that consist of words separated by spaces. Each word consists of lowercase and uppercase letters only.

We would like to convert the sentence to "Goat Latin" (a made-up language similar to Pig Latin.) The rules of Goat Latin are as follows:

  * If a word begins with a vowel (`'a'`, `'e'`, `'i'`, `'o'`, or `'u'`), append `"ma"` to the end of the word. 
    * For example, the word `"apple"` becomes `"applema"`.
  * If a word begins with a consonant (i.e., not a vowel), remove the first letter and append it to the end, then add `"ma"`. 
    * For example, the word `"goat"` becomes `"oatgma"`.
  * Add one letter `'a'` to the end of each word per its word index in the sentence, starting with `1`. 
    * For example, the first word gets `"a"` added to the end, the second word gets `"aa"` added to the end, and so on.



Return _the final sentence representing the conversion from sentence to Goat Latin_.

**Example 1:**
    
    
    **Input:** sentence = "I speak Goat Latin"
    **Output:** "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
    

**Example 2:**
    
    
    **Input:** sentence = "The quick brown fox jumped over the lazy dog"
    **Output:** "heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa"
    

**Constraints:**

  * `1 <= sentence.length <= 150`
  * `sentence` consists of English letters and spaces.
  * `sentence` has no leading or trailing spaces.
  * All the words in `sentence` are separated by a single space.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 85% — [`Solution0824_GoatLatin.java`](./Solution0824_GoatLatin.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The intuition behind this solution is to iterate through each word in the input sentence, apply the Goat Latin rules to each word, and then build the final Goat Latin sentence by appending the modified words together.

**Approach**

1. Initialize a `StringBuilder` named `goatLatin` to store the Goat Latin sentence.

2. Split the input sentence into an array of `words` using space as the delimiter.

4. Create a string vowels containing all lowercase and uppercase `vowels`: "aeiouAEIOU".

5. Iterate through each word in the words array using a for loop with index `i`:
    a. Get the current word from the `words` array.

    b. Retrieve the first character of the word using `word.charAt(0) `and store it in `firstChar`.

    c. Check if firstChar is a vowel by using v`owels.indexOf(firstChar) != -1`. If it is a vowel, append the original word to the goatLatin StringBuilder; otherwise, append the modified version of the word following the Goat Latin rules.

    d. Append "ma" to the `goatLatin` StringBuilder.

    e. Append "a" repeated `i + 1` times to the goatLatin StringBuilder to satisfy the index-based requirement.

    f. If i is not the last word (i.e., `i < words.length - 1`), append a space " " to separate words in the Goat Latin sentence.

5. After processing all words, return the Goat Latin sentence as a string by calling `goatLatin.toString()`.

**Complexity**

- Time Complexity: The algorithm iterates through each word in the input sentence exactly once, and the operations performed within the loop are constant time. Therefore, the time complexity is $$O(n)$$, where n is the total number of characters in the input sentence.

- Space Complexity: The space complexity is $$O(n)$$, where n is the length of the input sentence. This is because we split the sentence into an array of words, and the goatLatin StringBuilder stores the Goat Latin sentence.

_Explanation source: [original post](https://leetcode.com/problems/goat-latin/solutions/4013602/)_

```java
import java.util.*;

public class Solution0824_GoatLatin {
    public String toGoatLatin(String sentence) 
    {
        int front = 0;
        int move = 0;
        int rear = sentence.length();

        int count = 1;

        StringBuilder result = new StringBuilder();

        while(front < rear)
        {
            while(move < rear && sentence.charAt(move) != ' ')
            {
                move++;
            }

            String word = sentence.substring(front , move);

            move = move + 1;
            front = move;

            StringBuilder sb = new StringBuilder(word);

            if(isVowel(sb.charAt(0)))
            {
                sb.append("ma");
            }
            else 
            {
                char ch = sb.charAt(0);
                sb.deleteCharAt(0);
                sb.append(ch);
                sb.append("ma");
            }

            
            for(int i=0;i<count;i++)
            {
                sb.append('a');
            }

            count++;

            result.append(sb);

            if(front < rear)
            {
                result.append(" ");
            }
        }

        return result.toString();
    }


    public boolean isVowel(char ch)
    {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
               ch == 'A'|| ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0824_GoatLatinTest.java`](../../../../../../test/java/leetcode/strings/lc_0824_goat_latin/java/Solution0824_GoatLatinTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
