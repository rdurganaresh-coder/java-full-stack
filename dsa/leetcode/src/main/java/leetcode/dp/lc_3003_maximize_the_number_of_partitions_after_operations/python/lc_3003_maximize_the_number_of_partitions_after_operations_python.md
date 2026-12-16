[← Back to Dynamic Programming](../../README.md)

# 🧩 #3003 — Maximize the Number of Partitions After Operations (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

First, you are allowed to change **at most** **one** index in `s` to another lowercase English letter.

After that, do the following partitioning operation until `s` is **empty** :

  * Choose the **longest** **prefix** of `s` containing at most `k` **distinct** characters.
  * **Delete** the prefix from `s` and increase the number of partitions by one. The remaining characters (if any) in `s` maintain their initial order.



Return an integer denoting the **maximum** number of resulting partitions after the operations by optimally choosing at most one index to change.

**Example 1:**

**Input:** s = "accca", k = 2

**Output:** 3

**Explanation:**

The optimal way is to change `s[2]` to something other than a and c, for example, b. then it becomes `"acbca"`.

Then we perform the operations:

  1. The longest prefix containing at most 2 distinct characters is `"ac"`, we remove it and `s` becomes `"bca"`.
  2. Now The longest prefix containing at most 2 distinct characters is `"bc"`, so we remove it and `s` becomes `"a"`.
  3. Finally, we remove `"a"` and `s` becomes empty, so the procedure ends.



Doing the operations, the string is divided into 3 partitions, so the answer is 3.

**Example 2:**

**Input:** s = "aabaab", k = 3

**Output:** 1

**Explanation:**

Initially `s` contains 2 distinct characters, so whichever character we change, it will contain at most 3 distinct characters, so the longest prefix with at most 3 distinct characters would always be all of it, therefore the answer is 1.

**Example 3:**

**Input:** s = "xxyz", k = 1

**Output:** 4

**Explanation:**

The optimal way is to change `s[0]` or `s[1]` to something other than characters in `s`, for example, to change `s[0]` to `w`.

Then `s` becomes `"wxyz"`, which consists of 4 distinct characters, so as `k` is 1, it will divide into 4 partitions.

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists only of lowercase English letters.
  * `1 <= k <= 26`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1_test.py`](../../../../../../test/python/dp/lc_3003_maximize_the_number_of_partitions_after_operations/Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1_test.py) · [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2_test.py`](../../../../../../test/python/dp/lc_3003_maximize_the_number_of_partitions_after_operations/Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2_test.py) · [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3_test.py`](../../../../../../test/python/dp/lc_3003_maximize_the_number_of_partitions_after_operations/Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1.py`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1.py)

```python
class Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1:
    def maxPartitionsAfterOperations(self, s: str, k: int) -> int:
        n = len(s)
        left = [[0] * 3 for _ in range(n)]
        right = [[0] * 3 for _ in range(n)]

        num, mask, count = 0, 0, 0
        for i in range(n - 1):
            binary = 1 << (ord(s[i]) - ord("a"))
            if not (mask & binary):
                count += 1
                if count <= k:
                    mask |= binary
                else:
                    num += 1
                    mask = binary
                    count = 1
            left[i + 1][0] = num
            left[i + 1][1] = mask
            left[i + 1][2] = count

        num, mask, count = 0, 0, 0
        for i in range(n - 1, 0, -1):
            binary = 1 << (ord(s[i]) - ord("a"))
            if not (mask & binary):
                count += 1
                if count <= k:
                    mask |= binary
                else:
                    num += 1
                    mask = binary
                    count = 1
            right[i - 1][0] = num
            right[i - 1][1] = mask
            right[i - 1][2] = count

        max_val = 0
        for i in range(n):
            seg = left[i][0] + right[i][0] + 2
            tot_mask = left[i][1] | right[i][1]
            tot_count = bin(tot_mask).count("1")
            if left[i][2] == k and right[i][2] == k and tot_count < 26:
                seg += 1
            elif min(tot_count + 1, 26) <= k:
                seg -= 1
            max_val = max(max_val, seg)
        return max_val
```

### 🐍 Python 2: Beats 98% | Explained — [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2.py`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2.py)

#### 📝 Explanation

**Explanation**

This problem finds the maximum number of partitions of a string s such that each partition contains at most k unique letters. The solution converts characters to bitmasks, builds prefix and suffix information to track groups, and examines all split points to determine the maximum partitions.

**Line 1:** Import List from the typing module to use for type hints.

        from typing import List

**Line 2:** Define a class Solution to contain the method.

        class Solution:

**Line 3:** Define the method maxPartitionsAfterOperations that takes a string s and an integer k, and returns an integer.

        def maxPartitionsAfterOperations(self, s: str, k: int) -> int:

**Line 4:** Store the length of the string s in the variable n.

        n = len(s)

**Line 5:** Convert each character in s to a bitmask where each bit represents a unique letter from 'a' to 'z'.

        bit_masks = [1 << (ord(c) - 97) for c in s]

**Line 6:** Define a helper function build_prefix_info that computes prefix information from a list of bitmasks.

        def build_prefix_info(arr: List[int]):

**Line 7:** Initialize prefix_count to [0] to store the number of groups formed up to each index.

        prefix_count = [0]

**Line 8:** Initialize prefix_mask to [0] to store the bitmask of the current group.

        prefix_mask = [0]

**Line 9:** Initialize mask to 0 to track the letters in the current group.

        mask = 0

**Line 10:** Initialize groups to 0 to count the number of partitions formed.

        groups = 0

**Line 11:** Start a loop over each bit in the input array arr.

        for bit in arr:

**Line 12:** Update the current group’s mask by adding the current letter using bitwise OR.

        mask |= bit

**Line 13:** Check if the number of unique letters in the current group exceeds k.

        if mask.bit_count() > k:

**Line 14:** If yes, increment the number of groups.

        groups += 1

**Line 15:** Reset the current group mask to only the current letter.

        mask = bit

**Line 16:** Append the current number of groups to prefix_count.

        prefix_count.append(groups)

**Line 17:** Append the current group’s mask to prefix_mask.

        prefix_mask.append(mask)

**Line 18:** Return the computed prefix_count and prefix_mask lists.

        return prefix_count, prefix_mask

**Line 19:** Compute prefix information from left to right using build_prefix_info.

        prefix_count, prefix_mask = build_prefix_info(bit_masks)

**Line 20:** Compute suffix information from right to left using build_prefix_info on the reversed array.

        suffix_count, suffix_mask = build_prefix_info(bit_masks[::-1])

**Line 21:** Initialize res to 0 to track the maximum number of partitions.

        res = 0

**Line 22:** Start a loop over all possible cut points in the string.

        for i in range(n):

**Line 23:** Get the number of groups on the left of the cut.

        left_groups = prefix_count[i]

**Line 24:** Get the number of groups on the right of the cut.

        right_groups = suffix_count[-(i + 2)]

**Line 25:** Get the bitmask of the last group on the left.

        left_mask = prefix_mask[i]

**Line 26:** Get the bitmask of the first group on the right.

        right_mask = suffix_mask[-(i + 2)]

**Line 27:** Combine left and right masks to see all letters if merged.

        combined_mask = left_mask | right_mask

**Line 28:** Count unique letters in the left mask.

        left_bits = left_mask.bit_count()

**Line 29:** Count unique letters in the right mask.

        right_bits = right_mask.bit_count()

**Line 30:** Count unique letters in the combined mask.

        combined_bits = combined_mask.bit_count()

**Line 31:** Check if combining left and right plus one extra operation stays within k.

        if min(combined_bits + 1, 26) <= k:

**Line 32:** If yes, total groups are left + right + 1.

        total = left_groups + right_groups + 1

**Line 33:** Check if both left and right groups have k letters and combined letters < 26.

        elif left_bits == right_bits == k and combined_bits < 26:

**Line 34:** If yes, total groups are left + right + 3.

        total = left_groups + right_groups + 3

**Line 35:** Otherwise, total groups are left + right + 2.

        else:
            total = left_groups + right_groups + 2

**Line 36:** Update res if the current total is greater than the previous maximum.

        if total > res:
            res = total

**Line 37:** Return the maximum number of partitions found.

        return res

___

**Complexity**

- **Time complexity: O(N)** - Single pass to build prefix/suffix info + linear loop over all cut points.

- **Space complexity: O(N)** - Storing prefix and suffix lists.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-partitions-after-operations/solutions/7281042/)_

```python
from typing import List

class Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2:
    def maxPartitionsAfterOperations(self, s: str, k: int) -> int:
        n = len(s)
        bit_masks = [1 << (ord(c) - 97) for c in s]

        def build_prefix_info(arr: List[int]):
            prefix_count = [0]
            prefix_mask = [0]
            mask = 0
            groups = 0
            for bit in arr:
                mask |= bit
                if mask.bit_count() > k:
                    groups += 1
                    mask = bit
                prefix_count.append(groups)
                prefix_mask.append(mask)
            return prefix_count, prefix_mask

        prefix_count, prefix_mask = build_prefix_info(bit_masks)
        suffix_count, suffix_mask = build_prefix_info(bit_masks[::-1])

        res = 0
        for i in range(n):
            left_groups = prefix_count[i]
            right_groups = suffix_count[-(i + 2)]
            left_mask = prefix_mask[i]
            right_mask = suffix_mask[-(i + 2)]
            combined_mask = left_mask | right_mask
            left_bits = left_mask.bit_count()
            right_bits = right_mask.bit_count()
            combined_bits = combined_mask.bit_count()

            if min(combined_bits + 1, 26) <= k:
                total = left_groups + right_groups + 1
            elif left_bits == right_bits == k and combined_bits < 26:
                total = left_groups + right_groups + 3
            else:
                total = left_groups + right_groups + 2

            if total > res:
                res = total

        return res
```

### 🐍 Python 3: 🌟 565 ms | Beats 51.64% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3.py`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

Here’s how I solved it step by step:

1. I converted every character into a **bitmask** —
   for example, `'a' → 1 << 0`, `'b' → 1 << 1`, etc.

2. Then, I defined a recursive DP function:

   * `i` → current index in the string
   * `canChange` → whether I still can change one character (1 or 0)
   * `mask` → bitmask representing current distinct characters in this partition

3. For each character, I have two choices:

   * Add it to the current partition (if distinct count ≤ k)
   * Start a new partition (if adding it exceeds k)

4. If I still have the change option, I try **changing the current character** to all 26 possibilities and compute the best outcome.

5. Finally, the answer is `dp(0, 1, 0) + 1`
   (we add 1 because the last segment counts as one partition).

6. Memoization ensures we don’t recompute the same states multiple times, making the solution efficient.

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-partitions-after-operations/solutions/7280985/)_

```python
from functools import cache

class Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3:
    def maxPartitionsAfterOperations(self, s: str, k: int) -> int:
        n = len(s)
        masks = [1 << (ord(c) - ord('a')) for c in s]

        @cache
        def dp(i, can_change, mask):
            if i == n:
                return 0
            new_mask = mask | masks[i]
            res = 0

            if new_mask.bit_count() > k:
                res = 1 + dp(i + 1, can_change, masks[i])
            else:
                res = dp(i + 1, can_change, new_mask)

            if can_change:
                for j in range(26):
                    changed_mask = mask | (1 << j)
                    if changed_mask.bit_count() > k:
                        res = max(res, 1 + dp(i + 1, 0, 1 << j))
                    else:
                        res = max(res, dp(i + 1, 0, changed_mask))
            return res

        return dp(0, 1, 0) + 1
```
