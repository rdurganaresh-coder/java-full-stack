<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3557 — Find Maximum Number of Non Intersecting Substrings

### *Dynamic Programming · Hash Table, String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3557** | 🟡 Medium | Hash Table, String, Dynamic Programming, Greedy | [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1.java`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1.java) · [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2.java`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2.java) · [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3.java`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word`.

Return the **maximum** number of non-intersecting **substrings** of word that are at **least** four characters long and start and end with the same letter.

**Example 1:**

**Input:** word = "abcdeafdef"

**Output:** 2

**Explanation:**

The two substrings are `"abcdea"` and `"fdef"`.

**Example 2:**

**Input:** word = "bcdaaaab"

**Output:** 1

**Explanation:**

The only substring is `"aaaa"`. Note that we cannot **also** choose `"bcdaaaab"` since it intersects with the other substring.

**Constraints:**

  * `1 <= word.length <= 2 * 10^5`
  * `word` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] DP and Greedy Solution, O(1) Space — [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1.java`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1.java)

#### 📝 Explanation

**Solution 1: DP**

Use dynamic programming to count the maximum number of non-overlapping valid substrings.

Let `dp[i]` be the max number of valid substrings in `word[0...i-1]`.

For each character `word[i-1]`, check previous positions j where the same character occurred.
If `word[j...i-1]` is a valid substring (same start/end, length ≥ 4), update:
`dp[i] = max(dp[i], dp[j] + 1)`.

Use pos to track recent indices of each character to quickly find valid js.

The result is dp[n].

Time `O(n)`
Space `O(n)`

**Solution 2: Greed**

`pos` tracks the first occurrence of each character.
If the same character appears again and the distance is ≥ 4,
it counts as a valid substring.
we increment the result,
and resets tracking to avoid overlap.

Time `O(n)`
Space `O(26)`

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/solutions/6777093/)_

```java
import java.util.*;

public class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1 {
    public int maxSubstrings(String s) {
            Deque<Integer>[] pos = new LinkedList[26];
            for (int k = 0; k < 26; k++) {
                pos[k] = new LinkedList<>();
            }
            int n = s.length();
            int[] dp = new int[n + 1];
            for (int i = 0; i < n; i++) {
                int c = s.charAt(i) - 'a';
                dp[i + 1] = dp[i];
                for (int j : pos[c]) {
                    if (i - j + 1 >= 4) {
                        dp[i + 1] = Math.max(dp[i + 1], dp[j] + 1);
                    }
                }
                pos[c].addpos(i);
                if (pos[c].size() > 4) {
                    pos[c].removeFirst();
                }
            }
            return dp[n];
        }
}
```

### 💡 Approach 2: Greedy O(n) Time O(1) Space No DP | C++, Python , Java — [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2.java`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We solve this problem greedily. Since we want substrings that do not intersect, we want to pick substrings that have the earliest ending index. We track the previous index of each character with an array of size 26 `last`.

When we find a valid substring with a length greater than 4, we (not literally) reset `last`. We use an integer `mask` to indicate if we've seen a character since the last time we reset `last`.

In this problem there's no need to not greedily pick a substring with the earliest ending index as it allows for more future substrings.
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/solutions/6777047/)_

```java
import java.util.*;

public class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2 {
    public int maxSubstrings(String word) {
        int[] last = new int[26];
        int n = word.length(), res = 0, mask = 0;
        for (int i = 0; i < n; i++){
            int c = word.charAt(i) - 'a';
            if ((mask & (1 << c)) == 0){
                last[c] = i;
                mask |= (1 << c);
            }
            else if (i - last[c] + 1 >= 4){
                res++;
                mask = 0;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: [Python3/C++/Java/Go] DP + Greedy - Simple Solution — [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3.java`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
The problem asks us to find the maximum number of **non-intersecting substrings** of a given `word` that meet two criteria:
1.  Each substring must be at least **four characters long**.
2.  Each substring must **start and end with the same letter**.

The provided solution uses **dynamic programming (DP)** to solve this.

**Core Idea**

Let `dp[i]` be the maximum number of such valid non-intersecting substrings that can be formed using the prefix of the `word` of length `i` (i.e., `word[0...i-1]`). Our goal is to compute `dp[n]`, where `n` is the length of the `word`.

**Step-by-Step Explanation of the DP Logic**

1.  **Initialization**:
    * `char = collections.defaultdict(list)`: This dictionary maps each character to a list of indices where it has appeared so far in the `word`. For instance, if `word = "banana"`, after processing up to the second 'n', `char` might look like `{'b': [0], 'a': [1, 3], 'n': [2, 4]}`.
    * `n = len(word)`: Stores the length of the input string.
    * `dp = [0 for _ in range(n + 1)]`: This is the dynamic programming array. `dp[k]` is defined as the maximum number of valid non-intersecting substrings that can be formed using the prefix of the `word` of length `k` (i.e., `word[0...k-1]`).
        * `dp[0]` is initialized to `0` (an empty prefix has no such substrings).
        * The array size is `n + 1` to map prefix lengths `0` to `n` to indices `0` to `n`.

2.  **Iteration and DP Calculation**:
    * The code iterates through the `word` using `enumerate`, which provides both the 0-based index `i` and the character `c` at that index.
    * `dp[i + 1] = dp[i]`: This is a fundamental DP transition. It states that the maximum number of substrings considering the prefix `word[0...i]` (which corresponds to `dp[i+1]`) is *at least* the maximum number of substrings considering the prefix `word[0...i-1]` (which corresponds to `dp[i]`). This covers the case where the character `word[i]` does not complete any new valid substring.

    * **Finding Valid Substrings Ending at `i`**:
        * `for prev_idx_c in char[c]`: For the current character `c` at index `i`, this loop iterates through all previously recorded indices `prev_idx_c` where the *same character* `c` appeared. Each `prev_idx_c` is a potential starting point for a new substring that would end at the current index `i` and would thus start and end with `c`.
        * `substring_length = i - prev_idx_c + 1`: Calculates the length of the potential substring `word[prev_idx_c...i]`.
        * `if substring_length >= 4:`: This checks if the potential substring meets the minimum length requirement.
        * If the conditions are met (same start/end character `c`, length <span class="math-inline">\\ge 4</span>), then `word[prev_idx_c...i]` is a valid substring.
            * We can potentially form `dp[prev_idx_c] + 1` substrings. `dp[prev_idx_c]` represents the maximum number of valid non-intersecting substrings found in the prefix `word[0...prev_idx_c-1]`. Since the new substring `word[prev_idx_c...i]` starts at `prev_idx_c`, it is guaranteed not to intersect with any of the substrings counted in `dp[prev_idx_c]`.
            * `dp[i + 1] = max(dp[i + 1], dp[prev_idx_c] + 1)`: The value of `dp[i+1]` is updated to be the maximum of its current value (which was `dp[i]`) and the new count (`dp[prev_idx_c] + 1`) obtained by including this newly found valid substring. This ensures `dp[i+1]` always stores the maximum possible count.

    * `char[c].append(i)`: After processing the character `word[i]` (i.e., after considering it as a potential end-point for new substrings), its index `i` is added to the list of occurrences for character `c` in the `char` dictionary. This makes this index available as a `prev_idx_c` for future iterations when `word[i]` might become the start of a future substring.

3.  **Return Value**:
    * `return dp[n]`: After the loop completes, `dp[n]` holds the maximum number of valid non-intersecting substrings that can be formed using the entire `word` (prefix of length `n`).

**Example Walkthrough: `word = "abcdeafdef"`**

`n = 10`
`dp` array of size 11, initialized to `[0, 0, ..., 0]`
`char` is initially empty.

| `i` | `c`   | `dp[i+1]` (init) | `char[c]` (before loop) | Loop for `prev_idx_c` in `char[c]` (Substring `word[prev_idx_c...i]`) | `dp[i+1]` (updated) | `char[c]` (after append) |
|:----|:------|:-----------------|:-----------------------|:------------------------------------------------------------------------|:---------------------|:------------------------|
| 0   | 'a'   | `dp[1]=dp[0]=0`  | `[]`                   | No previous 'a'                                                         | `0`                  | `[0]`                   |
| 1   | 'b'   | `dp[2]=dp[1]=0`  | `[]`                   | No previous 'b'                                                         | `0`                  | `[1]`                   |
| 2   | 'c'   | `dp[3]=dp[2]=0`  | `[]`                   | No previous 'c'                                                         | `0`                  | `[2]`                   |
| 3   | 'd'   | `dp[4]=dp[3]=0`  | `[]`                   | No previous 'd'                                                         | `0`                  | `[3]`                   |
| 4   | 'e'   | `dp[5]=dp[4]=0`  | `[]`                   | No previous 'e'                                                         | `0`                  | `[4]`                   |
| 5   | 'a'   | `dp[6]=dp[5]=0`  | `[0]`                  | `prev_idx_c=0`. Sub: "abcdea" (len 6). `dp[0]+1 = 0+1 = 1`.              | `max(0,1)=1`         | `[0, 5]`                |
| 6   | 'f'   | `dp[7]=dp[6]=1`  | `[]`                   | No previous 'f'                                                         | `1`                  | `[6]`                   |
| 7   | 'd'   | `dp[8]=dp[7]=1`  | `[3]`                  | `prev_idx_c=3`. Sub: "deafd" (len 5). `dp[3]+1 = 0+1 = 1`.              | `max(1,1)=1`         | `[3, 7]`                |
| 8   | 'e'   | `dp[9]=dp[8]=1`  | `[4]`                  | `prev_idx_c=4`. Sub: "eafde" (len 5). `dp[4]+1 = 0+1 = 1`.              | `max(1,1)=1`         | `[4, 8]`                |
| 9   | 'f'   | `dp[10]=dp[9]=1` | `[6]`                  | `prev_idx_c=6`. Sub: "fdef" (len 4). `dp[6]+1 = 1+1 = 2`.              | `max(1,2)=2`         | `[6, 9]`                |

Final `dp` array slice of interest: `dp[0...10]` -> `[0,0,0,0,0,0,1,1,1,1,2]`
The result is `dp[10] = 2`.
The two non-intersecting substrings are "abcdea" (contributes to `dp[6]=1`) and "fdef" (which uses `dp[char['f'][0]] = dp[6] = 1`, so `dp[10]` becomes `1+1=2`).

The original solution's inner loop structure (`while j >= 0 and j >= len(char[c]) - 4:`) appeared to be an attempt to optimize by checking only the last few occurrences. The detailed explanation here uses a more standard DP approach by iterating through *all* previous occurrences (`for prev_idx_c in char[c]:`), which is generally more robust for this type of problem unless a specific property allows for such an optimization (which isn't immediately obvious from the problem statement). The logic `dp[char[c][j]] + 1` (or `dp[prev_idx_c] + 1`) correctly combines the count from a non-overlapping prior segment with the newly formed substring.

**Complexity**

- Time complexity: $$O(N)$$ with `N` is length of `word`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/solutions/6777148/)_

```java
import java.util.*;

public class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3 {
    public int maxSubstrings(String word) {
        Map<Character, List<Integer>> charIndices = new HashMap<>();
        int n = word.length();
        int[] dp = new int[n + 1]; // dp[0] = 0 is implicit

        for (int i = 0; i < n; ++i) {
            char c = word.charAt(i);
            dp[i + 1] = dp[i];

            charIndices.putIfAbsent(c, new ArrayList<>());
            List<Integer> indices = charIndices.get(c);
            int j = indices.size() - 1;
            int count = 0; // To limit the check to the last 4 occurrences

            while (j >= 0 && count < 4) {
                if (i - indices.get(j) >= 3) {
                    dp[i + 1] = Math.max(dp[i + 1], dp[indices.get(j)] + 1);
                }
                j -= 1;
                count++;
            }
            indices.add(i);
        }
        return dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3557_find_maximum_number_of_non_intersecting_substrings/java/Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1Test.java)
- [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3557_find_maximum_number_of_non_intersecting_substrings/java/Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2Test.java)
- [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3557_find_maximum_number_of_non_intersecting_substrings/java/Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
