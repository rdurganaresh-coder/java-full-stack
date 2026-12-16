<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3441 — Minimum Cost Good Caption

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3441** | 🔴 Hard | String, Dynamic Programming | [`Solution3441_MinimumCostGoodCaption_Approach1.java`](./Solution3441_MinimumCostGoodCaption_Approach1.java) · [`Solution3441_MinimumCostGoodCaption_Approach2.java`](./Solution3441_MinimumCostGoodCaption_Approach2.java) · [`Solution3441_MinimumCostGoodCaption_Approach3.java`](./Solution3441_MinimumCostGoodCaption_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-good-caption/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `caption` of length `n`. A **good** caption is a string where **every** character appears in groups of **at least 3** consecutive occurrences.

For example:

  * `"aaabbb"` and `"aaaaccc"` are **good** captions.
  * `"aabbb"` and `"ccccd"` are **not** good captions.



You can perform the following operation **any** number of times:

Choose an index `i` (where `0 <= i < n`) and change the character at that index to either:

  * The character immediately **before** it in the alphabet (if `caption[i] != 'a'`).
  * The character immediately **after** it in the alphabet (if `caption[i] != 'z'`).



Your task is to convert the given `caption` into a **good** caption using the **minimum** number of operations, and return it. If there are **multiple** possible good captions, return the **lexicographically smallest** one among them. If it is **impossible** to create a good caption, return an empty string `""`.

**Example 1:**

**Input:** caption = "cdcd"

**Output:** "cccc"

**Explanation:**

It can be shown that the given caption cannot be transformed into a good caption with fewer than 2 operations. The possible good captions that can be created using exactly 2 operations are:

  * `"dddd"`: Change `caption[0]` and `caption[2]` to their next character `'d'`.
  * `"cccc"`: Change `caption[1]` and `caption[3]` to their previous character `'c'`.



Since `"cccc"` is lexicographically smaller than `"dddd"`, return `"cccc"`.

**Example 2:**

**Input:** caption = "aca"

**Output:** "aaa"

**Explanation:**

It can be proven that the given caption requires at least 2 operations to be transformed into a good caption. The only good caption that can be obtained with exactly 2 operations is as follows:

  * Operation 1: Change `caption[1]` to `'b'`. `caption = "aba"`.
  * Operation 2: Change `caption[1]` to `'a'`. `caption = "aaa"`.



Thus, return `"aaa"`.

**Example 3:**

**Input:** caption = "bc"

**Output:** ""

**Explanation:**

It can be shown that the given caption cannot be converted to a good caption by using any number of operations.

**Constraints:**

  * `1 <= caption.length <= 5 * 10^4`
  * `caption` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: [C++/Python/Java] Simplest Approach 🚀 with Full Explanation — [`Solution3441_MinimumCostGoodCaption_Approach1.java`](./Solution3441_MinimumCostGoodCaption_Approach1.java)

#### 📝 Explanation

**🚀 Approach**

- The approach for this question is to start traversing from the back using a `dp` vector and looking for changes which would be the most cost-effective , where `dp[i]` stores the cost of changes upto `i'th` index.
- We will also need to maintain a different vector to track the best way of transitioning to the elements earlier in the string to get the lexographically smallest result.
- We need to simultaneously check whether the characters present have been present 3 times in a row or not.
- But if you switch to the immediate character before or after , it would be really expensive!! Do you think you really have that type of money to afford that hahaha?
- I don't think so. Therefore , while switching we can just go for the least expensive one after going through all changes out of 26 letters.
- Lastly we can then just return the lexographically smallest string if we find multiple answers.

---
**🔍 Why to start from last?**

- While using `dp` here , its recommended to start solving from bottom-up approach i.e from the smaller subproblems , therefore we start from the end.
- Using this also helps us to maintain a lexographically small string.

---
**🛠️ Implementation For This**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-good-caption/solutions/6357994/)_

```java
import java.util.*;

// By @Arnab
public class Solution3441_MinimumCostGoodCaption_Approach1 {
    private static final int INF = Integer.MAX_VALUE / 2;

    public String minCostGoodCaption(String caption) {
        int n = caption.length();
        if (n < 3) return "";

        char[] arr = caption.toCharArray();
        int[][] prefixCost = new int[n + 1][26];

        for (int i = 0; i < n; i++) {
            int orig = arr[i] - 'a';
            for (int c = 0; c < 26; c++) {
                prefixCost[i + 1][c] = prefixCost[i][c] + Math.abs(orig - c);
            }
        }

        int[] dp = new int[n + 1];
        int[] nextIndex = new int[n + 1];
        int[] nextChar = new int[n + 1];
        int[] blockLen = new int[n + 1];

        for (int i = 0; i < n; i++) {
            dp[i] = INF;
            nextIndex[i] = -1;
            nextChar[i] = -1;
            blockLen[i] = 0;
        }
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int l = 3; l <= 5; l++) {
                if (i + l <= n) {
                    int bestLetter = 0, bestCost = INF;
                    for (int c = 0; c < 26; c++) {
                        int costBlock = prefixCost[i + l][c] - prefixCost[i][c];
                        if (costBlock < bestCost) {
                            bestCost = costBlock;
                            bestLetter = c;
                        }
                    }

                    int costCandidate = dp[i + l] + bestCost;
                    if (costCandidate < dp[i]) {
                        dp[i] = costCandidate;
                        nextIndex[i] = i + l;
                        nextChar[i] = bestLetter;
                        blockLen[i] = l;
                    } else if (costCandidate == dp[i]) {
                        int cmp = compareSolutions(i, i, nextChar[i], blockLen[i], nextIndex[i],
                                bestLetter, l, (i + l), nextIndex, nextChar, blockLen, n, dp);
                        if (cmp > 0) {
                            nextIndex[i] = i + l;
                            nextChar[i] = bestLetter;
                            blockLen[i] = l;
                        }
                    }
                }
            }
        }

        if (dp[0] >= INF) return "";

        StringBuilder sb = new StringBuilder(n);
        int idx = 0;
        while (idx < n) {
            int len = blockLen[idx];
            int c = nextChar[idx];
            for (int k = 0; k < len; k++) {
                sb.append((char) ('a' + c));
            }
            idx = nextIndex[idx];
        }
        return sb.toString();
    }

    private int compareSolutions(int startPos, int oldPos, int oldLetter, int oldLen, int oldNext,
                                 int newLetter, int newLen, int newNext, int[] nextIndex,
                                 int[] nextChar, int[] blockLen, int n, int[] dp) {
        int offsetOld = 0, offsetNew = 0;
        int curOldPos = oldPos, curNewPos = startPos;
        int letOld = oldLetter, letNew = newLetter;
        int lenOld = oldLen, lenNew = newLen;
        int nxtOld = oldNext, nxtNew = newNext;

        while (true) {
            if (letOld != letNew) return (letOld < letNew) ? -1 : 1;

            int remainOld = lenOld - offsetOld, remainNew = lenNew - offsetNew;
            int step = Math.min(remainOld, remainNew);
            offsetOld += step;
            offsetNew += step;

            if (offsetOld == lenOld && offsetNew == lenNew) {
                if (nxtOld == n && nxtNew == n) return 0;
                if (nxtOld == n) return -1;
                if (nxtNew == n) return 1;
                curOldPos = nxtOld;
                letOld = nextChar[curOldPos];
                lenOld = blockLen[curOldPos];
                nxtOld = nextIndex[curOldPos];
                offsetOld = 0;

                curNewPos = nxtNew;
                letNew = nextChar[curNewPos];
                lenNew = blockLen[curNewPos];
                nxtNew = nextIndex[curNewPos];
                offsetNew = 0;
            } else if (offsetOld == lenOld) {
                if (nxtOld == n) return -1;
                curOldPos = nxtOld;
                letOld = nextChar[curOldPos];
                lenOld = blockLen[curOldPos];
                nxtOld = nextIndex[curOldPos];
                offsetOld = 0;
            } else if (offsetNew == lenNew) {
                if (nxtNew == n) return 1;
                curNewPos = nxtNew;
                letNew = nextChar[curNewPos];
                lenNew = blockLen[curNewPos];
                nxtNew = nextIndex[curNewPos];
                offsetNew = 0;
            }
        }
    }
}
```

### 💡 Approach 2: Recursive DP, Easy To Understand 🚀, Built from Basics, Find minimum cost then generate string. — [`Solution3441_MinimumCostGoodCaption_Approach2.java`](./Solution3441_MinimumCostGoodCaption_Approach2.java)

#### 📝 Explanation

**Intuition**

We can only change the flow of characters only if the count of previous consecutive  characters  is greater than or equal to 3 else we want to continue with the previously chosen character, this was the base intiution

**Approach**

DP - Memoisation as depth can go up till only 5 * 10000 where memoisation works fine
//start with a new charater
i can start with a new character only if the consecutive count of my previously character is 3
or else i will continue with the same character taking up the cost to convert i will move to next index

at the end only if the cnt is 3 i can conclude the arrangement else i cannot end there.

This helps us find the minimum number of moves then we can generate our string from the dp

there are many ways for that but i find this method of generation using another recursive function easy and intuitive

**Complexity**

- Time complexity: $$O(N * 26 * 3) $$
- N -> String length
- 26 -> trying out all possibilities for each and every character
- 3 -> for each and every count
- Space complexity: $$ N * 26 * 3 $$

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-good-caption/solutions/6358189/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3441_MinimumCostGoodCaption_Approach2 {
    int[][][] dp = new int[50001][30][5];

    public int f(int i, int cnt, char pre, String str) {
        if (i >= str.length()) {
            if (cnt != 3) {
                return str.length() * 26;
            }
            return 0;
        }
        if (dp[i][pre - 'a'][cnt] != -1) return dp[i][pre - 'a'][cnt];
        int ans = str.length() * 26;
        if (cnt == 3 || i == 0) {
            for (char ch = 'a'; ch <= 'z'; ch++) {
                ans = Math.min(ans, Math.abs(str.charAt(i) - ch) + f(i + 1, ch == pre ? 3 : 1, ch, str));
            }
        } else {
            ans = Math.min(ans, Math.abs(str.charAt(i) - pre) + f(i + 1, cnt + 1, pre, str));
        }
        return dp[i][pre - 'a'][cnt] = ans;
    }

    public void f1(int i, int cnt, char pre, String str, StringBuilder c) {
        if (i >= str.length()) return;
        int ans = str.length() * 26;
        char me = ' ';
        if (cnt == 3 || i == 0) {
            for (char ch = 'a'; ch <= 'z'; ch++) {
                if (Math.abs(str.charAt(i) - ch) + f(i + 1, ch == pre ? 3 : 1, ch, str) < ans) {
                    ans = Math.abs(str.charAt(i) - ch) + f(i + 1, ch == pre ? 3 : 1, ch, str);
                    me = ch;
                }
            }
        } else {
            me = pre;
            ans = Math.min(ans, Math.abs(str.charAt(i) - pre) + f(i + 1, cnt + 1, pre, str));
        }
        c.append(me);
        if (pre != me) {
            f1(i + 1, 1, me, str, c);
        } else {
            f1(i + 1, Math.min(3, cnt + 1), me, str, c);
        }
    }

    public String minCostGoodCaption(String str) {
        int n = str.length();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 30; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        if (n < 3) return "";
        f(0, 0, '{', str);
        StringBuilder ans = new StringBuilder();
        f1(0, 0, '{', str, ans);
        return ans.toString();
    }
}
```

### 💡 Approach 3: First we DP then we build the result — [`Solution3441_MinimumCostGoodCaption_Approach3.java`](./Solution3441_MinimumCostGoodCaption_Approach3.java)

#### 📝 Explanation

**Intuition**

I see many solutions using bottom-up DP on reversed strings. Here my 5 cents with top-down DP without reversing.
Finding the min cost is giving DP but to build the actual string we need to think thoroughly.
A few key observations:
- We can only check for captions of length 3, 4 and 5. Length 6 can be derived as 3 + 3 without loss in generality.
- Suppose that we are at an index `i` and we found the caption with the same cost as our current result candidate. In this rare case we need to **traverse the whole result and compare**. This will happen very rarely and won't break the overall complexity.
- After the DP logic we go back to DP table and build the result string.

**Approach**

Going top-down memorizing the State at every index.
State object has
- len - length of current subcapture
- ch - character minimizing the cost
- count - the actual cost

This will help us to compare resulting strings and build the result in the end.
At each index we check 3 length possibilities (3, 4, 5). Then we compare them. If for some reason we have a situation such as (`uuuwww` vs `uuuuww`) - we need to traverse down the DP table to find which one is alphabetically less.

**Complexity**

- Time complexity:
$$O(n*26)$$ - approximately for DP. Excluding the long comparisons which can be up to $$O(n)$$.

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-good-caption/solutions/6475431/)_

```java
import java.util.*;

public class Solution3441_MinimumCostGoodCaption_Approach3 {
    public String minCostGoodCaption(String caption) {
        if (caption.length() < 3) {
            return "";
        }
        char[] arr = caption.toCharArray();
        State[] dp = new State[arr.length];
        State state = go(dp, arr, 0);
        char[] res = new char[arr.length];
        int ix = 0;
        while (ix < arr.length) {
            for (int i = 0; i < state.len; i++) {
                res[ix++] = state.ch;
            }
            if (ix < arr.length - 1) {
                state = dp[ix];
            }
        }
        return new String(res);
    }

    static State go(State[] dp, char[] arr, int ix) {
        if (ix == arr.length) {
            return new State(); // terminal
        }
        if (ix > arr.length - 3) {
            return null; // invalid
        }
        if (dp[ix] != null) {
            return dp[ix];
        }
        // len=3
        State res = min(arr, ix, 3);
        State tmp = go(dp, arr, ix + 3);
        if (tmp != null) {
            res.count += tmp.count;
        } else {
            res = null;
        }
        // len=4
        if (ix <= arr.length - 4) {
            State m = min(arr, ix, 4);
            tmp = go(dp, arr, ix + 4);
            if (tmp != null) {
                m.count += tmp.count;
                if (less(dp, m, res, ix)) {
                    res = m;
                }
            }
        }
        // len=5
        if (ix <= arr.length - 5) {
            State m = min(arr, ix, 5);
            tmp = go(dp, arr, ix + 5);
            if (tmp != null) {
                m.count += tmp.count;
                if (less(dp, m, res, ix)) {
                    res = m;
                }
            }
        }
        return dp[ix] = res;
    }

    static boolean less(State[] dp, State f, State s, int ix) {
        if (s == null || f.count < s.count) {
            return true;
        }
        if (f.count > s.count) {
            return false;
        }
        int i = 0, j = 0;
        while (f.ch == s.ch) {
            if (f.len - i < s.len - j) {
                ix += f.len - i;
                j = f.len - i;
                i = 0;
                f = dp[ix];
            } else if (f.len - i > s.len - j) {
                ix += s.len - j;
                i = s.len - j;
                j = 0;
                s = dp[ix];
            } else {
                break;
            }
        }
        return f.ch < s.ch;
    }

    static State min(char[] arr, int ix, int len) {
        State res = new State();
        res.count = 1_000_000;
        res.len = len;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            int tmp = 0;
            for (int i = ix; i < ix + len; i++) {
                tmp += Math.abs(arr[i] - ch);
            }
            if (tmp < res.count) {
                res.ch = ch;
                res.count = tmp;
            }
        }
        return res;
    }
}

class State {
    int len = 0;
    char ch = 0;
    int count = 0;
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3441_MinimumCostGoodCaption_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3441_minimum_cost_good_caption/java/Solution3441_MinimumCostGoodCaption_Approach1Test.java)
- [`Solution3441_MinimumCostGoodCaption_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3441_minimum_cost_good_caption/java/Solution3441_MinimumCostGoodCaption_Approach2Test.java)
- [`Solution3441_MinimumCostGoodCaption_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3441_minimum_cost_good_caption/java/Solution3441_MinimumCostGoodCaption_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
