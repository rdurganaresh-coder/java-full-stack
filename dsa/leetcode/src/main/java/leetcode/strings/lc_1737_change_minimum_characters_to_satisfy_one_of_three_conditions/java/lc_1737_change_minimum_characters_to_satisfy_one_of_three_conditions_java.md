<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1737 — Change Minimum Characters to Satisfy One of Three Conditions

### *Strings · Hash Table, String, Counting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1737** | 🟡 Medium | Hash Table, String, Counting, Prefix Sum | [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1.java`](./Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1.java) · [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2.java`](./Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2.java) | [Open Problem](https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `a` and `b` that consist of lowercase letters. In one operation, you can change any character in `a` or `b` to **any lowercase letter**.

Your goal is to satisfy **one** of the following three conditions:

  * **Every** letter in `a` is **strictly less** than **every** letter in `b` in the alphabet.
  * **Every** letter in `b` is **strictly less** than **every** letter in `a` in the alphabet.
  * **Both** `a` and `b` consist of **only one** distinct letter.



Return _the**minimum** number of operations needed to achieve your goal._

**Example 1:**
    
    
    **Input:** a = "aba", b = "caa"
    **Output:** 2
    **Explanation:** Consider the best way to make each condition true:
    1) Change b to "ccc" in 2 operations, then every letter in a is less than every letter in b.
    2) Change a to "bbb" and b to "aaa" in 3 operations, then every letter in b is less than every letter in a.
    3) Change a to "aaa" and b to "aaa" in 2 operations, then a and b consist of one distinct letter.
    The best way was done in 2 operations (either condition 1 or condition 3).
    

**Example 2:**
    
    
    **Input:** a = "dabadd", b = "cda"
    **Output:** 3
    **Explanation:** The best way is to make condition 1 true by changing b to "eee".
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^5`
  * `a` and `b` consist only of lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Approach and Easy to Understand (Beat 100%) 😊😊 — [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1.java`](./Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1.java)

#### 📝 Explanation

**🔎 Problem Intuition**

We need minimum changes to satisfy one of three conditions:
1. Every character in a is strictly smaller than every character in b
2. Every character in b is strictly smaller than every character in a
3. Both strings consist of only one distinct character

So instead of trying all possibilities directly, we convert the problem into frequency + prefix sum computation.

**💡 Core Idea Behind Your Code**

✅ Step 1: Count Frequency

You store frequency of each character (a to z) for both strings.

This helps us:
* Quickly know how many times each character appears.
* Later compute how many characters need modification.

✅ Step 2: Condition 3 (Make both strings same character)

If we want both strings to contain only one character:
* For string a, keep the most frequent character → change rest.
* For string b, keep the most frequent character → change rest.

Formula:

This gives cost for condition 3.

✅ Step 3: Prefix Sum (For Condition 1 & 2)

You convert frequency array into prefix sum.

Why?

Because now:
* freA[i] → number of chars ≤ ('a' + i)
* freA[25] - freA[i] → number of chars > ('a' + i)

This makes it easy to calculate how many characters violate ordering.

✅ Step 4: Try All Split Points (Important Part 🔥)

For each character i from 'a' to 'z':

We treat i as a boundary.

Case 1:

Make all characters in a ≤ i
Make all characters in b > i

Changes needed:

Case 2:

Make all characters in b ≤ i
Make all characters in a > i

Changes needed:

We compute minimum for all 26 letters.

**🧠 Why This Works Efficiently?**

* Only 26 letters → constant range.
* Frequency + prefix sum → O(26)
* Total complexity → O(n + m + 26)
* Very optimal ✔

_Explanation source: [original post](https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/solutions/7617728/)_

```java
import java.util.*;

public class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1 {
    public int minCharacters(String a, String b) {
        int lenA = a.length();
        int lenB = b.length();

        int[] freA = new int[26];
        for(char c : a.toCharArray()) freA[c - 'a']++;

        int[] freB = new int[26];
        for(char c : b.toCharArray()) freB[c - 'a']++;

        int maxA = 0;
        int maxB = 0;
        for(int i = 0;i < 26;i++){
            maxA = Math.max(maxA, freA[i]);
            maxB = Math.max(maxB, freB[i]);
        }
        for(int i = 1;i < 26;i++){
            freA[i] += freA[i-1];
            freB[i] += freB[i-1];
        }

        int ch = Integer.MAX_VALUE;
        for(int i = 0;i < 26;i++){
            if(i == 0){
                int val1 = freA[i];
                int val2 = freB[25];
                ch = Math.min(ch, val1+val2);
                
                val1 = freA[25];
                val2 = freB[i];
                ch = Math.min(ch, val1+val2);
            }
            else{
                int val1 = freA[i-1];
                int val2 = freB[25]-freB[i-1];
                ch = Math.min(ch, val1+val2);
                
                val1 = freA[25]-freA[i-1];
                val2 = freB[i-1];
                ch = Math.min(ch, val1+val2);
            }
            
        }
        
        int val = (lenA-maxA) + (lenB-maxB);
        return Math.min(val, ch);
    }
}
```

### 💡 Approach 2: Java | javaScript | TypeScript | C++ | C# | kotlin | Go Solution — [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2.java`](./Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2.java)

```java
import java.util.*;

public class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2 {

    private static final int ALPHABET_SIZE = 26;

    public int minCharacters(String first, String second) {
        int[] frequencyFirst = countFrequency(first.toCharArray());
        int[] frequencySecond = countFrequency(second.toCharArray());

        int minChanges = Integer.MAX_VALUE;

        minChanges = Math.min(minChanges,
                minChangesToMakeAllLettersInBothStringsEqual(frequencyFirst, first.length(), frequencySecond, second.length()));

        minChanges = Math.min(minChanges,
                minChangesToMakeAllLettersInOneStringSmaller(frequencyFirst, frequencySecond));

        minChanges = Math.min(minChanges,
                minChangesToMakeAllLettersInOneStringSmaller(frequencySecond, frequencyFirst));

        return minChanges;
    }

    private static int[] countFrequency(char[] input) {
        int[] frequency = new int[ALPHABET_SIZE];

        for (char letter : input) {
            ++frequency[letter - 'a'];
        }
        return frequency;
    }

    private static int minChangesToMakeAllLettersInBothStringsEqual(int[] frequencyFirst, int lengthFirst, int[] frequencySecond, int lengthSecond) {
        int minChanges = Integer.MAX_VALUE;

        for (char letter = 'a'; letter <= 'z'; ++letter) {
            int changesFirst = lengthFirst - frequencyFirst[letter - 'a'];
            int changesSecond = lengthSecond - frequencySecond[letter - 'a'];
            minChanges = Math.min(minChanges, changesFirst + changesSecond);
        }
        return minChanges;
    }

    private static int minChangesToMakeAllLettersInOneStringSmaller(int[] frequencyToMakeSmaller, int[] frequencyToMakeLarger) {
        int minChanges = Integer.MAX_VALUE;

        for (char letter = 'a'; letter < 'z'; ++letter) {
            int changesToMakeSmaller = 0;
            for (char current = (char) (letter + 1); current <= 'z'; ++current) {
                changesToMakeSmaller += frequencyToMakeSmaller[current - 'a'];
            }

            int changesToMakeLarger = 0;
            for (char current = 'a'; current <= letter; ++current) {
                changesToMakeLarger += frequencyToMakeLarger[current - 'a'];
            }
            minChanges = Math.min(minChanges, changesToMakeSmaller + changesToMakeLarger);
        }
        return minChanges;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions/java/Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1Test.java)
- [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions/java/Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
