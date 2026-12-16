<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #140 — Word Break II

### *Trees & Tries · Array, Hash Table, String, Dynamic Programming, Backtracking, Trie, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#140** | 🔴 Hard | Array, Hash Table, String, Dynamic Programming, Backtracking, Trie, Memoization | [`Solution0140_WordBreakIi_Approach1.java`](./Solution0140_WordBreakIi_Approach1.java) · [`Solution0140_WordBreakIi_Approach2.java`](./Solution0140_WordBreakIi_Approach2.java) · [`Solution0140_WordBreakIi_Approach3.java`](./Solution0140_WordBreakIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/word-break-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and a dictionary of strings `wordDict`, add spaces in `s` to construct a sentence where each word is a valid dictionary word. Return all such possible sentences in **any order**.

**Note** that the same word in the dictionary may be reused multiple times in the segmentation.

**Example 1:**
    
    
    **Input:** s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
    **Output:** ["cats and dog","cat sand dog"]
    

**Example 2:**
    
    
    **Input:** s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
    **Output:** ["pine apple pen apple","pineapple pen apple","pine applepen apple"]
    **Explanation:** Note that you are allowed to reuse a dictionary word.
    

**Example 3:**
    
    
    **Input:** s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
    **Output:** []
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `1 <= wordDict.length <= 1000`
  * `1 <= wordDict[i].length <= 10`
  * `s` and `wordDict[i]` consist of only lowercase English letters.
  * All the strings of `wordDict` are **unique**.
  * Input is generated in a way that the length of the answer doesn't exceed 10^5.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0140_WordBreakIi_Approach1.java`](./Solution0140_WordBreakIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Let\'s understand with an example

We have given an String **s** and we have to break that string in how many ways possible, according to the given **dictionary** and return it!

So, how we going to do is, we will break the word in all the possible ways and check that, whether that word is present in our dictionary or not!

So, whatever the words will be possible we have to return it.

Now, how to do that?
So, to know how many will be possible, we going to use the help of **recursion** to find all possible ways.

First what we going to do is, we going to put all the words from the dictionary that was provided i.e. **wordDict** and put them into one **hashset**
And we have that given string too,

What we going to do is, we will going to visit the everysingle character present in our string and check that, either that character or word form from the character, is present in our **hashset (set)** we have created or not! **Lets start exploring**
* We have **p** is **p** present in our set, **NO**
* Let\'s move to other with the previous, **pi** is **pi** present in our set, **NO**
* Is **pin** present in our set **NO**
* Is **pine** presen in our set **YES**, so now we get one possible answer

Now we got that **pine** word is present, now the remaining word finding duty is by someone, so another duty will start to find from the remaining word!
* Again we going to start with first character i.e. **a** is **a** present in the set, **NO**
* Is **ap** present in our set, **NO**
* Is **app** present in our set, **NO**
* Is **appl** present in our set, **NO**
* Is **apple** present in our set, **YES**, we get one more possible answer

Now we got that **apple** word is present, now the remaining word finding duty is by someone, so another duty will start to find from the remaining word!
* Let\'s check, Is Is **p** present in our set, **NO**
* Is **pe** present in our set, **NO**
* Is **pen** present in our set, **YES**

Now we got that **pen** word is present, now the remaining word finding duty is by someone, so another duty will start to find from the remaining word!
* Again we going to start with first character i.e. **a** is **a** present in the set, **NO**
* Is **ap** present in our set, **NO**
* Is **app** present in our set, **NO**
* Is **appl** present in our set, **NO**
* Is **apple** present in our set, **YES**, we get one more possible answer

Our string got empty and we got our **first possible answer** i.e. **`"pine apple pen apple"`** and from here, let\'s return back

> Now we will go recursively back!
We will now check, what if from the word **apple**, we haven\'t selected the character **e**, and have move fwd. what has happen, nothing the string will remain empty!

> Let\'s go back more, what if we have not considered **pen** and have choosen **pena** is it present in the set **no**, let\'s check more **penap** word is also not present, let\'s check more **penapp** word is also not present, let\'s check more **penappl** word is also not present, let\'s check more **penapple** is also not present, let;s go recursively back to up!

> what if we have not considered **apple** and have choosen **applep** is it present in the set **no**, let\'s check more **applepe** word is also not present, let\'s check more **applepen** yes, this word is present and from here our new **branch** will start and we got our word **applepen**

> Now let\'s focus on this remaining word, possibility in our dictionary i.e. **apple**
* Start with first character i.e. **a** is **a** present in the set, **NO**
* Is **ap** present in our set, **NO**
* Is **app** present in our set, **NO**
* Is **appl** present in our set, **NO**
* Is **apple** present in our set, **YES**, we get one more possible answer

Our string got empty and we got our **second possible answer** i.e. **`"pine applepen apple"`** and from here, let\'s return back.

> Let\'s go back more, what if we have not considered **applepen** and have choosen **applepena** is it present in the set **no**, let\'s check more **applepenap** word is also not present, let\'s check more **applepenapp** word is also not present, let\'s check more **applepenappl** word is also not present, let\'s check more **applepenapple** is also not present, let;s go recursively back to up!

We will now check, what if from the word **pine**, we haven\'t selected the word and has check **pinea** is it present in the set **no**, let\'s check more **pineap** word is also not present, let\'s check more **pineapp** word is also not present, let\'s check more **pineappl** word is also not present, let\'s check more **pineapple** is present and we got one more **branch** from here!

Now we got that **pineapple** word is present, now the remaining word finding duty is by someone, so another duty will start to find from the remaining word!
* Let\'s check, Is Is **p** present in our set, **NO**
* Is **pe** present in our set, **NO**
* Is **pen** present in our set, **YES**

Now we got that **pen** word is present, now the remaining word finding duty is by someone, so another duty will start to find from the remaining word!
* Again we going to start with first character i.e. **a** is **a** present in the set, **NO**
* Is **ap** present in our set, **NO**
* Is **app** present in our set, **NO**
* Is **appl** present in our set, **NO**
* Is **apple** present in our set, **YES**, we get one more possible answer

Our string got empty and we got our **third possible answer** i.e. **`"pineapple pen apple"`** and from here, let\'s return back.

Now, I won\'t tell you the same step back again, as you know! Let me just go back directly!

I hope now, you know in detail, everything!

**Let\'s code it up**

**C++**

**JAVA**

**PYTHON**

---
Complexity Analysis

---
* **Time Complexity :-** BigO(2^N)
* **Space Complexity :-** BigO(N x 2^N)

These complexities reflect the worst-case scenarios for both time and space, considering the potentially exponential number of ways to partition the string and store results.

___
___

**Approach - 2**

Now why it is DP problem, because as you have seen, when we reach to the **apple**, after apple the string becomes **empty " "**, and we have make the apple call 3 times. And similarly when we got the answer after **penapple**, we again have to make the call 2nd time too, what if we have save the answer and we don\'t have to make the call again and again.

Now let\'s look at this optimal code:

**C++**

**JAVA**

**PYTHON**

---
Complexity Analysis

---
* **Time Complexity :-** BigO(2^N)
* **Space Complexity :-** BigO(2^N)

_Explanation source: [original post](https://leetcode.com/problems/word-break-ii/solutions/5203877/)_

```java
import java.util.*;

public class Solution0140_WordBreakIi_Approach1 {

    public List<String> wordBreak(String s, List<String> wordDict) {
        // Convert wordDict to a set for O(1) lookups
        Set<String> wordSet = new HashSet<>(wordDict);
        List<String> results = new ArrayList<>();
        // Start the backtracking process
        backtrack(s, wordSet, new StringBuilder(), results, 0);
        return results;
    }

    private void backtrack(
        String s,
        Set<String> wordSet,
        StringBuilder currentSentence,
        List<String> results,
        int startIndex
    ) {
        // If we've reached the end of the string, add the current sentence to results
        if (startIndex == s.length()) {
            results.add(currentSentence.toString().trim());
            return;
        }

        // Iterate over possible end indices
        for (
            int endIndex = startIndex + 1;
            endIndex <= s.length();
            endIndex++
        ) {
            String word = s.substring(startIndex, endIndex);
            // If the word is in the set, proceed with backtracking
            if (wordSet.contains(word)) {
                int currentLength = currentSentence.length();
                currentSentence.append(word).append(" ");
                // Recursively call backtrack with the new end index
                backtrack(s, wordSet, currentSentence, results, endIndex);
                // Reset currentSentence to its original length
                currentSentence.setLength(currentLength);
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0140_WordBreakIi_Approach2.java`](./Solution0140_WordBreakIi_Approach2.java)

```java
import java.util.*;

public class Solution0140_WordBreakIi_Approach2 {

    // Main function to break the string into words
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        Map<String, List<String>> memoization = new HashMap<>();
        return dfs(s, wordSet, memoization);
    }

    // Depth-first search function to find all possible word break combinations
    private List<String> dfs(
        String remainingStr,
        Set<String> wordSet,
        Map<String, List<String>> memoization
    ) {
        // Check if result for this substring is already memoized
        if (memoization.containsKey(remainingStr)) {
            return memoization.get(remainingStr);
        }

        // Base case: when the string is empty, return a list containing an empty string
        if (remainingStr.isEmpty()) return Collections.singletonList("");
        List<String> results = new ArrayList<>();
        for (int i = 1; i <= remainingStr.length(); ++i) {
            String currentWord = remainingStr.substring(0, i);
            // If the current substring is a valid word
            if (wordSet.contains(currentWord)) {
                for (String nextWord : dfs(
                    remainingStr.substring(i),
                    wordSet,
                    memoization
                )) {
                    // Append current word and next word with space in between if next word exists
                    results.add(
                        currentWord + (nextWord.isEmpty() ? "" : " ") + nextWord
                    );
                }
            }
        }
        // Memoize the results for the current substring
        memoization.put(remainingStr, results);
        return results;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0140_WordBreakIi_Approach3.java`](./Solution0140_WordBreakIi_Approach3.java)

```java
import java.util.*;

public class Solution0140_WordBreakIi_Approach3 {

    public List<String> wordBreak(String s, List<String> wordDict) {
        // Map to store results of subproblems
        Map<Integer, List<String>> dp = new HashMap<>();

        // Iterate from the end of the string to the beginning
        for (int startIdx = s.length(); startIdx >= 0; startIdx--) {
            // List to store valid sentences starting from startIdx
            List<String> validSentences = new ArrayList<>();

            // Iterate from startIdx to the end of the string
            for (int endIdx = startIdx; endIdx < s.length(); endIdx++) {
                // Extract substring from startIdx to endIdx
                String currentWord = s.substring(startIdx, endIdx + 1);

                // Check if the current substring is a valid word
                if (isWordInDict(currentWord, wordDict)) {
                    // If it's the last word, add it as a valid sentence
                    if (endIdx == s.length() - 1) {
                        validSentences.add(currentWord);
                    } else {
                        // If it's not the last word, append it to each sentence formed by the remaining substring
                        List<String> sentencesFromNextIndex = dp.get(
                            endIdx + 1
                        );
                        for (String sentence : sentencesFromNextIndex) {
                            validSentences.add(currentWord + " " + sentence);
                        }
                    }
                }
            }
            // Store the valid sentences in dp
            dp.put(startIdx, validSentences);
        }
        // Return the sentences formed from the entire string
        return dp.getOrDefault(0, new ArrayList<>());
    }

    // Helper function to check if a word is in the word dictionary
    private boolean isWordInDict(String word, List<String> wordDict) {
        return wordDict.contains(word);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0140_WordBreakIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0140_word_break_ii/java/Solution0140_WordBreakIi_Approach1Test.java)
- [`Solution0140_WordBreakIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0140_word_break_ii/java/Solution0140_WordBreakIi_Approach2Test.java)
- [`Solution0140_WordBreakIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0140_word_break_ii/java/Solution0140_WordBreakIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
