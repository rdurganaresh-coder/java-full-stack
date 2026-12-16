<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2030 — Smallest K-Length Subsequence With Occurrences of a Letter

### *Stacks & Queues · String, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2030** | 🔴 Hard | String, Stack, Greedy, Monotonic Stack | [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter.java`](./Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter.java) | [Open Problem](https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`, an integer `k`, a letter `letter`, and an integer `repetition`.

Return _the**lexicographically smallest** subsequence of_ `s` _of length_ `k` _that has the letter_ `letter` _appear**at least**_ `repetition` _times_. The test cases are generated so that the `letter` appears in `s` **at least** `repetition` times.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

A string `a` is **lexicographically smaller** than a string `b` if in the first position where `a` and `b` differ, string `a` has a letter that appears earlier in the alphabet than the corresponding letter in `b`.

**Example 1:**
    
    
    **Input:** s = "leet", k = 3, letter = "e", repetition = 1
    **Output:** "eet"
    **Explanation:** There are four subsequences of length 3 that have the letter 'e' appear at least 1 time:
    - "lee" (from "**_lee_** t")
    - "let" (from "**_le_** e _**t**_ ")
    - "let" (from "_**l**_ e _**et**_ ")
    - "eet" (from "l _**eet**_ ")
    The lexicographically smallest subsequence among them is "eet".
    

**Example 2:**

![example-2](./images/lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter_img1.png)
    
    
    **Input:** s = "leetcode", k = 4, letter = "e", repetition = 2
    **Output:** "ecde"
    **Explanation:** "ecde" is the lexicographically smallest subsequence of length 4 that has the letter "e" appear at least 2 times.
    

**Example 3:**
    
    
    **Input:** s = "bb", k = 2, letter = "b", repetition = 2
    **Output:** "bb"
    **Explanation:** "bb" is the only subsequence of length 2 that has the letter "b" appear at least 2 times.
    

**Constraints:**

  * `1 <= repetition <= k <= s.length <= 5 * 10^4`
  * `s` consists of lowercase English letters.
  * `letter` is a lowercase English letter, and appears in `s` at least `repetition` times.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy to Understand on Your Own — [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter.java`](./Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter.java)

#### 📝 Explanation

**Intuition**

To obtain the lexicographically smallest subsequence of length `k`, we greedily maintain a stack.
Whenever the current character is smaller than the top of the stack, we try to remove the larger character. However, a character is removed only if doing so still allows us to:
1. Build a subsequence of length `k`.
2. Include at least `repetition` occurrences of the required `letter`.

We also keep track of how many required letters are already in the stack and how many are still left in the remaining string so that we never discard or skip a required letter when it would make the final answer invalid.

**Approach**

1. Count the total occurrences of `letter` in the string (`repCount`).
2. Traverse the string from left to right.
3. For each character:
   - Update the remaining count of `letter` if the current character is `letter`.
   - While the stack is not empty, the top character is lexicographically larger than the current character, removing it still allows us to build a subsequence of length `k`, and removing a required `letter` still keeps enough required letters available, pop the stack.
4. If the stack size is less than `k`:
   - Always push the current character if it is the required `letter`.
   - Otherwise, push it only if enough positions remain to place the required number of `letter` characters later.
5. Finally, concatenate all characters in the stack to obtain the answer.

**Complexity**

- **Time complexity:** `O(n)`

  Each character is pushed into the stack at most once and popped at most once.

- **Space complexity:** `O(k)`

  The stack stores at most `k` characters.

_Explanation source: [original post](https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/solutions/8410720/)_

```java
import java.util.*;

public class Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter {
    public String smallestSubsequence(String s, int k, char letter, int repetition) {

        if (k < repetition) {
            return "";
        }

        Stack<Character> stk = new Stack<>();

        int repCount = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == letter) {
                repCount++;
            }
        }

       int letterInstack=0;
       int j=0;

        while(j<s.length()){

            char ch=s.charAt(j);

            if(ch==letter){
                repCount--;
            }

            while(!stk.isEmpty() && stk.peek()>ch && stk.size() - 1 + (s.length() - j) >= k){

                if(stk.peek()==letter){

                    if(letterInstack-1+repCount>=repetition){
                         stk.pop();
                        letterInstack--;
                    }else{
                        break;
                    }
                   
                }else{
                     stk.pop();
                }
            }

            if(stk.size()<k){

                if(ch==letter){
                    stk.push(ch);
                    letterInstack++;
                }else{
                    if(k-stk.size()>repetition - letterInstack){
                        stk.push(ch);
                    }
                }

            }

            j++;

        }

        StringBuilder sb=new StringBuilder();

        for(char wrd:stk){
            sb.append(wrd);
        }

        return sb.toString();

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetterTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter/java/Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
