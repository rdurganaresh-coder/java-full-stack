<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1813 — Sentence Similarity III

### *Sliding Window & Two Pointers · Array, Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1813** | 🟡 Medium | Array, Two Pointers, String | [`Solution1813_SentenceSimilarityIii_Approach1.java`](./Solution1813_SentenceSimilarityIii_Approach1.java) · [`Solution1813_SentenceSimilarityIii_Approach2.java`](./Solution1813_SentenceSimilarityIii_Approach2.java) | [Open Problem](https://leetcode.com/problems/sentence-similarity-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `sentence1` and `sentence2`, each representing a **sentence** composed of words. A sentence is a list of **words** that are separated by a **single** space with no leading or trailing spaces. Each word consists of only uppercase and lowercase English characters.

Two sentences `s1` and `s2` are considered **similar** if it is possible to insert an arbitrary sentence (_possibly empty_) inside one of these sentences such that the two sentences become equal. **Note** that the inserted sentence must be separated from existing words by spaces.

For example,

  * `s1 = "Hello Jane"` and `s2 = "Hello my name is Jane"` can be made equal by inserting `"my name is"` between `"Hello"` and `"Jane"` in s1.
  * `s1 = "Frog cool"` and `s2 = "Frogs are cool"` are **not** similar, since although there is a sentence `"s are"` inserted into `s1`, it is not separated from `"Frog"` by a space.



Given two sentences `sentence1` and `sentence2`, return **true** if `sentence1` and `sentence2` are **similar**. Otherwise, return **false**.

**Example 1:**

**Input:** sentence1 = "My name is Haley", sentence2 = "My Haley"

**Output:** true

**Explanation:**

`sentence2` can be turned to `sentence1` by inserting "name is" between "My" and "Haley".

**Example 2:**

**Input:** sentence1 = "of", sentence2 = "A lot of words"

**Output:** false

**Explanation:**

No single sentence can be inserted inside one of the sentences to make it equal to the other.

**Example 3:**

**Input:** sentence1 = "Eating right now", sentence2 = "Eating"

**Output:** true

**Explanation:**

`sentence2` can be turned to `sentence1` by inserting "right now" at the end of the sentence.

**Constraints:**

  * `1 <= sentence1.length, sentence2.length <= 100`
  * `sentence1` and `sentence2` consist of lowercase and uppercase English letters and spaces.
  * The words in `sentence1` and `sentence2` are separated by a single space.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1813_SentenceSimilarityIii_Approach1.java`](./Solution1813_SentenceSimilarityIii_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Explore a collection of solutions to LeetCode problems in multiple programming languages. Each solution includes a detailed explanation and step-by-step approach to solving the problem efficiently. Whether you\'re a beginner looking to learn or an experienced coder seeking optimized solutions, this repository aims to provide clear and insightful approaches to tackling challenging LeetCode problems.

**Access daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

<!-- Describe your initial thoughts and strategy to solve this problem. -->
The problem asks us to determine if two sentences can be made identical by inserting words into one of them. This boils down to comparing words from both the beginning and end of each sentence. If we can match all words except for a "middle" part, then the sentences are considered similar. The idea is to check how much of the two sentences can match from the start and the end.

---

**Approach**

<!-- Detail the specific method and steps you used to solve the problem. -->
1. **Split sentences into words**: We first break the sentences into words to facilitate comparison.
2. **Match from the start**: Compare words from the start of both sentences.
3. **Match from the end**: Similarly, compare words from the end of both sentences.
4. **Check the middle part**: If the remaining unmatched part of the longer sentence is completely in the middle, then it\'s possible to insert that part into the shorter sentence.

---

**Complexity**

- **Time Complexity**:
  The time complexity is **O(n)**, where `n` is the number of words in the longer sentence. This is because we are only scanning the words once from the start and the end.

- **Space Complexity**:
  The space complexity is **O(n)** as well because we are storing the words of both sentences in lists.

---

**Step-by-Step Detailed Explanation**

1. **Split Words**: First, we break both sentences into lists of words for easy comparison.
2. **Start Comparison**: We iterate from the beginning of both sentences, checking if the words are the same. This is the "start" comparison.
3. **End Comparison**: We then iterate from the end of both sentences, comparing the words similarly. This is the "end" comparison.
4. **Middle Check**: After comparing the start and end, the remaining part of the longer sentence (if any) should be in the middle, and it should be possible to insert this part into the shorter sentence.
5. **Result**: If the total number of matched words (from start and end) is greater than or equal to the length of the smaller sentence, the sentences are considered similar.

---

**Visualization**

Let\'s take two sentences as an example:

**Example Input:**
- `sentence1 = "My name is Haley"`
- `sentence2 = "My Haley"`

**Step 1: Split into words**

We split both sentences into words for visualization:

- **sentence1**: `"My"` `"name"` `"is"` `"Haley"`
- **sentence2**: `"My"` `"Haley"`

**Step 2: Compare Prefix**

We start comparing words from the beginning:

| Word Position | sentence1 | sentence2 | Match?   |
|---------------|-----------|-----------|----------|
| 1             | `"My"`    | `"My"`    | \u2705 Match |
| 2             | `"name"`  | `"Haley"` | \u274C No Match |

Here, we see the first word matches (`"My"`), but the second word doesn\u2019t.

**Step 3: Compare Suffix**

We now compare the words from the end:

| Word Position | sentence1 | sentence2 | Match?   |
|---------------|-----------|-----------|----------|
| Last          | `"Haley"` | `"Haley"` | \u2705 Match |

Both sentences end with the same word `"Haley"`.

**Step 4: Find the Unmatched Part**

The unmatched words in `sentence1` are `"name"` and `"is"`:

- Remaining part of **sentence1**: `"name is"`
- In **sentence2**, there\u2019s a gap between the prefix `"My"` and the suffix `"Haley"`.

**Step 5: Inserting Words**

Now we check if inserting the unmatched part `"name is"` between `"My"` and `"Haley"` in `sentence2` will make both sentences equal:

**Insert the unmatched words:**

- **sentence2 (after inserting)**: `"My name is Haley"`

Both sentences become the same, so they are **similar**.

---

_Explanation source: [original post](https://leetcode.com/problems/sentence-similarity-iii/solutions/5875276/)_

```java
import java.util.*;

public class Solution1813_SentenceSimilarityIii_Approach1 {

    public boolean areSentencesSimilar(String s1, String s2) {
        Deque<String> deque1 = new ArrayDeque<>(Arrays.asList(s1.split(" ")));
        Deque<String> deque2 = new ArrayDeque<>(Arrays.asList(s2.split(" ")));
        //Compare the prefixes or beginning of the strings.
        while (
            !deque1.isEmpty() &&
            !deque2.isEmpty() &&
            deque1.peek().equals(deque2.peek())
        ) {
            deque1.poll();
            deque2.poll();
        }
        // Compare the suffixes or ending of the strings.
        while (
            !deque1.isEmpty() &&
            !deque2.isEmpty() &&
            deque1.peekLast().equals(deque2.peekLast())
        ) {
            deque1.pollLast();
            deque2.pollLast();
        }
        return deque1.isEmpty() || deque2.isEmpty();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1813_SentenceSimilarityIii_Approach2.java`](./Solution1813_SentenceSimilarityIii_Approach2.java)

```java
import java.util.*;

public class Solution1813_SentenceSimilarityIii_Approach2 {

    public boolean areSentencesSimilar(String s1, String s2) {
        // Split the words in sentences and store it in a string array.
        String[] s1Words = s1.split(" "), s2Words = s2.split(" ");
        int start = 0, ends1 = s1Words.length - 1, ends2 =
            s2Words.length - 1, s1WordsLength = s1Words.length, s2WordsLength =
            s2Words.length;

        // If words in s1 are more than s2, swap them and return the answer.
        if (s1WordsLength > s2WordsLength) {
            return areSentencesSimilar(s2, s1);
        }

        // Find the maximum words matching from the beginning.
        while (start < s1WordsLength && s1Words[start].equals(s2Words[start])) {
            ++start;
        }
        // Find the maximum words matching in the end.
        while (ends1 >= 0 && s1Words[ends1].equals(s2Words[ends2])) {
            --ends1;
            --ends2;
        }

        // If i reaches the end of the array, then we return true.
        return ends1 < start;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1813_SentenceSimilarityIii_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1813_sentence_similarity_iii/java/Solution1813_SentenceSimilarityIii_Approach1Test.java)
- [`Solution1813_SentenceSimilarityIii_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1813_sentence_similarity_iii/java/Solution1813_SentenceSimilarityIii_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
