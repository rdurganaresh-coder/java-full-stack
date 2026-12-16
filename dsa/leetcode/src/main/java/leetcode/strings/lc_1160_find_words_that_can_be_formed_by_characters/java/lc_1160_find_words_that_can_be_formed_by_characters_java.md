<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1160 — Find Words That Can Be Formed by Characters

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1160** | 🟢 Easy | Array, Hash Table, String, Counting | [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1.java`](./Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1.java) · [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2.java`](./Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2.java) · [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3.java`](./Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words` and a string `chars`.

A string is **good** if it can be formed by characters from `chars` (each character can only be used once for **each** word in `words`).

Return _the sum of lengths of all good strings in words_.

**Example 1:**
    
    
    **Input:** words = ["cat","bt","hat","tree"], chars = "atach"
    **Output:** 6
    **Explanation:** The strings that can be formed are "cat" and "hat" so the answer is 3 + 3 = 6.
    

**Example 2:**
    
    
    **Input:** words = ["hello","world","leetcode"], chars = "welldonehoneyr"
    **Output:** 10
    **Explanation:** The strings that can be formed are "hello" and "world" so the answer is 5 + 5 = 10.
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length, chars.length <= 100`
  * `words[i]` and `chars` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1.java`](./Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1.java)

```java
import java.util.*;

public class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1 {
    public int countCharacters(String[] words, String chars) {
        Map<Character, Integer> counts = new HashMap();
        for (Character c : chars.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        
        int ans = 0;
        for (String word : words) {
            Map<Character, Integer> wordCount = new HashMap();
            for (Character c : word.toCharArray()) {
                wordCount.put(c, wordCount.getOrDefault(c, 0) + 1);
            }
            
            boolean good = true;
            for (Character c : wordCount.keySet()) {
                if (counts.getOrDefault(c, 0) < wordCount.get(c)) {
                    good = false;
                    break;
                }
            }
            
            if (good) {
                ans += word.length();
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2.java`](./Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2.java)

```java
import java.util.*;

public class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2 {
    public int countCharacters(String[] words, String chars) {
        int[] counts = new int[26];
        for (Character c : chars.toCharArray()) {
            counts[c - 'a']++;
        }
        
        int ans = 0;
        for (String word : words) {
            int[] wordCount = new int[26];
            for (Character c : word.toCharArray()) {
                wordCount[c - 'a']++;
            }
            
            boolean good = true;
            for (int i = 0; i < 26; i++) {
                if (counts[i] < wordCount[i]) {
                    good = false;
                    break;
                }
            }
            
            if (good) {
                ans += word.length();
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: 【Video】Give me 5 minutes - How we think about a solution — [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3.java`](./Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3.java)

#### 📝 Explanation

**Intuition**

Count frequency of each character.

---

**Solution Video**

■ Timeline of the video

`0:05` How we can solve "Find Words That Can Be Formed by Characters"
`3:48` What if we have extra character when specific character was already 0 in HashMap?
`4:17` Coding
`7:45` Time Complexity and Space Complexity
`8:17` Step by step algorithm with my solution code

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My first goal is 10,000 (It's far from done 😅)
Thank you for your support!

---

**Approach**

**How we think about a solution**

First of all, we need to know how many each character we have, so count each character with `chars` input.

I use `HashMap`.

Then check characters of `words` input one by one. If we find the same character in `ch`, countdown values with `-1`. But problem is every time we start to check a new word, we want to use `ch`.

If we do,

then, we change `copy`. In that case, `ch` is also affected by the change.

To avoid the problem, use

so that `ch` is not affected by the change in this case.

---

⭐️ Points

Use

instead of

---

Let's check one by one.

Next

Next

Next

What if we have extra character when specific character was already `0` in HashMap?

Let's say next character is `a` but current HashMap is

In this case, we can't create the word because it has at least `3` a, so we don't add length of the word.

---

Let's break down the algorithm step by step:

1. **Initialize a dictionary `ch` to store the character counts in `chars`:**

2. **Count the occurrences of each character in `chars` and store it in the dictionary `ch`:**

   This loop iterates over each character in `chars`. If the character `c` is already in the dictionary `ch`, its count is incremented by 1. If it's not present, its count is set to 1.

3. **Initialize a variable `res` to store the result:**

4. **Iterate over each word in the `words` array:**

   This loop goes through each word in the `words` array.

5. **Create a copy of the `ch` dictionary for each word:**

   This creates a shallow copy of the original dictionary `ch` for each word.

6. **Iterate over each character in the current word:**

   This loop goes through each character in the current word.

7. **Check if the character is in the copy dictionary and has a count greater than 0:**

   If the character is present in the copy dictionary and its count is not zero, it means the character is available for use in the word.

8. **Decrement the count of the character in the copy dictionary:**

9. **If the character is not in the copy dictionary or its count is zero:**

   If the character is not present in the copy dictionary or its count is already zero, subtract the length of the current word from the result (`res`) and break out of the loop.

   The reason why we subtract current length of word from `res` is that in step 10, we add current length of word to `res`, so if we subtract current length before break, we don't have to use if statement in step 10. Of course you can use flag or something with if statement.

10. **Add the length of the word to the result:**

    If the loop completes without breaking, add the length of the word to the result.

11. **Return the final result:**

    The function returns the accumulated result.

This algorithm essentially checks if the characters in the words can be formed using the characters in the `chars` string, considering their counts. If yes, it increments the result by the length of the word; otherwise, it decrements the result by the length of the word. The final result represents the total length of words that can be formed.

---

**Complexity**

- Time complexity: $$O(nm + mk)$$
Iterating over words: This takes $$O(m)$$ time, where m is the number of words.
Copying the dictionary ch: This takes $$O(n)$$ time.
Iterating over word: This takes $$O(k)$$ time, where k is the length of the current word.

- Space complexity: $$O(n)$$
`ch` requires space to store the character frequencies.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/solutions/6563826/)_

```java
import java.util.*;

public class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3 {
    public int countCharacters(String[] words, String chars) {
        Map<Character, Integer> ch = new HashMap<>();

        for (char c : chars.toCharArray()) {
            ch.put(c, 1 + ch.getOrDefault(c, 0));
        }

        int res = 0;
        for (String word : words) {
            Map<Character, Integer> copy = new HashMap<>(ch);

            for (char c : word.toCharArray()) {
                if (copy.containsKey(c) && copy.get(c) != 0) {
                    copy.put(c, copy.get(c) - 1);
                } else {
                    res -= word.length();
                    break;
                }
            }

            res += word.length();
        }

        return res;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1160_find_words_that_can_be_formed_by_characters/java/Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1Test.java)
- [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1160_find_words_that_can_be_formed_by_characters/java/Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2Test.java)
- [`Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1160_find_words_that_can_be_formed_by_characters/java/Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
