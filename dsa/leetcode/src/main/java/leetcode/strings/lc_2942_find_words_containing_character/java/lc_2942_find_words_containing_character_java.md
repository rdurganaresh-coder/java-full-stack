<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2942 — Find Words Containing Character

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2942** | 🟢 Easy | Array, String | [`Solution2942_FindWordsContainingCharacter_Approach1.java`](./Solution2942_FindWordsContainingCharacter_Approach1.java) · [`Solution2942_FindWordsContainingCharacter_Approach2.java`](./Solution2942_FindWordsContainingCharacter_Approach2.java) · [`Solution2942_FindWordsContainingCharacter_Approach3.java`](./Solution2942_FindWordsContainingCharacter_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-words-containing-character/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of strings `words` and a character `x`.

Return _an**array of indices** representing the words that contain the character _`x`.

**Note** that the returned array may be in **any** order.

**Example 1:**
    
    
    **Input:** words = ["leet","code"], x = "e"
    **Output:** [0,1]
    **Explanation:** "e" occurs in both words: "l** _ee_** t", and "cod _**e**_ ". Hence, we return indices 0 and 1.
    

**Example 2:**
    
    
    **Input:** words = ["abc","bcd","aaaa","cbc"], x = "a"
    **Output:** [0,2]
    **Explanation:** "a" occurs in "**_a_** bc", and "_**aaaa**_ ". Hence, we return indices 0 and 2.
    

**Example 3:**
    
    
    **Input:** words = ["abc","bcd","aaaa","cbc"], x = "z"
    **Output:** []
    **Explanation:** "z" does not occur in any of the words. Hence, we return an empty array.
    

**Constraints:**

  * `1 <= words.length <= 50`
  * `1 <= words[i].length <= 50`
  * `x` is a lowercase English letter.
  * `words[i]` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2942_FindWordsContainingCharacter_Approach1.java`](./Solution2942_FindWordsContainingCharacter_Approach1.java)

```java
import java.util.*;

public class Solution2942_FindWordsContainingCharacter_Approach1 {

    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> res = new ArrayList<>();
        int n = words.length;
        for (int i = 0; i < n; i++) {
            if (words[i].indexOf(x) != -1) {
                res.add(i);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 💯 Beats  | Clean ✨ | Easy to Understand 🧠 | Efficient ⚡ | Beginner-Friendly 👶 — [`Solution2942_FindWordsContainingCharacter_Approach2.java`](./Solution2942_FindWordsContainingCharacter_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the indices of all words that contain a specific character x. We need to examine each word in the array, check if it contains the target character, and collect the indices of matching words. This is a straightforward filtering operation that maintains positional information.

**Approach**

We'll use an index-based iteration with character searching:
1. **Index iteration**: Loop through the words array using indices from 0 to len(words)-1
2. **Character containment**: For each word, check if the target character x exists using the `in` operator
3. **Index collection**: When a word contains x, append its index to the result list
4. **Sequential processing**: Process words in order to maintain index accuracy
5. **Result compilation**: Return the list of indices where matching words were found

This approach combines position tracking with content filtering to provide the required index-based results.

**Complexity**

- Time complexity: $$O(n \times m)$$
  Where n is the number of words and m is the average word length, for checking character containment in each word.

- Space complexity: $$O(k)$$
  Where k is the number of words containing the target character, for storing the result indices.

_Explanation source: [original post](https://leetcode.com/problems/find-words-containing-character/solutions/7204591/)_

```java
import java.util.*;

public class Solution2942_FindWordsContainingCharacter_Approach2 {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            if (words[i].indexOf(x) != -1) {
                result.add(i);
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: ⭕☑️MOST OPTIMAL APPROACH ||📍⚓BEATS 💯🍨|| SUPER SIMPLE CODE 💌 || ⚡【C++/java/Python3/JS】🚀 — [`Solution2942_FindWordsContainingCharacter_Approach3.java`](./Solution2942_FindWordsContainingCharacter_Approach3.java)

#### 📝 Explanation

**🔍 Approach**

- Loop through each word in `words`.
- Check if the word contains `x`.
- If yes, add its index to the result.

**🧩 How It Works**

- Use a loop to iterate over `words` with index `i`.
- For each word, check if `x` exists using a string search method.
- If found, add `i` to the result array.

---

**⏱️ Complexity**

**Time Complexity** ⏳: `O(n * m)`
- `n` = number of words, `m` = average length of a word.
- We scan each word to find `x`.

**Space Complexity** 💾: `O(k)`
- `k` = number of matching indices (for the result).

---

**💻 Code Implementation**

_Explanation source: [original post](https://leetcode.com/problems/find-words-containing-character/solutions/6263734/)_

```java
import java.util.*;

public class Solution2942_FindWordsContainingCharacter_Approach3 {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            if (words[i].indexOf(x) != -1) {
                res.add(i);
            }
        }return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2942_FindWordsContainingCharacter_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2942_find_words_containing_character/java/Solution2942_FindWordsContainingCharacter_Approach1Test.java)
- [`Solution2942_FindWordsContainingCharacter_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2942_find_words_containing_character/java/Solution2942_FindWordsContainingCharacter_Approach2Test.java)
- [`Solution2942_FindWordsContainingCharacter_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2942_find_words_containing_character/java/Solution2942_FindWordsContainingCharacter_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
