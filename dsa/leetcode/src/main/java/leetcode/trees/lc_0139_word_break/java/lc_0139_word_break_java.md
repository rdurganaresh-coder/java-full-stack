<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #139 — Word Break

### *Trees & Tries · Array, Hash Table, String, Dynamic Programming, Trie, Memoization, Brute-Force Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#139** | 🟡 Medium | Array, Hash Table, String, Dynamic Programming, Trie, Memoization, Brute-Force Search | [`Solution0139_WordBreak_Approach1.java`](./Solution0139_WordBreak_Approach1.java) · [`Solution0139_WordBreak_Approach2.java`](./Solution0139_WordBreak_Approach2.java) · [`Solution0139_WordBreak_Approach3.java`](./Solution0139_WordBreak_Approach3.java) | [Open Problem](https://leetcode.com/problems/word-break/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and a dictionary of strings `wordDict`, return `true` if `s` can be segmented into a space-separated sequence of one or more dictionary words.

**Note** that the same word in the dictionary may be reused multiple times in the segmentation.

**Example 1:**
    
    
    **Input:** s = "leetcode", wordDict = ["leet","code"]
    **Output:** true
    **Explanation:** Return true because "leetcode" can be segmented as "leet code".
    

**Example 2:**
    
    
    **Input:** s = "applepenapple", wordDict = ["apple","pen"]
    **Output:** true
    **Explanation:** Return true because "applepenapple" can be segmented as "apple pen apple".
    Note that you are allowed to reuse a dictionary word.
    

**Example 3:**
    
    
    **Input:** s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
    **Output:** false
    

**Constraints:**

  * `1 <= s.length <= 300`
  * `1 <= wordDict.length <= 1000`
  * `1 <= wordDict[i].length <= 20`
  * `s` and `wordDict[i]` consist of only lowercase English letters.
  * All the strings of `wordDict` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0139_WordBreak_Approach1.java`](./Solution0139_WordBreak_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Recursion, Average O(2^n)
T(n) = T(n-1)+T(n-2)+...+T(1)
=> T(n+1) = T(n)+T(n-1)+T(n-2)+...+T(1)
=>T(n+1) = 2T(n)
* c++

* java is more expensive due to use of substring

2.  DFS with Memoization. There is redundancy in #1. A substr may be checked multiple times. We can cache the result by memoization. This is the optimal solution.
* c++  Average O(n^2) Time, O(n+d) space. wordDict.count(string) could be O(1) or O(n) depending on the hash function implementation, see [reference]().

* java O(n^3)

3. dp. For dp problems, many times we go into iterative dp directly without even thinking about dfs. This is a great example showing that dfs is better than dp. DFS returns as soon as it finds one way to break the word while dp computes if each substring starting/ending at i is breakable. The test cases of this problem do not show it but it is shown in a similar problem [Concatenated Words](https://discuss.leetcode.com/topic/78569/a-review-of-top-solutions).
* c++ Average O(n^2)

* java O(n^3)

4. BFS, Average O(n^2) BFS may be better than dp. In dp, for each index i, it checks if the substr starting at i can break. However, if the substr ending before i cannot break, then we do not have to check i. But this is the nature of dp, we visit all the states and derive the next state according to previous states and I don\'t find a way to improve the dp solution. BFS always starts from a valid index and may visit fewer states. This is similar to [Perfect Squares](https://discuss.leetcode.com/topic/57631/evolve-from-brute-force). But BFS is not guaranteed to be better than dp. If every index is a valid state, then BFS visits the same number of states as dp. The inner for loop of BFS looks more expensive than the inner for loop of dp. So I think which is better is case by case. In general, both BFS and dp visit all the states and are less efficient than dfs.

_Explanation source: [original post](https://leetcode.com/problems/word-break/solutions/43886/)_

```java
import java.util.*;

public class Solution0139_WordBreak_Approach1 {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        Queue<Integer> queue = new LinkedList<>();
        boolean[] seen = new boolean[s.length() + 1];
        queue.add(0);

        while (!queue.isEmpty()) {
            int start = queue.remove();
            if (start == s.length()) {
                return true;
            }

            for (int end = start + 1; end <= s.length(); end++) {
                if (seen[end]) {
                    continue;
                }

                if (words.contains(s.substring(start, end))) {
                    queue.add(end);
                    seen[end] = true;
                }
            }
        }

        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0139_WordBreak_Approach2.java`](./Solution0139_WordBreak_Approach2.java)

```java
import java.util.*;

public class Solution0139_WordBreak_Approach2 {
    private String s;
    private List<String> wordDict;
    private int[] memo;

    private boolean dp(int i) {
        if (i < 0) return true;

        if (memo[i] != -1) {
            return memo[i] == 1;
        }

        for (String word : wordDict) {
            // Handle out of bounds case
            if (i - word.length() + 1 < 0) {
                continue;
            }

            if (
                s.substring(i - word.length() + 1, i + 1).equals(word) &&
                dp(i - word.length())
            ) {
                memo[i] = 1;
                return true;
            }
        }

        memo[i] = 0;
        return false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        this.s = s;
        this.wordDict = wordDict;
        this.memo = new int[s.length()];
        Arrays.fill(this.memo, -1);
        return dp(s.length() - 1);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0139_WordBreak_Approach3.java`](./Solution0139_WordBreak_Approach3.java)

```java
import java.util.*;

public class Solution0139_WordBreak_Approach3 {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length()];
        for (int i = 0; i < s.length(); i++) {
            for (String word : wordDict) {
                // Handle out of bounds case
                if (i < word.length() - 1) {
                    continue;
                }

                if (i == word.length() - 1 || dp[i - word.length()]) {
                    if (
                        s.substring(i - word.length() + 1, i + 1).equals(word)
                    ) {
                        dp[i] = true;
                        break;
                    }
                }
            }
        }

        return dp[s.length() - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0139_WordBreak_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0139_word_break/java/Solution0139_WordBreak_Approach1Test.java)
- [`Solution0139_WordBreak_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0139_word_break/java/Solution0139_WordBreak_Approach2Test.java)
- [`Solution0139_WordBreak_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0139_word_break/java/Solution0139_WordBreak_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
