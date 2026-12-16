<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1974 — Minimum Time to Type Word Using Special Typewriter

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1974** | 🟢 Easy | String, Greedy | [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1.java`](./Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1.java) · [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2.java`](./Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a special typewriter with lowercase English letters `'a'` to `'z'` arranged in a **circle** with a **pointer**. A character can **only** be typed if the pointer is pointing to that character. The pointer is **initially** pointing to the character `'a'`.

![](./images/lc_1974_minimum_time_to_type_word_using_special_typewriter_img1.jpg)

Each second, you may perform one of the following operations:

  * Move the pointer one character **counterclockwise** or **clockwise**.
  * Type the character the pointer is **currently** on.



Given a string `word`, return the**minimum** number of seconds to type out the characters in `word`.

**Example 1:**
    
    
    **Input:** word = "abc"
    **Output:** 5
    **Explanation:** The characters are printed as follows:
    - Type the character 'a' in 1 second since the pointer is initially on 'a'.
    - Move the pointer clockwise to 'b' in 1 second.
    - Type the character 'b' in 1 second.
    - Move the pointer clockwise to 'c' in 1 second.
    - Type the character 'c' in 1 second.
    

**Example 2:**
    
    
    **Input:** word = "bza"
    **Output:** 7
    **Explanation:** The characters are printed as follows:
    - Move the pointer clockwise to 'b' in 1 second.
    - Type the character 'b' in 1 second.
    - Move the pointer counterclockwise to 'z' in 2 seconds.
    - Type the character 'z' in 1 second.
    - Move the pointer clockwise to 'a' in 1 second.
    - Type the character 'a' in 1 second.
    

**Example 3:**
    
    
    **Input:** word = "zjpc"
    **Output:** 34
    **Explanation:**
    The characters are printed as follows:
    - Move the pointer counterclockwise to 'z' in 1 second.
    - Type the character 'z' in 1 second.
    - Move the pointer clockwise to 'j' in 10 seconds.
    - Type the character 'j' in 1 second.
    - Move the pointer clockwise to 'p' in 6 seconds.
    - Type the character 'p' in 1 second.
    - Move the pointer counterclockwise to 'c' in 13 seconds.
    - Type the character 'c' in 1 second.
    

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Easiest Solution || Beats 100% || All Languages — [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1.java`](./Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1.java)

#### 📝 Explanation

**Intuition**

The idea is to move a pointer ('a') on a circular keyboard (26 letters) to type the given word. Since the keyboard is circular, we calculate the shortest distance in both clockwise and counterclockwise directions and take the minimum. Each move costs time, plus one extra second for typing the letter.
**Approach**

1. Start at 'a' and initialize answer = 0.
2. For each character in word:
    · Compute the clockwise and counterclockwise distances.
    · Take the minimum of the two.
· Add 1 for typing the letter.
· Update the pointer to the current character.
3. Return the total time.
**Complexity**

- Time complexity: O(N) (where N is the length of word, as we iterate once).

- Space complexity: O(1) (only a few variables are used, no extra space).

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/solutions/6599331/)_

```java
import java.util.*;

public class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1 {
    public int minTimeToType(String word) {
        int answer = 0;
        char pointer = 'a';

        for (char ch : word.toCharArray()) {
            int clockwise = Math.abs(ch - pointer);
            int counterclockwise = 26 - clockwise;
            answer += Math.min(clockwise, counterclockwise) + 1;
            pointer = ch;
        }

        return answer;
    }
}
```

### 💡 Approach 2: O(n) A beautiful solution with linear time and Math — [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2.java`](./Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

I won't say that I often make descriptions for tasks, but I really liked this task, I thought about it while I was driving in the car, and I was sure that I was somewhere nearby.

Initially, it seemed strange to me to actually do what is described in the algorithm, namely to take steps on the dial and so on, it seemed to me that there is a solution that is more elegant and simple, but with mathematics.

**Approach**

<!-- Describe your approach to solving the problem. -->

And so, we have a dial from a(1) to z(26) and we need to check how many steps we need from N to M, where N is our current letter and M is our expected one. It should be calculated using the formula

Okay, how many steps are there from a to z on the back of the dial? If you look at it, then there is only 1 step: a -> z, this is described more clearly when searching for c -> z:

But how do I get the expected result in 3 steps?

Using the formula:

Well, accordingly, we should calculate at least two calculations each time.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/solutions/7389910/)_

```java
import java.util.*;

public class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2 {
    public int minTimeToType(String word) {
        char[] arr = word.toCharArray();
        int res = Math.min(
                Math.abs('a' - arr[0]),
                Math.abs(Math.abs(arr[0] - 'a') - 26)
        );

        for (int i = 0, j = 1; i < arr.length; i++, j++) {
            if (j == arr.length) continue;
            char char1 = arr[i];
            char char2 = arr[j];

            res += Math.min(
                    Math.abs(char1 - char2),
                    Math.abs(Math.abs(char2 - char1) - 26)
            );
        }

        return res + arr.length;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1974_minimum_time_to_type_word_using_special_typewriter/java/Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1Test.java)
- [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1974_minimum_time_to_type_word_using_special_typewriter/java/Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
