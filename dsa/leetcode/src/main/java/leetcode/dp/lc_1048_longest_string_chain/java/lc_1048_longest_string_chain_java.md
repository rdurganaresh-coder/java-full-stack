<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1048 — Longest String Chain

### *Dynamic Programming · Array, Hash Table, Two Pointers, String, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1048** | 🟡 Medium | Array, Hash Table, Two Pointers, String, Dynamic Programming, Sorting | [`Solution1048_LongestStringChain.java`](./Solution1048_LongestStringChain.java) | [Open Problem](https://leetcode.com/problems/longest-string-chain/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `words` where each word consists of lowercase English letters.

`word_A` is a **predecessor** of `word_B` if and only if we can insert **exactly one** letter anywhere in `word_A` **without changing the order of the other characters** to make it equal to `word_B`.

  * For example, `"abc"` is a **predecessor** of `"ab _a_ c"`, while `"cba"` is not a **predecessor** of `"bcad"`.



A **word chain** __ is a sequence of words `[word_1, word_2, ..., word_k]` with `k >= 1`, where `word_1` is a **predecessor** of `word_2`, `word_2` is a **predecessor** of `word_3`, and so on. A single word is trivially a **word chain** with `k == 1`.

Return _the**length** of the **longest possible word chain** with words chosen from the given list of _`words`.

**Example 1:**
    
    
    **Input:** words = ["a","b","ba","bca","bda","bdca"]
    **Output:** 4
    **Explanation** : One of the longest word chains is ["a","_b_ a","b _d_ a","bd _c_ a"].
    

**Example 2:**
    
    
    **Input:** words = ["xbc","pcxbcf","xb","cxbc","pcxbc"]
    **Output:** 5
    **Explanation:** All the words can be put in a word chain ["xb", "xb _c_ ", "_c_ xbc", "_p_ cxbc", "pcxbc _f_ "].
    

**Example 3:**
    
    
    **Input:** words = ["abcd","dbqca"]
    **Output:** 1
    **Explanation:** The trivial word chain ["abcd"] is one of the longest word chains.
    ["abcd","dbqca"] is not a valid word chain because the ordering of the letters is changed.
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 16`
  * `words[i]` only consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】How we think about a solution - Beats 97.49% - Python, JavaScript, Java, C++ — [`Solution1048_LongestStringChain.java`](./Solution1048_LongestStringChain.java)

#### 📝 Explanation

This artcle starts with "How we think about a solution". In other words, that is my thought process to solve the question. This article explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope this aricle is helpful for someone.

**Intuition**

Sort all words by length of the words

---

**Solution Video**

In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!

■ Timeline
`0:00` Read the question of Longest String Chain
`0:57` How we think about a solution
`4:01` Explain how to solve Longest String Chain with a concrete example
`7:19` Coding
`11:20` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

According to the description, we can create another word `wordB` from `wordA` by adding one letter anywhere in `wordA`, so seems like it's easy for us to solve the question with `sorting` because the differece between `wordA` and `wordB` is just one letter. I thought `sorting` might make the question easy to compare words.

Question is that what do you sort all input data by? each character in all words? My answer is `to sort by length of input words`.

I have 3 reasons.

1. **Increased Potential for Efficient Solutions**:
   Sorting the words by their length allows us to process the words starting from the shortest, potentially leading to more efficient algorithms as we can prioritize shorter words first.

2. **Enables Preprocessing**:
    Since we are sure that `wordB` is +1 longer than `wordA` and `wordB` has one different letter from `wordA`, if we take off one letter from `wordB` one by one, we can create all predecessors of `wordB` which are all possible `wordA`.  For example,

So we have 3 possible predecessor candidates.

One more important thing why we should sort by length is that now we check `abc` which is `length of 3`. That means we already finished checking `the max chain length unitl length of 2` because we sorted by length of input words. In other words, We should have the results for all possible words until length of 2. `all possible words` means all words coming from input list `words`. That is the third reason to sort by length of words.

In this case, we need to keep all the previous results. What strategy do you use to keep the results?

My answer is `Dynamic Programming`. More precisely use `HashMap`.

We can only use words from input list `words`, so keys of `Hashmap` should be words from input list `words`. Each value stands for max chain length for each word.

Let's see what I said with

Current `wordB` is `abc` and we have 3 possible predecessor candidates. Let's say we have the results until length of 2 like this

In this case, we check `bc`, `ac`, `ab` one by one.

First of all, we should add `abc` with `1` because word `abc` itself is at least one chain.

Then check `bc`. We have the result of `bc` which is 1, so compare like this

`hash[wordB]` is current result so far and `hash["bc"]` is the previous result `1`, `+1` is for adding some character. This time, a chain should be `+1` longer than from previous word. Now `hash[wordB] = 2`

Next, check `ac` but we don't have the result for `ac` which means `ac` is not listed in input list `words`.

At last, check `ab` and we have the result of `ab` which is `2`, so

In the end, `hash` has the max chain length for each valid word. So all we have to do is just take max of chains from `hash`.

Seems like `sorting` and `dynamic programming` strategy works. Let's see a real algorithm.

**Algorithm Overview**

1. Create a dictionary `chains` to store the maximum chain length for each word.
2. Sort the words in the input list by their lengths.
3. Iterate through the sorted words and calculate the maximum chain length for each word.
4. Return the maximum chain length found.

**Detailed Explanation**

1. Initialize an empty dictionary `chains` to store the maximum chain length for each word.

2. Sort the words in the input list (`words`) by their lengths using the `sorted` function and assign the result to `sorted_words`.

3. Iterate through each word in the sorted list (`sorted_words`):

   a. For each word, initialize the chain length for that word in the `chains` dictionary to 1, representing the chain with just the word itself.

   b. For each index `i` in the range of the length of the current word:

    i. Generate the predecessor of the current word by removing the character at index `i` using slicing (`word[:i] + word[i+1:]`), and assign it to `pred`.

      ii. Check if the predecessor `pred` is already in the `chains` dictionary:

    - If it is, update the chain length for the current word (`chains[word]`) to the maximum of its current chain length and the chain length of the predecessor incremented by 1 (`chains[pred] + 1`).

    - If it's not, continue to the next iteration.

4. Return the maximum chain length found by taking the maximum value from the values in the `chains` dictionary using the `max` function. This represents the longest string chain.

5. The function returns the maximum chain length.

---

**Complexity**

- Time complexity: O(n log n + len(words) * 16) → `O(n log n)`
    - the first part of `O(n log n)` comes from `sorting`, where `n` is the number of words (which can be at most 1000)

    - `len(words) * 16` comes from for loop. `len(words)` is `n` and `16` comes from one of constraints and can be removed, so part of `len(words) * 16` should be `n`.
    - Since `O(n log n)` dominates time, overall time complexity is `O(n log n)`

- Space complexity: O(n)
`n` is the number of words

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/longest-string-chain/solutions/6280185/)_

```java
import java.util.*;

public class Solution1048_LongestStringChain {
    public int longestStrChain(String[] words) {
        Map<String, Integer> chains = new HashMap<>();  // Stores the max chain length for each word
        String[] sortedWords = Arrays.copyOf(words, words.length);
        Arrays.sort(sortedWords, (a, b) -> a.length() - b.length());  // Sort words by length

        for (String word : sortedWords) {
            chains.put(word, 1);  // Initialize the chain length for the current word

            for (int i = 0; i < word.length(); i++) {
                String pred = word.substring(0, i) + word.substring(i + 1);  // Generate predecessor by removing one character
                if (chains.containsKey(pred)) {
                    chains.put(word, Math.max(chains.getOrDefault(word, 0), chains.get(pred) + 1));
                }
            }
        }

        int maxChainLength = chains.values().stream().mapToInt(Integer::intValue).max().orElse(0);
        return maxChainLength;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1048_LongestStringChainTest.java`](../../../../../../test/java/leetcode/dp/lc_1048_longest_string_chain/java/Solution1048_LongestStringChainTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
