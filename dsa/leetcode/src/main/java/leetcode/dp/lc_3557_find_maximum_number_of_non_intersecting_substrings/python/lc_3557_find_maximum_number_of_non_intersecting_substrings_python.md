[← Back to Dynamic Programming](../../README.md)

# 🧩 #3557 — Find Maximum Number of Non Intersecting Substrings (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1_test.py`](../../../../../../test/python/dp/lc_3557_find_maximum_number_of_non_intersecting_substrings/Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1_test.py) · [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2_test.py`](../../../../../../test/python/dp/lc_3557_find_maximum_number_of_non_intersecting_substrings/Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2_test.py) · [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3_test.py`](../../../../../../test/python/dp/lc_3557_find_maximum_number_of_non_intersecting_substrings/Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3_test.py)

### 🐍 Python 1: Python3 || 9 lines,  iteration  || T/S: 97% / 96% — [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1.py`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1.py)

#### 📝 Explanation

Here's the plan:
We can think of this problem as a sequence of discrete and independent contests between the lowercase letters with the winner being the first letter to appear twice. Each contest starts with a clean slate on the next letter in `word` after the winning letter of the previous contest. Thus, we make exactly one pass through `word`.

1. We use `prev` to keep track of whether a specific letter has been seen once as well as its index in `word`.

2. When a letter shows a second time, we check whether the pair of this letter's indices meet the "at least four" criterion. If so, we increment the contest count and clean the slate with `clear`; if not, we continue on with the contest.

[https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/submissions/1644511017/](https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/submissions/1644511017/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(word)`.

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/solutions/6781403/)_

```python
class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1:
    def maxSubstrings(self, word: str) -> int:

        ans = 0
        prev = defaultdict(int)          

        for idx, ch in enumerate(word):

            if ch not in prev:          # <-- 1
                prev[ch] = idx

            elif idx >= prev[ch] + 3:   # <-- 2
                prev.clear()
                ans+= 1

        return ans
```

### 🐍 Python 2: Greedy O(n) Time O(1) Space No DP | C++, Python , Java — [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2.py`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2.py)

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

```python
class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2:
    def maxSubstrings(self, word: str) -> int:
        last = [0] * 26
        n = len(word)
        res = mask = 0
        for i in range(n):
            c = ord(word[i]) - ord('a')
            if (mask & (1 << c)) == 0:
                last[c] = i
                mask |= (1 << c)
            elif i - last[c] + 1 >= 4:
                res += 1
                mask = 0
        return res
```

### 🐍 Python 3: [Python3/C++/Java/Go] DP + Greedy - Simple Solution — [`Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3.py`](./Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3.py)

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

```python
class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3:
    def maxSubstrings(self, word: str) -> int:
        char = collections.defaultdict(list)
        n = len(word)
        dp = [0 for _ in range(n + 1)]
        for i, c in enumerate(word):
            dp[i + 1] = dp[i]
            j = len(char[c]) - 1
            while j >= 0 and j >= len(char[c]) - 4:
                if i - char[c][j] >= 3:
                    dp[i + 1] = max(dp[i + 1], dp[char[c][j]] + 1)
                j -= 1                
            char[c].append(i)
        return dp[-1]
```
