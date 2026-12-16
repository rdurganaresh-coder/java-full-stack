<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1717 — Maximum Score From Removing Substrings

### *Stacks & Queues · String, Stack, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1717** | 🟡 Medium | String, Stack, Greedy | [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach1.java`](./Solution1717_MaximumScoreFromRemovingSubstrings_Approach1.java) · [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach2.java`](./Solution1717_MaximumScoreFromRemovingSubstrings_Approach2.java) · [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach3.java`](./Solution1717_MaximumScoreFromRemovingSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-score-from-removing-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and two integers `x` and `y`. You can perform two types of operations any number of times.

  * Remove substring `"ab"` and gain `x` points. 
    * For example, when removing `"ab"` from `"c _ab_ xbae"` it becomes `"cxbae"`.
  * Remove substring `"ba"` and gain `y` points. 
    * For example, when removing `"ba"` from `"cabx _ba_ e"` it becomes `"cabxe"`.



Return _the maximum points you can gain after applying the above operations on_ `s`.

**Example 1:**
    
    
    **Input:** s = "cdbcbbaaabab", x = 4, y = 5
    **Output:** 19
    **Explanation:**
    - Remove the "ba" underlined in "cdbcbbaaa _ba_ b". Now, s = "cdbcbbaaab" and 5 points are added to the score.
    - Remove the "ab" underlined in "cdbcbbaa _ab_ ". Now, s = "cdbcbbaa" and 4 points are added to the score.
    - Remove the "ba" underlined in "cdbcb _ba_ a". Now, s = "cdbcba" and 5 points are added to the score.
    - Remove the "ba" underlined in "cdbc _ba_ ". Now, s = "cdbc" and 5 points are added to the score.
    Total score = 5 + 4 + 5 + 5 = 19.

**Example 2:**
    
    
    **Input:** s = "aabbaaxybbaabb", x = 5, y = 4
    **Output:** 20
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `1 <= x, y <= 10^4`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach1.java`](./Solution1717_MaximumScoreFromRemovingSubstrings_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                The bad news is time flies. The good news is you\'re the pilot.
            </b>
        </p>
        <p>
            --- Michael Altshuler ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given a string `s` and two integers `y` and `x`. You can do one of the following operations and want to get the maximum score possible:
- Delete substring "ab" and get `x` scores
- Delete substring "ba" and get `y` scores

**\uD83D\uDCE5\u2935\uFE0F Input**

- String `s`       |   s.length up to 10^5
- Integer `x`      |   x up to 10^4
- Integer `y`      |   y up to 10^4

**\uD83D\uDCE4\u2934\uFE0F Output**

The maximum possible score after deleting substrings.

---

**1\uFE0F\u20E3\uD83E\uDDE0 Approach 1: Greedy With Stack**

**\uD83E\uDD14 Intuition**

If you understand this approach - you will understand all others. Let\'s look closer at the problem:
- First of all, let\'s say we have string `aba`. What we want to remove here? Obviously we want to remove `ab` if `x > y` and `ba` in the other case. So this suggest that this problem is Greedy - we want to remove first all the substrings that will give us the most points.
- Now, you need only one pass to ensure that you removed all possible substrings `ab` or `ba`. Here\'s why, for example, if you removed all `ab` from initial `s` you will never get any `ab` while removing `ba` after that:
    - When you removed all `ab` you removed ALL `a` that have `b` on the right of it.
    - Let\'s say we removed `ba` now and get `ab` (character `a` from the left of the `b` and character `b` on the right of the `a`, so after deleting `ba` strings concatenate into `ab`).
    - But stop, **"character `b` on the fight of the `a`"**, but didn\'t I tell you one point back that we deleted ALL `a` that have `b` on right? This conclude my prove, you can prove so for `ba` as well, because situations are symmetrical.
- Now if you understand this points (and I strongly believe you do, if not - please be free to ask questions in comments), all that remains is the way we will remove this "ab" or "ba" which is technical problem. Let\'s look at the dry run for my explanations and then look at two ways to code this problem (second solution has the same logic)

**Dry run**

As you guys liked the idea of dry run let\'s look at this example:

`s = "axtababab"`
`x = 3`
`y = 4`

**Initial Conditions**

- String `s = "axtababab"`
- `x = 3`
- `y = 4`

**Determining the Order of Substring Removal**

- `top = "ba"`, `top_score = 4`
- `bot = "ab"`, `bot_score = 3`

**Dry Run Steps**

**Step 1: Remove "ba" Substrings (y > x)**

| Character | Stack      | Action                           | Resulting Stack | Points |
|-----------|------------|----------------------------------|-----------------|--------|
| a         | []         | Push \'a\'                         | [a]             | 0      |
| x         | [a]        | Push \'x\'                         | [a, x]          | 0      |
| t         | [a, x]     | Push \'t\'                         | [a, x, t]       | 0      |
| a         | [a, x, t]  | Push \'a\'                         | [a, x, t, a]    | 0      |
| b         | [a, x, t, a]| Push \'b\'                        | [a, x, t, a, b] | 0      |
| a         | [a, x, t, a, b]| "ba" found, pop \'b\', add 4 points| [a, x, t, a] | 4      |
| b         | [a, x, t, a]| Push \'b\'                        | [a, x, t, a, b] | 4      |
| a         | [a, x, t, a, b]| "ba" found, pop \'b\', add 4 points| [a, x, t, a] | 8      |
| b         | [a, x, t, a]| Push \'b\'                        | [a, x, t, a, b] | 8      |

- Stack after removing "ba" substrings: [a, x, t, a, b]

**Step 2: Remove "ab" Substrings**

| Character | New Stack  | Action                           | Resulting Stack | Points |
|-----------|------------|----------------------------------|-----------------|--------|
| a         | []         | Push \'a\'                         | [a]             | 8      |
| x         | [a]        | Push \'x\'                         | [a, x]          | 8      |
| t         | [a, x]     | Push \'t\'                         | [a, x, t]       | 8      |
| a         | [a, x, t]  | Push \'a\'                         | [a, x, t, a]    | 8      |
| b         | [a, x, t, a]| "ab" found, pop \'a\', add 3 points| [a, x, t]       | 11     |

**Final Result**

- Stack after removing "ab" substrings: [a, x, t]
- Total Points: 11

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize a variable `res` to 0 to store the total points.
- Check if `y` is greater than `x`.
  - If `y > x`, prioritize removing the substring "ba" first.
  - Otherwise, prioritize removing the substring "ab" first.
- Set the `top` substring and its score (`top_score`), and the `bot` substring and its score (`bot_score`) based on the comparison of `x` and `y`.
- Initialize an empty list `stack` to keep track of characters for removing the top substring.
- Iterate through each character in the string `s`.
  - If the current character is the second character of the `top` substring and the last character in the `stack` is the first character of the `top` substring:
    - Increment `res` by `top_score`.
    - Remove the last character from the `stack`.
  - Otherwise, add the current character to the `stack`.
- Initialize a new empty list `new_stack` to keep track of characters for removing the bot substring.
- Iterate through each character in the `stack`.
  - If the current character is the second character of the `bot` substring and the last character in the `new_stack` is the first character of the `bot` substring:
    - Increment `res` by `bot_score`.
    - Remove the last character from the `new_stack`.
  - Otherwise, add the current character to the `new_stack`.
- Return the total points stored in `res`.

**\uD83D\uDCD8 Complexity Analysis**

- \u23F0 Time complexity: O(n), since we iterate through stacks of size up to n twice -> O(n)
- \uD83E\uDDFA Space complexity: O(n), since we use two stacks of size up to n -> O(n)

**\uD83D\uDCBB Code**

**2\uFE0F\u20E3\uD83C\uDFC6 Approach 2: Directly Modifying String (still greddy)**

**\uD83E\uDD14 Intuition**

Intuition for this approach is the same as for the previous one. All changed - now we directly modify string instead of using additional stacks. Alas, in languages like Python or JavaScript space complexity still will be O(n) because string data types of this languages are immutable and we need to convert string to array in order to work with it like in C++, although if we don\'t consider this specifics about languages this is still O(1) SC.

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Define a helper function `remove_pairs` that takes a string `string` and a target substring `target` and returns a tuple containing the modified string and the count of removed target substrings.
  - Initialize `write_ind` to 0 for tracking the position to write the next character.
  - Initialize `counting` to 0 to count occurrences of the target substring.
  - Iterate through each character in the input string:
    - Write the current character to the position indicated by `write_ind`.
    - Increment `write_ind` by 1.
    - If `write_ind` is at least 2, check if the last two characters form the target substring:
      - If they do, increment `counting` and decrement `write_ind` by 2 to remove the target substring.
  - Return a tuple containing the modified string (up to `write_ind`) and the count of removed target substrings.
- Initialize a variable `res` to 0 to store the total points.
- Check if `y` is greater than `x`:
  - If `y > x`, prioritize removing the substring "ba" first.
  - Otherwise, prioritize removing the substring "ab" first.
- Set the `top` substring and its score (`top_score`), and the `bot` substring and its score (`bot_score`) based on the comparison of `x` and `y`.
- Call the `remove_pairs` function with the string `s` and the `top` substring.
  - Store the modified string in `remainder` and the count of removed `top` substrings in `c`.
  - Increment `res` by `c` times `top_score`.
- Call the `remove_pairs` function again with the `remainder` string and the `bot` substring.
  - Increment `res` by the count of removed `bot` substrings times `bot_score`.
- Return the total points stored in `res`.

**\uD83D\uDCD5 Complexity Analysis**

- \u23F0 Time complexity: O(n), since we go through string two times -> O(n)
- \uD83E\uDDFA Space complexity: O(1) or O(n), since we modifying string in-place O(1) but in some languages this is impossible which leads us to O(n)

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-from-removing-substrings/solutions/5464043/)_

```java
import java.util.*;

public class Solution1717_MaximumScoreFromRemovingSubstrings_Approach1 {

    public int maximumGain(String s, int x, int y) {
        int totalScore = 0;
        String highPriorityPair = x > y ? "ab" : "ba";
        String lowPriorityPair = highPriorityPair.equals("ab") ? "ba" : "ab";

        // First pass: remove high priority pair
        String stringAfterFirstPass = removeSubstring(s, highPriorityPair);
        int removedPairsCount =
            (s.length() - stringAfterFirstPass.length()) / 2;

        // Calculate score from first pass
        totalScore += removedPairsCount * Math.max(x, y);

        // Second pass: remove low priority pair
        String stringAfterSecondPass = removeSubstring(
            stringAfterFirstPass,
            lowPriorityPair
        );
        removedPairsCount = (stringAfterFirstPass.length() -
            stringAfterSecondPass.length()) /
        2;

        // Calculate score from second pass
        totalScore += removedPairsCount * Math.min(x, y);

        return totalScore;
    }

    private String removeSubstring(String input, String targetPair) {
        Stack<Character> charStack = new Stack<>();

        // Iterate through each character in the input string
        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);

            // Check if current character forms the target pair with the top of the stack
            if (
                currentChar == targetPair.charAt(1) &&
                !charStack.isEmpty() &&
                charStack.peek() == targetPair.charAt(0)
            ) {
                charStack.pop(); // Remove the matching character from the stack
            } else {
                charStack.push(currentChar);
            }
        }

        // Reconstruct the remaining string after removing target pairs
        StringBuilder remainingChars = new StringBuilder();
        while (!charStack.isEmpty()) {
            remainingChars.append(charStack.pop());
        }
        return remainingChars.reverse().toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach2.java`](./Solution1717_MaximumScoreFromRemovingSubstrings_Approach2.java)

```java
import java.util.*;

public class Solution1717_MaximumScoreFromRemovingSubstrings_Approach2 {

    public int maximumGain(String s, int x, int y) {
        StringBuilder text = new StringBuilder(s);
        int totalPoints = 0;

        if (x > y) {
            // Remove "ab" first (higher points), then "ba"
            totalPoints += removeSubstring(text, "ab", x);
            totalPoints += removeSubstring(text, "ba", y);
        } else {
            // Remove "ba" first (higher or equal points), then "ab"
            totalPoints += removeSubstring(text, "ba", y);
            totalPoints += removeSubstring(text, "ab", x);
        }

        return totalPoints;
    }

    private int removeSubstring(
        StringBuilder inputString,
        String targetSubstring,
        int pointsPerRemoval
    ) {
        int totalPoints = 0;
        int writeIndex = 0;

        // Iterate through the string
        for (int readIndex = 0; readIndex < inputString.length(); readIndex++) {
            // Add the current character
            inputString.setCharAt(writeIndex++, inputString.charAt(readIndex));

            // Check if we've written at least two characters and
            // they match the target substring
            if (
                writeIndex > 1 &&
                inputString.charAt(writeIndex - 2) ==
                targetSubstring.charAt(0) &&
                inputString.charAt(writeIndex - 1) == targetSubstring.charAt(1)
            ) {
                writeIndex -= 2; // Move write index back to remove the match
                totalPoints += pointsPerRemoval;
            }
        }

        // Trim the StringBuilder to remove any leftover characters
        inputString.setLength(writeIndex);

        return totalPoints;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach3.java`](./Solution1717_MaximumScoreFromRemovingSubstrings_Approach3.java)

```java
import java.util.*;

public class Solution1717_MaximumScoreFromRemovingSubstrings_Approach3 {

    public int maximumGain(String s, int x, int y) {
        // Ensure "ab" always has higher points than "ba"
        if (x < y) {
            // Swap points
            int temp = x;
            x = y;
            y = temp;
            // Reverse the string to maintain logic
            s = new StringBuilder(s).reverse().toString();
        }

        int aCount = 0, bCount = 0, totalPoints = 0;

        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            if (currentChar == 'a') {
                aCount++;
            } else if (currentChar == 'b') {
                if (aCount > 0) {
                    // Can form "ab", remove it and add points
                    aCount--;
                    totalPoints += x;
                } else {
                    // Can't form "ab", keep 'b' for potential future "ba"
                    bCount++;
                }
            } else {
                // Non 'a' or 'b' character encountered
                // Calculate points for any remaining "ba" pairs
                totalPoints += Math.min(bCount, aCount) * y;
                // Reset counters for next segment
                aCount = bCount = 0;
            }
        }

        // Calculate points for any remaining "ba" pairs at the end
        totalPoints += Math.min(bCount, aCount) * y;

        return totalPoints;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1717_maximum_score_from_removing_substrings/java/Solution1717_MaximumScoreFromRemovingSubstrings_Approach1Test.java)
- [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1717_maximum_score_from_removing_substrings/java/Solution1717_MaximumScoreFromRemovingSubstrings_Approach2Test.java)
- [`Solution1717_MaximumScoreFromRemovingSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1717_maximum_score_from_removing_substrings/java/Solution1717_MaximumScoreFromRemovingSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
