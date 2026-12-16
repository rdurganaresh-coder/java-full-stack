<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #387 — First Unique Character in a String

### *Stacks & Queues · Hash Table, String, Queue, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#387** | 🟢 Easy | Hash Table, String, Queue, Counting | [`Solution0387_FirstUniqueCharacterInAString_Approach1.java`](./Solution0387_FirstUniqueCharacterInAString_Approach1.java) · [`Solution0387_FirstUniqueCharacterInAString_Approach2.java`](./Solution0387_FirstUniqueCharacterInAString_Approach2.java) · [`Solution0387_FirstUniqueCharacterInAString_Approach3.java`](./Solution0387_FirstUniqueCharacterInAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/first-unique-character-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, find the **first** non-repeating character in it and return its index. If it **does not** exist, return `-1`.

**Example 1:**

**Input:** s = "leetcode"

**Output:** 0

**Explanation:**

The character `'l'` at index 0 is the first character that does not occur at any other index.

**Example 2:**

**Input:** s = "loveleetcode"

**Output:** 2

**Example 3:**

**Input:** s = "aabb"

**Output:** -1

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0387_FirstUniqueCharacterInAString_Approach1.java`](./Solution0387_FirstUniqueCharacterInAString_Approach1.java)

```java
import java.util.*;

public class Solution0387_FirstUniqueCharacterInAString_Approach1 {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> count = new HashMap<Character, Integer>();
        int n = s.length();
        // build hash map : character and how often it appears
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            count.put(c, count.getOrDefault(c, 0) + 1);
        }
        
        // find the index
        for (int i = 0; i < n; i++) {
            if (count.get(s.charAt(i)) == 1) 
                return i;
        }
        return -1;
    }
}
```

### 💡 Approach 2: 【Video】2 simple solutions - can be used for other problem! — [`Solution0387_FirstUniqueCharacterInAString_Approach2.java`](./Solution0387_FirstUniqueCharacterInAString_Approach2.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Solution 1**

We need to find the first unique character in the input string.

◽️ Question
What data should we keep to find the first unique character?

It's simple. We should keep frequency of each character. To do that, we use `HashMap`.

Let's count each character with `HashMap`. After itertaion, we will get `HashMap` like this.

We are sure `e` is out of target because frequecy of `e` is `3`. But we don't know which character is the first unique character with only `HashMap`.

That's why we iterate the input string again.

We found `l`, so we check `HashMap` to get frequcy of `l`. That is `1`.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(26)$$ → $$O(1)$$
`s` consists of only lowercase English letters.

**Solution 2**

Actually it's almost the same idea of solution 1 but we use ASCII value of `26` characters.

First of all, create array with 26 length.

Then we iterate the input string and calcuate

---

⭐️ Why a?

That's because ASCII values are

If we subtract each value from a value, we can decide index number of the array with 26 length above.

For example,

---
Values in the array will be frequecy of each character.

Now I believe you can understand what I will do next. After creating the array with freqency of each character, we iterate the input string from the beginning and find the first frequecy of `1`.

This technique can be used for many other problems, so keep in mind.

---

⭐️ Related Video

I explain 4 solutions and one of solutions is to use ASCII value.

---

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/first-unique-character-in-a-string/solutions/6975043/)_

```java
import java.util.*;

public class Solution0387_FirstUniqueCharacterInAString_Approach2 {
    public int firstUniqChar(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0387_FirstUniqueCharacterInAString_Approach3.java`](./Solution0387_FirstUniqueCharacterInAString_Approach3.java)

```java
import java.util.*;

public class Solution0387_FirstUniqueCharacterInAString_Approach3 {
    public int firstUniqChar(String s) {
        Map<Character, Integer> count = new HashMap<>();
        for (Character ch : s.toCharArray()) {
            count.put(ch, count.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < s.length(); i++) {
            if (count.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0387_FirstUniqueCharacterInAString_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0387_first_unique_character_in_a_string/java/Solution0387_FirstUniqueCharacterInAString_Approach1Test.java)
- [`Solution0387_FirstUniqueCharacterInAString_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0387_first_unique_character_in_a_string/java/Solution0387_FirstUniqueCharacterInAString_Approach2Test.java)
- [`Solution0387_FirstUniqueCharacterInAString_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0387_first_unique_character_in_a_string/java/Solution0387_FirstUniqueCharacterInAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
