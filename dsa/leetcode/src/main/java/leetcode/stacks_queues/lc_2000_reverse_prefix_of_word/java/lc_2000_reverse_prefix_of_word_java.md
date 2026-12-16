<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2000 — Reverse Prefix of Word

### *Stacks & Queues · Two Pointers, String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2000** | 🟢 Easy | Two Pointers, String, Stack | [`Solution2000_ReversePrefixOfWord_Approach1.java`](./Solution2000_ReversePrefixOfWord_Approach1.java) · [`Solution2000_ReversePrefixOfWord_Approach2.java`](./Solution2000_ReversePrefixOfWord_Approach2.java) · [`Solution2000_ReversePrefixOfWord_Approach3.java`](./Solution2000_ReversePrefixOfWord_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-prefix-of-word/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** string `word` and a character `ch`, **reverse** the segment of `word` that starts at index `0` and ends at the index of the **first occurrence** of `ch` (**inclusive**). If the character `ch` does not exist in `word`, do nothing.

  * For example, if `word = "abcdefd"` and `ch = "d"`, then you should **reverse** the segment that starts at `0` and ends at `3` (**inclusive**). The resulting string will be `"_dcba_ efd"`.



Return _the resulting string_.

**Example 1:**
    
    
    **Input:** word = "_abcd_ efd", ch = "d"
    **Output:** "_dcba_ efd"
    **Explanation:** The first occurrence of "d" is at index 3. 
    Reverse the part of word from 0 to 3 (inclusive), the resulting string is "dcbaefd".
    

**Example 2:**
    
    
    **Input:** word = "_xyxz_ xe", ch = "z"
    **Output:** "_zxyx_ xe"
    **Explanation:** The first and only occurrence of "z" is at index 3.
    Reverse the part of word from 0 to 3 (inclusive), the resulting string is "zxyxxe".
    

**Example 3:**
    
    
    **Input:** word = "abcd", ch = "z"
    **Output:** "abcd"
    **Explanation:** "z" does not exist in word.
    You should not do any reverse operation, the resulting string is "abcd".
    

**Constraints:**

  * `1 <= word.length <= 250`
  * `word` consists of lowercase English letters.
  * `ch` is a lowercase English letter.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2000_ReversePrefixOfWord_Approach1.java`](./Solution2000_ReversePrefixOfWord_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

Given a string `word` and a character `ch`, reverse the segment of `word` up to and including the first occurrence of `ch`. If the character `ch` does not exist in the string, return the original string.

**\uD83D\uDCE5Input**

- A string `word` consisting of lowercase English letters (1 <= word.length <= 100).
- A character `ch` (1 <= ch <= 256).
**\uD83D\uDCE4Output**

- Return the string after reversing the segment of `word` up to and including the first occurrence of `ch`. If `ch` is not present in `word`, return the original string.

<!-- # \uD83E\uDDE0Thinking Behind the Solution:
1. **Understanding the Problem**: When I encountered the problem, it was clear that I needed to find the sum of distances from each node to all other nodes in the tree. This indicated that traversing the tree and gathering information about distances would be crucial.

2. **Properties of Trees**: I recognized that in a tree, there exists only one path between any two nodes. This simplified the problem compared to a general graph.

3. **DFS for Tree Traversal**: Given the nature of the problem and the structure of a tree, DFS felt like a natural choice for tree traversal. It allowed me to explore the tree deeply before backtracking, visiting each node exactly once.

4. **Counting Nodes and Distances**: During my DFS traversal, I decided to keep track of two important pieces of information:
   - `count[node]`: The number of nodes in the subtree rooted at `node`.
   - `res[node]`: The sum of distances of all nodes in the subtree rooted at `node`.

5. **DFS to Calculate Counts and Distances**: By recursively traversing the tree using DFS, I calculated `count[node]` and `res[node]` for each node. Starting from the root and moving downwards, I updated these values as I progressed.

6. **Second DFS for Adjustments**: After the first DFS, I needed to adjust the `res` values to account for distances from each node to all other nodes. This adjustment was done in a second DFS traversal, where I updated the `res` values based on the counts calculated earlier.

7. **Handling Parent-Child Relationships**: During DFS, it was crucial to avoid revisiting the parent node. I ensured this by checking if the current child node was not equal to the parent node.

8. **Returning the Result**: Once both DFS traversals were complete, I had the required `res` values, representing the sum of distances for each node. I returned this as the final result. -->
**\u2705Approach**

1. **Iterate Through the String:**
   - Start by iterating through the given string `word` character by character until you find the target character `ch`.
   - If the character `ch` is not found, return the original string `word`.

2. **Reverse the Prefix:**
   - Once the target character `ch` is found, reverse the substring from the beginning of the string up to and including the index of `ch`.
   - You can use slicing or other methods available in the programming language to reverse the substring.

3. **Concatenate the Reversed Prefix with the Remaining String:**
   - After reversing the prefix, concatenate it with the remaining part of the string after the index of `ch`.
   - This can be done using string concatenation or string joining methods depending on the programming language.

4. **Return the Modified String:**
   - Finally, return the modified string after reversing the prefix up to the first occurrence of the target character `ch`.

<!-- # Time Complexity:
- Constructing the graph: O(n), where n is the number of nodes.
- Performing DFS traversals: O(n), as each node is visited exactly once.
- Overall time complexity: O(n).

**Space Complexity**

- Space required for the graph representation: O(n).
- Space required for the `count` and `res` arrays: O(n).
- Overall space complexity: O(n). -->

<!-- # Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF:

Let\'s use the input `[17, 13, 11, 2, 3, 5, 7]` and go through each step of the simulation to reveal the cards in increasing order.

**Input**

Deck: `[17, 13, 11, 2, 3, 5, 7]`

**Step-by-Step Simulation**

1. **Sort the Deck**:
   - Sorted Deck: `[2, 3, 5, 7, 11, 13, 17]`

2. **Initialize Variables**:
   - `deck`: `[2, 3, 5, 7, 11, 13, 17]`
   - `n` (size of deck): `7`
   - `result`: `[0, 0, 0, 0, 0, 0, 0]` (initialized with zeros)
   - `indices`: `deque([0, 1, 2, 3, 4, 5, 6])`

**Simulation Process**

**1st Card (`2`)**

- `card`: `2`
- `idx` (popped from `indices`): `0`
- `result` after assigning `2` at `idx`: `[2, 0, 0, 0, 0, 0, 0]`
- `indices` after moving `next index: 1` to the end: `deque([2, 3, 4, 5, 6, 1])`

**2nd Card (`3`)**

- `card`: `3`
- `idx` (popped from `indices`): `2`
- `result` after assigning `3` at `idx`: `[2, 0, 3, 0, 0, 0, 0]`
- `indices` after moving `next index: 3` to the end: `deque([4, 5, 6, 1, 3])`

**3rd Card (`5`)**

- `card`: `5`
- `idx` (popped from `indices`): `4`
- `result` after assigning `5` at `idx`: `[2, 0, 3, 0, 5, 0, 0]`
- `indices` after moving `next index: 5` to the end: `deque([6, 1, 3, 5])`

**4th Card (`7`)**

- `card`: `7`
- `idx` (popped from `indices`): `6`
- `result` after assigning `7` at `idx`: `[2, 0, 3, 0, 5, 0, 7]`
- `indices` after moving `3` to the end: `deque([3, 5, 1])`

**5th Card (`11`)**

- `card`: `11`
- `idx` (popped from `indices`): `3`
- `result` after assigning `11` at `idx`: `[2, 0, 3, 11, 5, 0, 7]`
- `indices` after moving `4` to the end: `deque([1, 5])`

**6th Card (`13`)**

- `card`: `13`
- `idx` (popped from `indices`): `1`
- `result` after assigning `13` at `idx`: `[2, 13, 3, 11, 5, 0, 7]`
- `indices` after moving `5` to the end: `deque([5])`

**7th Card (`17`)**

- `card`: `17`
- `idx` (popped from `indices`): `6`
- `result` after assigning `17` at `idx`: `[2, 13, 3, 11, 5, 17, 7]`
- `indices` after moving `6` to the end: `deque([])`

**Final Result**

The `result` array after simulating the process will be `[2, 13, 3, 11, 5, 17, 7]`, which represents the deck of cards revealed in increasing order. -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/reverse-prefix-of-word/solutions/5093599/)_

```java
import java.util.*;

public class Solution2000_ReversePrefixOfWord_Approach1 {
    public String reversePrefix(String word, char ch) {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        int index = 0;
        while (index < word.length()) {
            stack.push(word.charAt(index));
            // Found ch
            if (word.charAt(index) == ch) {
                // Add characters through ch to the result in reverse order
                while (!stack.isEmpty()) {
                    result.append(stack.pop());
                }
                index++;
                // Add the rest of the characters to result
                while (index < word.length()) {
                    result.append(word.charAt(index));
                    index++;
                }
                return result.toString();
            }
            index++;
        }

        return word;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2000_ReversePrefixOfWord_Approach2.java`](./Solution2000_ReversePrefixOfWord_Approach2.java)

```java
import java.util.*;

public class Solution2000_ReversePrefixOfWord_Approach2 {
    public String reversePrefix(String word, char ch) {
        int chIndex = word.indexOf(ch);
        if (chIndex == -1) {
            return word;
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < word.length(); i++) {
            // Add characters through ch to the result in reverse order
            if (i <= chIndex) {
                result.append(word.charAt(chIndex - i));
            }
            // Add the rest of the characters to result
            else {
                result.append(word.charAt(i));
            }
        }

        return result.toString();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2000_ReversePrefixOfWord_Approach3.java`](./Solution2000_ReversePrefixOfWord_Approach3.java)

```java
import java.util.*;

public class Solution2000_ReversePrefixOfWord_Approach3 {
    public String reversePrefix(String word, char ch) {
        // Add characters to the result in the original order
        char[] result = word.toCharArray();
        int left = 0;

        for (int right = 0; right < word.length(); right++) {
            // We found ch - reverse characters up to ch by swapping
            if (result[right] == ch) {
                while (left < right) {
                    swap(result, left, right);
                    left++;
                    right--;
                }
                return new String(result);
            }
        }
        return word;
    }

    private void swap(char[] characters, int index1, int index2) {
        char temp = characters[index2];
        characters[index2] = characters[index1];
        characters[index1] = temp;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2000_ReversePrefixOfWord_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2000_reverse_prefix_of_word/java/Solution2000_ReversePrefixOfWord_Approach1Test.java)
- [`Solution2000_ReversePrefixOfWord_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2000_reverse_prefix_of_word/java/Solution2000_ReversePrefixOfWord_Approach2Test.java)
- [`Solution2000_ReversePrefixOfWord_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2000_reverse_prefix_of_word/java/Solution2000_ReversePrefixOfWord_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
