<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3085 — Minimum Deletions to Make String K-Special

### *Strings · Hash Table, String, Greedy, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3085** | 🟡 Medium | Hash Table, String, Greedy, Sorting, Counting | [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1.java`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1.java) · [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2.java`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2.java) · [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3.java`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` and an integer `k`.

We consider `word` to be **k-special** if `|freq(word[i]) - freq(word[j])| <= k` for all indices `i` and `j` in the string.

Here, `freq(x)` denotes the frequency of the character `x` in `word`, and `|y|` denotes the absolute value of `y`.

Return _the**minimum** number of characters you need to delete to make_ `word` **_k-special_**.

**Example 1:**

**Input:** word = "aabcaba", k = 0

**Output:** 3

**Explanation:** We can make `word` `0`-special by deleting `2` occurrences of `"a"` and `1` occurrence of `"c"`. Therefore, `word` becomes equal to `"baba"` where `freq('a') == freq('b') == 2`.

**Example 2:**

**Input:** word = "dabdcbdcdcd", k = 2

**Output:** 2

**Explanation:** We can make `word` `2`-special by deleting `1` occurrence of `"a"` and `1` occurrence of `"d"`. Therefore, `word` becomes equal to "bdcbdcdcd" where `freq('b') == 2`, `freq('c') == 3`, and `freq('d') == 4`.

**Example 3:**

**Input:** word = "aaabaaa", k = 2

**Output:** 1

**Explanation:** We can make `word` `2`-special by deleting `1` occurrence of `"b"`. Therefore, `word` becomes equal to `"aaaaaa"` where each letter's frequency is now uniformly `6`.

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `0 <= k <= 10^5`
  * `word` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1.java`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1.java)

```java
import java.util.*;

public class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1 {

    public int minimumDeletions(String word, int k) {
        Map<Character, Integer> cnt = new HashMap<>();
        for (char ch : word.toCharArray()) {
            cnt.put(ch, cnt.getOrDefault(ch, 0) + 1);
        }
        int res = word.length();
        for (int a : cnt.values()) {
            int deleted = 0;
            for (int b : cnt.values()) {
                if (a > b) {
                    deleted += b;
                } else if (b > a + k) {
                    deleted += b - (a + k);
                }
            }
            res = Math.min(res, deleted);
        }
        return res;
    }
}
```

### 💡 Approach 2: 💯🚀 100% beat || O(n) || Sorting + sliding window || Example walkthrough 📊✨ — [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2.java`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2.java)

#### 📝 Explanation

**📝 Problem Understanding**
Given a string `word` and an integer `k`, we want to delete as few characters as possible so that, in the resulting string, the frequency difference between **any** two characters is at most `k`. In other words, after deletions, for every pair of letters `(x, y)`,

---
**💡 Intuition (WHY we thought this)** ✨🧠📏

A brute‑force approach would try deleting arbitrary subsets of characters and check the condition each time—impractical since `|word|` can be up to 10^5. 🚫🐌📉

**Key insight:** The only thing that matters about each character is its **frequency**. We can extract all nonzero frequencies and sort them. 📊🔢📚

From the condition `|x - y| ≤ k`, we know *every* frequency in the final string must lie within some interval of length `k`.  In other words, if the minimum frequency in our kept set is `minF`, then all other frequencies must satisfy `minF ≤ freq ≤ minF + k`. 🔍📈📐

Thus, by “sliding” a window of allowed frequency range `[from, from + k]` over the sorted list, we ensure **all** frequencies inside the window automatically satisfy `|x - y| ≤ k`.  Those outside either to the left must be deleted entirely, and those to the right must be shrunk down to `from + k`. 🪟➡️🔁

**Example:** For `freq = [1,2,4]` and `k = 2`, if we stand at index 0 (`from = 1`), the valid window is `[1, 3]`.  Only frequencies `1` and `2` lie inside; `4` is outside and would require deletions to bring it down to `3` (i.e., delete `4 - 3 = 1` occurrence). 🔢🧮📉

Another example:

Let `freq = [1, 2, 3, 4]` and `k = 2`. 🎯📌🧠

Sorted freq = \[1, 2, 3, 4]
We can try a sliding window of length k + 1 = 3.

* Starting at index 0 (from = 1), window = \[1, 2, 3] → Valid

  * Right side has freq\[3] = 4 → 4 > 3 → delete 1 to make it 3.
  * Total deletions = 1. ✅

* Starting at index 1 (from = 2), window = \[2, 3, 4] → Valid

  * Left side has freq\[0] = 1 → completely delete 1 occurrence.
  * Total deletions = 1. ✅

* Starting at index 2 (from = 3), window = \[3, 4] → length < 3 → not enough

  * Add freq\[0] and freq\[1] (1 + 2 = 3 deletions needed)
  * Total deletions = 3 ❌

So the best is 1 deletion. 🏆🎯📉

This transforms the problem into:

> Choose a contiguous block in the sorted frequencies so that bringing all other frequencies into that range costs the minimum deletions. 🎯🔁📊

---

**🧠 Logic Breakdown (HOW we thought this)**

1. **Count Frequencies**

   * Build `freq[26]` for each letter in `word`.

2. **Filter & Sort**

   * Extract only the positive frequencies into an array `updated[]` of size `size`, then sort ascending.

3. **Prefix Sums for Fast Range Operations**

   * We’ll maintain a running sum of frequencies inside the current window and also track how many characters we’ve “deleted” on the left as we slide.

4. **Sliding Window on Frequencies**

   * For each start index `i` in `[0..size-1]`:

     * Let `from = updated[i]`, so window is `[from, from + k]`.
     * Expand the right pointer `j` while `updated[j] ≤ from + k`, accumulating their sum.
     * **Inside Window**: these frequencies need no deletion beyond fitting ≤ `from+k`.
     * **Left of Window**: everything with index `< i` is fully deleted (we tracked that via `deletedLeftSum`).
     * **Right of Window**: everything with index `≥ j` must be shrunk down to `from + k` (so delete `sum_right – (count_right * (from+k))`).
     * Compute total deletions = deletions\_left + deletions\_right.
     * Update `min` over all `i`.

5. **Return** the minimal deletions found.

---

**🛠️ Code Walkthrough (WHAT this code does)**

---

**🔍 Example Walkthrough**
Let’s take `word = "aabcaba"`, `k = 0`.

1. **Counts** → `a:4, b:2, c:1` → `updated = [1,2,4]` (`size=3`).
2. **Sorted** → `[1,2,4]`.
3. **Slide**

   | i                                                                     | from | to=from+k | j expands to include ≤to | sumInWindow | totalSum | deletedLeftSum | right deletions | totalDel | min |
   | --------------------------------------------------------------------- | ---- | --------- | ------------------------ | ----------- | -------- | -------------- | --------------- | -------- | --- |
   | 0                                                                     | 1    | 1         | j→1 (`updated[0]=1`)     | 1           | 7        | 0              | (7−1)−(2\*1)=4  | 4        | 4   |
   | — delete updated\[0]=1 —> totalSum=6, deletedLeftSum=1, sumInWindow=0 |      |           |                          |             |          |                |                 |          |     |
   | 1                                                                     | 2    | 2         | j→2 (`updated[1]=2`)     | 2           | 6        | 1              | (6−2)−(1\*2)=2  | 3        | 3   |
   | — delete updated\[1]=2 —> totalSum=4, deletedLeftSum=3, sumInWindow=0 |      |           |                          |             |          |                |                 |          |     |
   | 2                                                                     | 4    | 4         | j→3 (`updated[2]=4`)     | 4           | 4        | 3              | (4−4)−(0\*4)=0  | 3        | 3   |

Minimum deletions = **3**.

---

**⏱️ Time & Space Complexity**

* **Time:**

  * Counting frequencies — O(n), where `n = word.length()`.
  * Filtering & sorting nonzero freqs — O(σ log σ), σ ≤ 26 (constant).
  * Sliding window over at most σ elements — O(σ).
  * **Overall:** O(n + σ log σ) → **O(n)** in practice.

* **Space:**

  * `freq[26]` and `updated[26]` — **O(1)** auxiliary space.
  * Input string storage excluded.

---

---

💬 *Comment below if you have questions or need help!*

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/solutions/6867169/)_

```java
import java.util.*;

public class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2 {
    public int minimumDeletions(String word, int k) {
        // 1. Count character frequencies
        int[] freq = new int[26];
        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }

        // 2. Extract non-zero freqs into updated[], track size
        int[] updated = new int[26];
        int size = 0;
        for (int f : freq) {
            if (f > 0) updated[size++] = f;
        }

        // 3. Sort only the used portion
        Arrays.sort(updated, 0, size);

        int min = Integer.MAX_VALUE;          // best answer so far
        int totalSum = word.length();         // sum of all frequencies
        int deletedLeftSum = 0;               // sum of freqs fully deleted on left
        int sumInWindow = 0;                  // sum of freqs inside [i..j)
        int j = 0;                            // right pointer for window

        // 4. Slide the window start i across all frequencies
        for (int i = 0; i < size; i++) {
            int from = updated[i];
            int to = from + k;

            // Expand right pointer while freq ≤ to
            while (j < size && updated[j] <= to) {
                sumInWindow += updated[j++];
            }

            // Elements to the right of window: [j..size-1]
            int countRight = size - j;
            int sumRight = totalSum - sumInWindow;
            // If we want them all to be at most `to`, we must delete:
            // sumRight - (countRight * to)
            int deletionsRight = sumRight - countRight * to;

            // Total deletions = left deletions + right deletions
            int totalDel = deletedLeftSum + deletionsRight;
            min = Math.min(min, totalDel);

            // Move window start forward by “deleting” updated[i] from window/total
            totalSum -= updated[i];
            deletedLeftSum += updated[i];
            sumInWindow -= updated[i];
        }

        return min;
    }
}
```

### 💡 Approach 3: 3 Approach, In-detail Explanation, How Range calculation is done (must know) || 100% beats — [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3.java`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3.java)

#### 📝 Explanation

**Video Explanation**

> Video is in Hindi, So use english subtitle if necessary !

**Hint**

Think this question similar to problem [2294](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/description/?envType=daily-question&envId=2025-06-19) where we need to make group of number such that their absolute difference between smallest to greatest is `<= k`
Now here we have characters instead of number so convert them into number somehow

But in question 2294 there is a limit that we cant break a element into some parts and take the maximum possible part from it to put in group i.e. `5 -> 2 + 3` and take `3`
But in this question we can do that, This is all the idealogy you need to solve the question but you must know the idea about *range calculation*

**Lecture Notes & Necessary Explanation**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

Breaking the meaning behind **k-special** string
<details>
<summary>Click to expand</summary>

</details>

>

Example Dry Run for above discussed **Range Calculation**
<details>
<summary>Click to expand</summary>

</details>

>

**Relating the Above Concept With String**
<details>
<summary>Click to expand</summary>

</details>

>

**Final Observation** ( regarding sort )
<details>
<summary>Click to expand</summary>

</details>

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/solutions/6867246/)_

```java
import java.util.*;

public class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3 {
    public int minimumDeletions(String word, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : word.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        List<Integer> counts = new ArrayList<>(freq.values());
        Collections.sort(counts);

        int n = counts.size();
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int range = counts.get(i) + k;
            int total = counts.get(i);

            for (int j = i + 1; j < n; j++) {
                if (counts.get(j) > range)
                    total += range;
                else
                    total += counts.get(j);
            }

            int remain = word.length() - total;
            ans = Math.min(ans, remain);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3085_minimum_deletions_to_make_string_k_special/java/Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1Test.java)
- [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3085_minimum_deletions_to_make_string_k_special/java/Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2Test.java)
- [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3085_minimum_deletions_to_make_string_k_special/java/Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
