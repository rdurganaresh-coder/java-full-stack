<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2707 — Extra Characters in a String

### *Trees & Tries · Array, Hash Table, String, Dynamic Programming, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2707** | 🟡 Medium | Array, Hash Table, String, Dynamic Programming, Trie | [`Solution2707_ExtraCharactersInAString_Approach1.java`](./Solution2707_ExtraCharactersInAString_Approach1.java) · [`Solution2707_ExtraCharactersInAString_Approach2.java`](./Solution2707_ExtraCharactersInAString_Approach2.java) · [`Solution2707_ExtraCharactersInAString_Approach3.java`](./Solution2707_ExtraCharactersInAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/extra-characters-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` and a dictionary of words `dictionary`. You have to break `s` into one or more **non-overlapping** substrings such that each substring is present in `dictionary`. There may be some **extra characters** in `s` which are not present in any of the substrings.

Return _the**minimum** number of extra characters left over if you break up _`s` _optimally._

**Example 1:**
    
    
    **Input:** s = "leetscode", dictionary = ["leet","code","leetcode"]
    **Output:** 1
    **Explanation:** We can break s in two substrings: "leet" from index 0 to 3 and "code" from index 5 to 8. There is only 1 unused character (at index 4), so we return 1.
    
    

**Example 2:**
    
    
    **Input:** s = "sayhelloworld", dictionary = ["hello","world"]
    **Output:** 3
    **Explanation:** We can break s in two substrings: "hello" from index 3 to 7 and "world" from index 8 to 12. The characters at indices 0, 1, 2 are not used in any substring and thus are considered as extra characters. Hence, we return 3.
    

**Constraints:**

  * `1 <= s.length <= 50`
  * `1 <= dictionary.length <= 50`
  * `1 <= dictionary[i].length <= 50`
  * `dictionary[i]` and `s` consists of only lowercase English letters
  * `dictionary` contains distinct words

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2707_ExtraCharactersInAString_Approach1.java`](./Solution2707_ExtraCharactersInAString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Statement**

We are given a **string s and a dictionary of words**. The goal is to **break s** into one or more **non-overlapping substrings** such that each substring is present in the dictionary and **minimize the number of extra characters left over**.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**Dynamic Programming Approach:** We can solve this problem using dynamic programming. There are two **common approaches: bottom-up (iterative) and top-down (recursive with memoization)**. Both approaches aim to find the minimum extra characters from the end of the string to the beginning.

**Steps-**

1. **Initialization:** Initialize a **dynamic programming array (dp)** to store the minimum number of extra characters at each position in the string. **Initialize all elements in dp to a maximum value (e.g., -1 or a large number) to indicate that they haven\'t been calculated yet.**
2. **Bottom-Up (Iterative) Approach:**

    - **Start iterating** through the string s from **the end (right to left).**
    - For **each position i**, initialize dp[i] with a **value of 1 + dp[i + 1]**. This represents breaking the string after the current character and adding one extra character to the minimum extra characters found in the next position.
    - **Check for each word in the dictionary** if **it matches** the substring starting from the current position i. **If a match is found**, **update** **dp[i]** **to the minimum between its current value and** **dp[i + w.size()],** where w.size() is the length of the matched word.
    - **Continue this process** for all positions in the string s, and the final value of dp[0] will represent the minimum number of extra characters left over.

3. **Top-Down (Recursive with Memoization) Approach:**

    -** Define a recursive** function that starts from the beginning of the string s and calculates the minimum extra characters.
    - **Use an array (dp) to memoize intermediate results** to avoid redundant calculations. Initialize all elements in dp to a special value (e.g., -1) to indicate that they haven\'t been calculated yet.
    - In the recursive function, **if dp[i] is not yet calculated **(equals -1), **calculate it as follows:**
        - **a->** Initialize dp[i] **with a value of 1 + minExtraChar(s, dict, i + 1)**, representing breaking the string after the current character and adding one extra character to the minimum extra characters found in the next position.
        - **b->** **Check for each word in the dictionary** if it matches the substring starting from the current position i. **If a match is found**, **update dp[i] to the minimum between its current value and 1 + minExtraChar(s, dict, i + w.size())**, where w.size() is the length of the matched word.
    - **Return dp[0]**, which represents the minimum extra characters starting from position 0.

4. **Result:** **The result of either approach is the minimum number of extra characters left over** when optimally breaking up the string into substrings from the dictionary.
<!-- Describe your approach to solving the problem. -->

**Complexity**

**Bottom-Up (Iterative) Approach:**

- **Time Complexity (TC): O(NML)**, where N is the length of the input string s, M is the number of words in the dictionary, and L is the average length of words in the dictionary.
- **Space Complexity (SC): O(N)**, where N is the length of the input string s. We use an array dp of size N to store the minimum extra characters at each position.

**Top-Down (Recursive with Memoization) Approach:**

- **Time Complexity (TC): O(NML),** where N is the length of the input string s, M is the number of words in the dictionary, and L is the average length of words in the dictionary. This is because each position in the string is visited once for each word in the dictionary.
- **Space Complexity (SC): O(N)**, where N is the length of the input string s. We use an array dp of size N for memoization, and the recursive call stack can go up to a depth of N.

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

---

**Code  top-down dynamic programming.**

---
**Code  Bottom-up dynamic programming**

---
**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

_Explanation source: [original post](https://leetcode.com/problems/extra-characters-in-a-string/solutions/3990686/)_

```java
import java.util.*;

public class Solution2707_ExtraCharactersInAString_Approach1 {
    Integer[] memo;
    HashSet<String> dictionarySet;
    public int minExtraChar(String s, String[] dictionary) {
        int n = s.length();
        memo = new Integer[n];
        dictionarySet = new HashSet<>(Arrays.asList(dictionary));
        return dp(0, n, s);
    }
    private int dp(int start, int n, String s) {
        if (start == n) {
            return 0;
        }
        if (memo[start] != null) {
            return memo[start];
        }
        // To count this character as a left over character 
        // move to index 'start + 1'
        int ans = dp(start + 1, n, s) + 1;
        for (int end = start; end < n; end++) {
            var curr = s.substring(start, end + 1);
            if (dictionarySet.contains(curr)) {
                ans = Math.min(ans, dp(end + 1, n, s));
            }
        }

        return memo[start] = ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2707_ExtraCharactersInAString_Approach2.java`](./Solution2707_ExtraCharactersInAString_Approach2.java)

```java
import java.util.*;

public class Solution2707_ExtraCharactersInAString_Approach2 {
    public int minExtraChar(String s, String[] dictionary) {
        int n = s.length();
        var dictionarySet = new HashSet<>(Arrays.asList(dictionary));
        var dp = new int[n + 1];

        for (int start = n - 1; start >= 0; start--) {
            dp[start] = dp[start + 1] + 1;
            for (int end = start; end < n; end++) {
                var curr = s.substring(start, end + 1);
                if (dictionarySet.contains(curr)) {
                    dp[start] = Math.min(dp[start], dp[end + 1]);
                }
            }
        }

        return dp[0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2707_ExtraCharactersInAString_Approach3.java`](./Solution2707_ExtraCharactersInAString_Approach3.java)

```java
import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap();
    boolean is_word = false;
}

public class Solution2707_ExtraCharactersInAString_Approach3 {
    TrieNode root;
    Integer[] memo;
    public int minExtraChar(String s, String[] dictionary) {
        int n = s.length();
        root = buildTrie(dictionary);
        memo = new Integer[n + 1];
        return dp(0, n, s);
    }
    
    private int dp(int start, int n, String s) {
        if (start == n) {
            return 0;
        }
        if (memo[start] != null) {
            return memo[start];
        }

        TrieNode node = root;
        // To count this character as a left over character 
        // move to index 'start + 1'
        int ans = dp(start + 1, n, s) + 1;
        for (int end = start; end < n; end++) {
            char c = s.charAt(end);
            if (!node.children.containsKey(c)) {
                break;
            }
            node = node.children.get(c);
            if (node.is_word) {
                ans = Math.min(ans, dp(end + 1, n, s));
            }
        }
        
        return memo[start] = ans;
    }
    
    private TrieNode buildTrie(String[] dictionary) {
        TrieNode root = new TrieNode();
        for (String word : dictionary) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                node.children.putIfAbsent(c, new TrieNode());
                node = node.children.get(c);
            }
            node.is_word = true;
        }
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2707_ExtraCharactersInAString_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2707_extra_characters_in_a_string/java/Solution2707_ExtraCharactersInAString_Approach1Test.java)
- [`Solution2707_ExtraCharactersInAString_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2707_extra_characters_in_a_string/java/Solution2707_ExtraCharactersInAString_Approach2Test.java)
- [`Solution2707_ExtraCharactersInAString_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2707_extra_characters_in_a_string/java/Solution2707_ExtraCharactersInAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
