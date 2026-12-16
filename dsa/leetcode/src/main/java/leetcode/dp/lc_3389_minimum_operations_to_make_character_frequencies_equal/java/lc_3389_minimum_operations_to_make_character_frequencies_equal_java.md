<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3389 — Minimum Operations to Make Character Frequencies Equal

### *Dynamic Programming · Hash Table, String, Dynamic Programming, Counting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3389** | 🔴 Hard | Hash Table, String, Dynamic Programming, Counting, Enumeration | [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1.java`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1.java) · [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2.java`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2.java) · [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3.java`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`.

A string `t` is called **good** if all characters of `t` occur the same number of times.

You can perform the following operations **any number of times** :

  * Delete a character from `s`.
  * Insert a character in `s`.
  * Change a character in `s` to its next letter in the alphabet.



**Note** that you cannot change `'z'` to `'a'` using the third operation.

Return __ the **minimum** number of operations required to make `s` **good**.

**Example 1:**

**Input:** s = "acab"

**Output:** 1

**Explanation:**

We can make `s` good by deleting one occurrence of character `'a'`.

**Example 2:**

**Input:** s = "wddw"

**Output:** 0

**Explanation:**

We do not need to perform any operations since `s` is initially good.

**Example 3:**

**Input:** s = "aaabc"

**Output:** 2

**Explanation:**

We can make `s` good by applying these operations:

  * Change one occurrence of `'a'` to `'b'`
  * Insert one occurrence of `'c'` into `s`



**Constraints:**

  * `3 <= s.length <= 2 * 10^4`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting — [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1.java`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1.java)

#### 📝 Explanation

**Intuition**

We want to make all character frequencies in `s` equal by performing deletions, insertions, or shifts to the next alphabet character (`+1`). Since the maximum frequency of any character is at most `n`, we can try every possible target frequency `f` from `1` up to `mx` (the highest initial frequency of any character in `s`) and take the minimum operations across all valid target frequencies.

For a fixed target frequency `f`, each letter `i` (`0` to `25`) can either be brought to `f` or eliminated (by deleting or shifting to `i + 1`), while tracking carry states across letters.

**Approach**

1. Count the frequency `cnt[0..25]` of each character `'a'` through `'z'` in `s`, and find the maximum frequency `mx`.
2. For each candidate target frequency `f` from `1` to `mx`:
   - Maintain DP states across the 26 letters (`dp0`, `dp1`, `dp2`) representing the minimum operations up to the previous letter under different carry possibilities (`0` carry, carry from excess `cnt[i-1] - f`, or carry from shifting all `cnt[i-1]`).
   - At letter `i`:
     - If `cnt[i] == 0`, carry forward the best cost so far (`prev_min`).
     - If `cnt[i] >= f`, compute `excess = cnt[i] - f` and update states for keeping `f` (deleting or shifting excess) or shifting all `cnt[i]` forward.
     - If `cnt[i] < f`, compute `need = f - cnt[i]`, check how much prior shift carry (`c1`, `c2`) can offset `need`, and update transitions to reach `f` or shift `cnt[i]` forward.
3. Take the minimum operations across all target frequencies `f` and return the answer.

**Complexity**

- **Time complexity:** $$O(n + 26 \cdot \text{mx})$$ where $n$ is the length of `s` and $\text{mx} \le n$ is the maximum character frequency.
- **Space complexity:** $$O(1)$$ — uses fixed-size arrays of length 26 and constant state variables.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/solutions/8618058/)_

```java
import java.util.*;

public class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1 {
    public int makeStringGood(String s) {
        int[] cnt = new int[26];
        int n = s.length();
        int mx = 0;
        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            cnt[idx]++;
            if (cnt[idx] > mx) mx = cnt[idx];
        }

        int result = n;
        final int INF = 1_000_000_000;

        for (int f = 1; f <= mx; f++) {
            int dp0 = 0, dp1 = INF, dp2 = INF;

            for (int i = 0; i < 26; i++) {
                int prevMin = Math.min(dp0, Math.min(dp1, dp2));
                int nextDp0 = INF, nextDp1 = INF, nextDp2 = INF;

                if (cnt[i] == 0) {
                    nextDp0 = prevMin;
                } else if (cnt[i] >= f) {
                    int excess = cnt[i] - f;
                    nextDp0 = prevMin + excess;
                    nextDp1 = prevMin + excess;
                    nextDp2 = prevMin + cnt[i];
                } else {
                    int need = f - cnt[i];
                    int c1 = (i > 0 && cnt[i - 1] >= f) ? (cnt[i - 1] - f) : 0;
                    int c2 = (i > 0) ? cnt[i - 1] : 0;

                    int op0 = dp0 + need;
                    int op1 = (dp1 < INF) ? dp1 + Math.max(0, need - c1) : INF;
                    int op2 = (dp2 < INF) ? dp2 + Math.max(0, need - c2) : INF;

                    nextDp0 = Math.min(op0, Math.min(op1, op2));
                    nextDp2 = prevMin + cnt[i];
                }

                dp0 = nextDp0;
                dp1 = nextDp1;
                dp2 = nextDp2;
            }

            result = Math.min(result, Math.min(dp0, Math.min(dp1, dp2)));
        }

        return result;
    }
}
```

### 💡 Approach 2: Java Solution — [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2.java`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2.java)

#### 📝 Explanation

**Intuition**

In the final string, every letter appears either `0` times or exactly `t` times, for some target `t`. So we try every `t` from `1` to the largest frequency and take the cheapest.

Changing a character to the next letter costs 1. Moving it two or more letters forward costs at least 2, which is never better than deleting it and inserting the right letter. So the only useful "change" moves extra copies of a letter into the **next** letter when that letter is short.

**Approach**

Fix `t`. For each letter `i` with count `c`:

- **On its own**, the cheapest cost is
  - `0` if `c == 0`,
  - `c - t` if `c >= t` (delete the extras),
  - `min(c, t - c)` if `c < t` (delete all of them, or insert the missing ones).

- **Paired with the previous letter `j = i - 1`**: if `c_i < t`, letter `i` is short by `d = t - c_i`. Letter `j` has extras `e`, which is `c_j` if `j` is emptied, or `c_j - t` if `c_j >= t` and `j` keeps exactly `t`. Moving `min(e, d)` characters costs 1 each, and the rest are deleted or inserted, so the pair costs `max(e, d)` in total. Take the smaller value over both choices of `e`.

A short letter has no extras, so it can't pass anything on to the letter after it. That means the pairs never overlap, and a simple DP over the alphabet works:

$$dp[i+1] = \min\big(dp[i] + single(i),\; dp[i-1] + pair(i-1, i)\big)$$

The answer is the minimum of `dp[26]` over all `t`.

**Complexity**

- Time complexity:
$$O(n + 26 \cdot M)$$, where $$M \le n$$ is the largest letter frequency.

- Space complexity:
$$O(26)$$.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/solutions/8606786/)_

```java
import java.util.*;

public class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2 {
    public int makeStringGood(String s) {
        int[] cnt = new int[26];
        for (char ch : s.toCharArray()) cnt[ch - 'a']++;

        int maxCnt = 0;
        for (int c : cnt) maxCnt = Math.max(maxCnt, c);

        int best = s.length(); // delete everything as a fallback
        long[] dp = new long[27];

        for (int t = 1; t <= maxCnt; t++) {
            dp[0] = 0;
            for (int i = 0; i < 26; i++) {
                int c = cnt[i];

                // Fix letter i on its own
                long single;
                if (c == 0) single = 0;
                else if (c >= t) single = c - t;
                else single = Math.min(c, t - c);
                dp[i + 1] = dp[i] + single;

                // Pair with previous letter: move its extras into letter i
                if (i > 0 && c < t) {
                    int cj = cnt[i - 1];
                    int d = t - c;
                    long pair = Math.max(cj, d); // empty letter i-1
                    if (cj >= t) pair = Math.min(pair, Math.max(cj - t, d)); // keep t of letter i-1
                    dp[i + 1] = Math.min(dp[i + 1], dp[i - 1] + pair);
                }
            }
            best = (int) Math.min(best, dp[26]);
        }
        return best;
    }
}
```

### 💡 Approach 3: Short solution with commented code- TC: O(n) SC: O(1) — [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3.java`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3.java)

#### 📝 Explanation

**Intuition**

The core idea is that a "good" string requires all its constituent characters to have the same frequency. Since this target frequency isn't given, we can iterate through plausible values for it. For each potential target frequency, we then need to determine the minimum number of operations (deletions, insertions, or changing a character to its next in the alphabet) to make each character 'a' through 'z' either meet this target frequency or be entirely absent from the final string. This sequential decision-making process for each character, aiming for an overall minimum, suggests a dynamic programming approach.

**Approach**

First, we count the frequencies of all characters in the input string s. We then identify the minimum (minFreq) and maximum (maxFreq) frequencies among characters actually present; if these are already equal (or if no characters are relevant), the string is good, and 0 operations are needed. Otherwise, we iterate through each possible targetFreq from minFreq to maxFreq. For each targetFreq, we use dynamic programming: dp[j][0] stores the minimum cost to process characters up to the j-th letter of the alphabet, making the j-th letter absent in the good string, while dp[j][1] stores the cost if the j-th letter is present with targetFreq. Transitions calculate costs by considering deletions (if dp[j][0] or if cnt[j] > targetFreq for dp[j][1]), or insertions and changes from the (j-1)-th character (if cnt[j] < targetFreq for dp[j][1]). The minimum cost found across all targetFreq values is the final answer.

**Complexity**

- Time complexity:
The primary loop iterates from minFreq to maxFreq. In the worst-case scenario, maxFreq can be up to n (the length of the string s), meaning this outer loop can run O(n) times. Inside this loop, there's a nested loop that iterates 26 times (once for each letter of the alphabet, 'a' through 'z'). The operations within this inner DP loop are constant time. Consequently, the total time complexity is O(n * 26), which simplifies to O(n).

- Space complexity:
The solution uses an integer array cnt of size 26 to store character frequencies and a 2D integer array dp of size 26 * 2. Both of these data structures have a fixed size that does not depend on the length n of the input string. Therefore, the space complexity is constant, or O(1).

**Code with comments**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/solutions/6744848/)_

```java
import java.util.*;

public class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3 {
    public int makeStringGood(String s) {
        char[] str = s.toCharArray();
        int n = str.length;
        int[] cnt = new int[26];
        for (char c : str) {
            cnt[c - 'a']++;
        }
        int minFreq = n + 1;
        int maxFreq = 0;
        for (int charFreq : cnt) {
            if (charFreq > 0) {
                minFreq = Math.min(minFreq, charFreq);
                maxFreq = Math.max(maxFreq, charFreq);
            }
        }
        if (minFreq == maxFreq) return 0;
        int[][] dp = new int[26][2];
        int ans = n;
        for (int targetFreq = minFreq; targetFreq <= maxFreq; targetFreq++) {
            dp[0][0] = cnt[0];
            dp[0][1] = Math.abs(cnt[0] - targetFreq);
            for (int j = 1; j < 26; j++) {
                dp[j][0] = Math.min(dp[j - 1][0], dp[j - 1][1]) + cnt[j];
                int costForCurrentCharJ;
                if (cnt[j] >= targetFreq) {
                    costForCurrentCharJ = cnt[j] - targetFreq;
                    dp[j][1] = Math.min(dp[j - 1][0], dp[j - 1][1]) + costForCurrentCharJ;
                } else {
                    int costFromPrevState0 = targetFreq - Math.min(targetFreq, cnt[j] + cnt[j-1]);
                    int availableFromPrevState1 = Math.max(0, cnt[j-1] - targetFreq);
                    int costFromPrevState1 = targetFreq - Math.min(targetFreq, cnt[j] + availableFromPrevState1);
                    dp[j][1] = Math.min(dp[j - 1][0] + costFromPrevState0,dp[j - 1][1] + costFromPrevState1);
                }
            }
            ans = Math.min(ans, Math.min(dp[25][0], dp[25][1]));
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3389_minimum_operations_to_make_character_frequencies_equal/java/Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1Test.java)
- [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3389_minimum_operations_to_make_character_frequencies_equal/java/Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2Test.java)
- [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3389_minimum_operations_to_make_character_frequencies_equal/java/Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
