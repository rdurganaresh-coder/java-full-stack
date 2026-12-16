<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2901 — Longest Unequal Adjacent Groups Subsequence II

### *Dynamic Programming · Array, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2901** | 🟡 Medium | Array, String, Dynamic Programming | [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1.java`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1.java) · [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2.java`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2.java) · [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3.java`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string array `words`, and an array `groups`, both arrays having length `n`.

The **hamming distance** between two strings of equal length is the number of positions at which the corresponding characters are **different**.

You need to select the **longest** subsequence from an array of indices `[0, 1, ..., n - 1]`, such that for the subsequence denoted as `[i_0, i_1, ..., i_k-1]` having length `k`, the following holds:

  * For **adjacent** indices in the subsequence, their corresponding groups are **unequal** , i.e., `groups[i_j] != groups[i_j+1]`, for each `j` where `0 < j + 1 < k`.
  * `words[i_j]` and `words[i_j+1]` are **equal** in length, and the **hamming distance** between them is `1`, where `0 < j + 1 < k`, for all indices in the subsequence.



Return _a string array containing the words corresponding to the indices**(in order)** in the selected subsequence_. If there are multiple answers, return _any of them_.

**Note:** strings in `words` may be **unequal** in length.

**Example 1:**

**Input:** words = ["bab","dab","cab"], groups = [1,2,2]

**Output:**["bab","cab"]

**Explanation:** A subsequence that can be selected is `[0,2]`.

  * `groups[0] != groups[2]`
  * `words[0].length == words[2].length`, and the hamming distance between them is 1.



So, a valid answer is `[words[0],words[2]] = ["bab","cab"]`.

Another subsequence that can be selected is `[0,1]`.

  * `groups[0] != groups[1]`
  * `words[0].length == words[1].length`, and the hamming distance between them is `1`.



So, another valid answer is `[words[0],words[1]] = ["bab","dab"]`.

It can be shown that the length of the longest subsequence of indices that satisfies the conditions is `2`.

**Example 2:**

**Input:** words = ["a","b","c","d"], groups = [1,2,3,4]

**Output:**["a","b","c","d"]

**Explanation:** We can select the subsequence `[0,1,2,3]`.

It satisfies both conditions.

Hence, the answer is `[words[0],words[1],words[2],words[3]] = ["a","b","c","d"]`.

It has the longest length among all subsequences of indices that satisfy the conditions.

Hence, it is the only answer.

**Constraints:**

  * `1 <= n == words.length == groups.length <= 1000`
  * `1 <= words[i].length <= 10`
  * `1 <= groups[i] <= n`
  * `words` consists of **distinct** strings.
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1.java`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1.java)

```java
import java.util.*;

public class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1 {

    public List<String> getWordsInLongestSubsequence(
        String[] words,
        int[] groups
    ) {
        int n = groups.length;
        int[] dp = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);
        int maxIndex = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (
                    check(words[i], words[j]) &&
                    dp[j] + 1 > dp[i] &&
                    groups[i] != groups[j]
                ) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[maxIndex]) {
                maxIndex = i;
            }
        }
        List<String> ans = new ArrayList<>();
        for (int i = maxIndex; i >= 0; i = prev[i]) {
            ans.add(words[i]);
        }
        Collections.reverse(ans);
        return ans;
    }

    private boolean check(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        int diff = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                if (++diff > 1) {
                    return false;
                }
            }
        }
        return diff == 1;
    }
}
```

### 💡 Approach 2: DP In-Depth |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2.java`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We're given two arrays `words` and `groups` where each element `words[i]` is linked to a group number `groups[i]`
- We need to find the longest subsequence such that
    - Each adjacent pair of words in the subsequence are from different groups
    - Each adjacent pair of words differ by exactly one character
- **For example :** `words = ["bab", "dab", "cab"]`, `groups = [1, 2, 2]`
- Here the words and groups are set up as

- As we can see the only letter that differs in the 3 words is the letter at the first index in the three words ('ab' is same in all).
- So adjacent pairs that have exactly one different character and different group numbers can be both `["bab", "dab"]` or `["bab", "cab"]`.
---
**🚀 Using DP**

- Let's now move to the step-wise approach for solving this problem :
**1️⃣ Step 1 → Initializing a dp & parent array**

- We initialize a `dp` array where `dp[i]` is the length of the longest subsequence so far which ends at index `i`.
- Also a `parent` array is initialized where `parent[i]` is the last word we picked to add to our current longest subsequence so far which will be used to rebuild using the words array and return the answer at the end.
- So the main purpose of `parent` array is to build our answer at the end when we're done with finding the longes subsequence using the `dp` array.
- **For example :**

- Here now when we want to rebuild the array at the end we'll use :

---
**2️⃣ Step 2 → Updating dp & parent array**

- We now traverse through the words and check for **three conditions :**
    - Are the words belonging to **different groups**?
    - Do the words **differ by exactly one letter**?
    - Does this form a **better sequence** than the length of the longest subsequence so far? OR is `dp[j] + 1 > dp[i]`
- If all of the 3 above conditions are satisfied, it means that we've **found** our current longest subsequence so far and can update the `dp` and `parent` array now.
- We simply update `dp[i]` by `dp[j] + 1` as including the current word, our longest subsequence has now increased by one length.
---
**3️⃣ Step 3 → Tracking the longest subsequence length**

- We use a tracking variable `maxi` to track the length of the longest subsequence length so far which satisfies the conditions provided in the problem.
---
**4️⃣ Step 4 → Constructing the longest subsequence of words**

- We use the `dp` array now and start from the index where we found the longest subseq. which is the index where `dp[i]` had acquired the value `maxi`.
- As soon as we reach this index, we follow `parent[i] → parent[parent[i]] → …` until we hit `-1` and then we **reverse** the sequence and return the words in our longest subsequence & return the result.
---
**🚶‍♂️ Example Walkthrough**

- For `words = ["a", "b", "c", "d"]`, `groups = [1, 2, 3, 4]`
- So we start building our dp and parent array now with the size same as words / groups array.
- Here is how our initial setup looks like :

**1️⃣ For `i = 1` →**

- At `j = 0`,
- As `words[0]` and `words[1]` have different group numbers and they differ by one character exactly so we update the `dp` and `parent` arrays

**2️⃣ For `i = 2` →**

- At `j = 0`,
- As `words[0]` and `words[2]` satisfy the conditions :

- At `j = 1`,
- As `words[1]` and `words[2]` satisfy the conditions :

**3️⃣ For `i = 3` →**

- At `j = 0, 1 & 2`,
- As `words[3]` satisfies the condition with `words[0]`, `words[1]` and `words[2]` we update `dp` and `parent` array as :

- Now while traversing we can simply construct from the parent array.
- `3 → parent[3] = 2 → parent[2] = 1 → parent[1] = 0 → parent[0] =- 1`
- So we get the indices `[3, 2, 1, 0]`, we reverse them to get the result as `[0, 1, 2, 3]`.
- We therefore return the result as `["a", "b", "c", "d"]`
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/solutions/6748420/)_

```java
import java.util.*;

public class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2 {
    public List<String> getWordsInLongestSubsequence(String[] words, int[] groups) {
        int n = groups.length;
        int[] dp = new int[n];
        int[] parent = new int[n];
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3.java`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3.java)

#### 📝 Explanation

----
----

---

**🧠 Intuition**

We want the longest subsequence of words where:

1. Each word differs from the previous by exactly one character (Hamming distance = 1).
2. The group ID of each word in the subsequence must differ from the previous word's group ID.

---

**⚙️ Approach**

1. Iterate through each word as a starting point.
2. Use recursion with memoization to:

   * Track the current index, last group, and last word.
   * Try both "taking" and "skipping" the current word.
3. For the "take" condition:

   * Ensure the current word has the same length as the previous.
   * Hamming distance is exactly 1.
   * Group is different from the previous.
4. Return the longest valid subsequence found.

---

**⏱ Complexity**

* **Time complexity:**
  $O(n^2 \cdot m)$ where $n$ is the number of words and $m$ is the word length (for Hamming distance comparison).

* **Space complexity:**
  $O(n^2)$ due to memoization cache storing combinations of indices, group IDs, and words.

---

**Code Implementations**

_Explanation source: [original post](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/solutions/6749423/)_

```java
import java.util.*;

public class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3 {
    public List<String> getWordsInLongestSubsequence(String[] words, int[] groups) {
        Map<String, List<String>> memo = new HashMap<>();
        int n = words.length;
        List<String> best = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            List<String> res = new ArrayList<>();
            res.add(words[i]);
            res.addAll(helper(i + 1, groups[i], words[i], words, groups, memo));
            if (res.size() > best.size()) best = res;
        }

        return best;
    }

    private List<String> helper(int i, int lastGroup, String lastWord,
                                String[] words, int[] groups, Map<String, List<String>> memo) {
        if (i >= words.length) return new ArrayList<>();
        String key = i + "|" + lastGroup + "|" + lastWord;
        if (memo.containsKey(key)) return memo.get(key);

        List<String> take = new ArrayList<>();
        if (words[i].length() == lastWord.length() &&
            hamming(words[i], lastWord) &&
            groups[i] != lastGroup) {
            take.add(words[i]);
            take.addAll(helper(i + 1, groups[i], words[i], words, groups, memo));
        }

        List<String> skip = helper(i + 1, lastGroup, lastWord, words, groups, memo);
        List<String> result = take.size() > skip.size() ? take : skip;
        memo.put(key, result);
        return result;
    }

    private boolean hamming(String a, String b) {
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) diff++;
        }
        return diff == 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2901_longest_unequal_adjacent_groups_subsequence_ii/java/Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1Test.java)
- [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2901_longest_unequal_adjacent_groups_subsequence_ii/java/Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2Test.java)
- [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2901_longest_unequal_adjacent_groups_subsequence_ii/java/Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
