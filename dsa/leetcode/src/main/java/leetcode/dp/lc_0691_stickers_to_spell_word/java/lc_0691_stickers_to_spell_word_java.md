<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #691 — Stickers to Spell Word

### *Dynamic Programming · Array, Hash Table, String, Dynamic Programming, Backtracking, Bit Manipulation, Memoization, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#691** | 🔴 Hard | Array, Hash Table, String, Dynamic Programming, Backtracking, Bit Manipulation, Memoization, Bitmask | [`Solution0691_StickersToSpellWord_Approach1.java`](./Solution0691_StickersToSpellWord_Approach1.java) · [`Solution0691_StickersToSpellWord_Approach2.java`](./Solution0691_StickersToSpellWord_Approach2.java) | [Open Problem](https://leetcode.com/problems/stickers-to-spell-word/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We are given `n` different types of `stickers`. Each sticker has a lowercase English word on it.

You would like to spell out the given string `target` by cutting individual letters from your collection of stickers and rearranging them. You can use each sticker more than once if you want, and you have infinite quantities of each sticker.

Return _the minimum number of stickers that you need to spell out_`target`. If the task is impossible, return `-1`.

**Note:** In all test cases, all words were chosen randomly from the `1000` most common US English words, and `target` was chosen as a concatenation of two random words.

**Example 1:**
    
    
    **Input:** stickers = ["with","example","science"], target = "thehat"
    **Output:** 3
    **Explanation:**
    We can use 2 "with" stickers, and 1 "example" sticker.
    After cutting and rearrange the letters of those stickers, we can form the target "thehat".
    Also, this is the minimum number of stickers necessary to form the target string.
    

**Example 2:**
    
    
    **Input:** stickers = ["notice","possible"], target = "basicbasic"
    **Output:** -1
    Explanation:
    We cannot form the target "basicbasic" from cutting letters from the given stickers.
    

**Constraints:**

  * `n == stickers.length`
  * `1 <= n <= 50`
  * `1 <= stickers[i].length <= 10`
  * `1 <= target.length <= 15`
  * `stickers[i]` and `target` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0691_StickersToSpellWord_Approach1.java`](./Solution0691_StickersToSpellWord_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Model the problem in terms of a graph.

- A string represents a vertex.
- Define *applying a sticker* on a string as a new string having the union of characters from both strings. With that definition, each vertex has  edges corresponding to applying each sticker  on current vertex string.
- Our goal is to find the length of shortest path from empty string  vertex to  string vertex.

Once we see this modelling, BFS suits perfectly for our use case.

Some notes with regards to my implementation below:
* I am finding the shortest path from  string to empty string  with the definition of *applying a sticker* reversed i.e. removing the sticker characters from current string.
* **Optimization 1** ([from Solution article](https://leetcode.com/problems/stickers-to-spell-word/solution/)): we only need to concern ourselves with characters present in  string so no need to keep all 26 characters.
* **Optimization 2** ([from Solution article](https://leetcode.com/problems/stickers-to-spell-word/solution/)): we can ignore all the dominated stickers from consideration. For example, let\'s say \'s and \'s are required in , it is always better to choose sticker  over sticker  because either of them count as 1 only but choosing former gives us 1  extra. So we can say that sticker  is dominated by some other sticker () and an optimal solution can always be found without using it.
* **Optimization 3**: Only apply stickers (i.e. explore the edges) which remove the first character from current string (vertex). *How does that still guarantee correctness?* Reason: If stickers s1 -> s1 -> s2 -> s3 is the shortest path to our destination then so is s2 -> s1 -> s3 -> s1 or any other permutation of s1, s1, s2 and s3 since order of applying stickers don\'t matter to the final result. So we might be applying only selected stickers (exploring less edges) now but first character might change for subsequent vertices and then we might apply other stickers ensuring that we\'re moving towards atleast some permutation of the optimal combination of stickers.

**Complexity analysis:**
This part is easy for most problems but not this one.
Let T = no of characters in , S = no of , D = no of distinct characters in .
1. Calculating frequencies for target and stickers: O(S\\*26 + S\\*D) = O(26\\*S) (since D <= 26) = O(S)
2. Removing dominated stickers: O(S<sup>2</sup>\\*D) = O(S<sup>2</sup>)
3. During BFS, let\'s say no of vertices we explore are V (we\'ll figure out its value in a minute), then time spent per vertex: O(S\\*D) = O(S)

How many vertices can we explore in the worst case?
Let\'s f(1), f(2), ... f(D) be the frequencies of each distinct character in , then we\'d explore (in the worst case) all the strings possible using these characters but never exceeding corresponding frequencies. So each character\'s frequency could independently range from 0 to f(i) essentially giving us the result as R = (f(1) + 1) * (f(2) + 1) * ... (f(D)+1). BTW this is identical to calculating number of factors of a number using its prime factorization.

For what values of D and f(i) is this expression R maximized? We can choose f(i) = 1 for each character which means D = T.
V = (1 + 1) * (1 + 1) ... (D = T times) = O(2<sup>T</sup>)

Time complexity: O(S + S<sup>2</sup> + V * S) = O(S<sup>2</sup> + 2<sup>T</sup> * S)
Space complexity: O(V) = O(2<sup>T</sup>)

_Explanation source: [original post](https://leetcode.com/problems/stickers-to-spell-word/solutions/962702/)_

```java
import java.util.*;

public class Solution0691_StickersToSpellWord_Approach1 {
    int best;
    int[][] stickersCount;
    int[] targetCount;

    public void search(int ans, int row) {
        if (ans >= best) return;
        if (row == stickersCount.length) {
            for (int c: targetCount) if (c > 0) return;
            best = ans;
            return;
        }

        int used = 0;
        for (int i = 0; i < stickersCount[row].length; i++) {
            if (targetCount[i] > 0 && stickersCount[row][i] > 0) {
                used = Math.max(used, (targetCount[i] - 1) / stickersCount[row][i] + 1);
            }
        }
        for (int i = 0; i < stickersCount[row].length; i++) {
            targetCount[i] -= used * stickersCount[row][i];
        }

        search(ans + used, row + 1);
        while (used > 0) {
            for (int i = 0; i < stickersCount[row].length; i++) {
                targetCount[i] += stickersCount[row][i];
            }
            used--;
            search(ans + used, row + 1);
        }
    }

    public int minStickers(String[] stickers, String target) {
        int[] targetNaiveCount = new int[26];
        for (char c: target.toCharArray()) targetNaiveCount[c - 'a']++;

        int[] index = new int[26];
        int t = 0;
        for (int i = 0; i < 26; i++) {
            if (targetNaiveCount[i] > 0) {
                index[i] = t++;
            } else {
                index[i] = -1;
            }
        }

        targetCount = new int[t];
        t = 0;
        for (int c: targetNaiveCount) if (c > 0) {
            targetCount[t++] = c;
        }

        stickersCount = new int[stickers.length][t];
        for (int i = 0; i < stickers.length; i++) {
            for (char c: stickers[i].toCharArray()) {
                int j = index[c - 'a'];
                if (j >= 0) stickersCount[i][j]++;
            }
        }

        int anchor = 0;
        for (int i = 0; i < stickers.length; i++) {
            for (int j = anchor; j < stickers.length; j++) if (j != i) {
                boolean dominated = true;
                for (int k = 0; k < t; k++) {
                    if (stickersCount[i][k] > stickersCount[j][k]) {
                        dominated = false;
                        break;
                    }
                }

                if (dominated) {
                    int[] tmp = stickersCount[i];
                    stickersCount[i] = stickersCount[anchor];
                    stickersCount[anchor++] = tmp;
                    break;
                }
            }
        }

        best = target.length() + 1;
        search(0, anchor);
        return best <= target.length() ? best : -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0691_StickersToSpellWord_Approach2.java`](./Solution0691_StickersToSpellWord_Approach2.java)

```java
import java.util.*;

public class Solution0691_StickersToSpellWord_Approach2 {
    public int minStickers(String[] stickers, String target) {
        int N = target.length();
        int[] dp = new int[1 << N];
        for (int i = 1; i < 1 << N; i++) dp[i] = -1;

        for (int state = 0; state < 1 << N; state++) {
            if (dp[state] == -1) continue;
            for (String sticker: stickers) {
                int now = state;
                for (char letter: sticker.toCharArray()) {
                    for (int i = 0; i < N; i++) {
                        if (((now >> i) & 1) == 1) continue;
                        if (target.charAt(i) == letter) {
                            now |= 1 << i;
                            break;
                        }
                    }
                }
                if (dp[now] == -1 || dp[now] > dp[state] + 1) {
                    dp[now] = dp[state] + 1;
                }
            }
        }
        return dp[(1 << N) - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0691_StickersToSpellWord_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0691_stickers_to_spell_word/java/Solution0691_StickersToSpellWord_Approach1Test.java)
- [`Solution0691_StickersToSpellWord_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0691_stickers_to_spell_word/java/Solution0691_StickersToSpellWord_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
