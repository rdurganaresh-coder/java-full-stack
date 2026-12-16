[← Back to Strings](../../README.md)

# 🧩 #1520 — Maximum Number of Non-Overlapping Substrings (Python)

## 📖 Problem Statement

Given a string `s` of lowercase letters, you need to find the maximum number of **non-empty** substrings of `s` that meet the following conditions:

  1. The substrings do not overlap, that is for any two substrings `s[i..j]` and `s[x..y]`, either `j < x` or `i > y` is true.
  2. A substring that contains a certain character `c` must also contain all occurrences of `c`.



Find _the maximum number of substrings that meet the above conditions_. If there are multiple solutions with the same number of substrings, _return the one with minimum total length._ It can be shown that there exists a unique solution of minimum total length.

Notice that you can return the substrings in **any** order.

**Example 1:**
    
    
    **Input:** s = "adefaddaccc"
    **Output:** ["e","f","ccc"]
    **Explanation:** The following are all the possible substrings that meet the conditions:
    [
      "adefaddaccc"
      "adefadda",
      "ef",
      "e",
      "f",
      "ccc",
    ]
    If we choose the first string, we cannot choose anything else and we'd get only 1. If we choose "adefadda", we are left with "ccc" which is the only one that doesn't overlap, thus obtaining 2 substrings. Notice also, that it's not optimal to choose "ef" since it can be split into two. Therefore, the optimal way is to choose ["e","f","ccc"] which gives us 3 substrings. No other solution of the same number of substrings exist.
    

**Example 2:**
    
    
    **Input:** s = "abbaccd"
    **Output:** ["d","bb","cc"]
    **Explanation:** Notice that while the set of substrings ["d","abba","cc"] also has length 3, it's considered incorrect since it has larger total length.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1_test.py`](../../../../../../test/python/strings/lc_1520_maximum_number_of_non_overlapping_substrings/Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1_test.py) · [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2_test.py`](../../../../../../test/python/strings/lc_1520_maximum_number_of_non_overlapping_substrings/Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2_test.py) · [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3_test.py`](../../../../../../test/python/strings/lc_1520_maximum_number_of_non_overlapping_substrings/Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1.py`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1.py)

```python
class Seg:
    def __init__(self, left=-1, right=-1):
        self.left = left
        self.right = right

    def __lt__(self, rhs):
        return (
            self.left > rhs.left
            if self.right == rhs.right
            else self.right < rhs.right
        )


class Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1:
    def maxNumOfSubstrings(self, s: str) -> List[str]:
        seg = [Seg() for _ in range(26)]
        # Preprocess the left and right endpoints.
        for i in range(len(s)):
            char_idx = ord(s[i]) - ord("a")
            if seg[char_idx].left == -1:
                seg[char_idx].left = seg[char_idx].right = i
            else:
                seg[char_idx].right = i

        for i in range(26):
            if seg[i].left != -1:
                j = seg[i].left
                while j <= seg[i].right:
                    char_idx = ord(s[j]) - ord("a")
                    if (
                        seg[i].left <= seg[char_idx].left
                        and seg[char_idx].right <= seg[i].right
                    ):
                        pass
                    else:
                        seg[i].left = min(seg[i].left, seg[char_idx].left)
                        seg[i].right = max(seg[i].right, seg[char_idx].right)
                        j = seg[i].left
                    j += 1

        # Greedily select intervals.
        seg.sort()
        ans = list()
        end = -1
        for segment in seg:
            left, right = segment.left, segment.right
            if left == -1:
                continue
            if end == -1 or left > end:
                end = right
                ans.append(s[left : right + 1])

        return ans
```

### 🐍 Python 2: 100% - [Hard Problem with Easy Approach ] with 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2.py`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2.py)

#### 📝 Explanation

**Intuition**

A valid substring must contain every occurrence of every character that appears inside it.

For each character, we can record:

- Its first occurrence.
- Its last occurrence.
- Its total frequency.

These values describe the interval that must be covered if that character belongs to a selected substring.

The key observation is that an interval `[left, right]` is complete when the total number of occurrences of the characters collected inside it equals:

This means every position inside the interval belongs to those characters, and all occurrences of those characters are contained inside the interval.

We can process characters in first-occurrence order and use a queue to build these valid intervals greedily.

**Approach**

1. Count the frequency of every character in `s`.

2. For every character, store:

3. Process the distinct characters in the order of their first appearance.

4. For each character, add its information to the front of the queue:

5. Scan the current queue and maintain:

6. After adding each queued character, check:

If this is true, `[left, right]` forms a complete valid substring.

7. Add:

to the result.

8. Clear the queue after selecting a valid substring so the next selected substring starts independently and does not overlap it.

9. Continue processing the remaining characters.

10. Return all selected substrings.

**Complexity**

- Time complexity:

`O(n)`

Building the frequency, first occurrence, and last occurrence information requires `O(n)` time.

There are at most `26` distinct lowercase English letters, so all queue operations and scans are bounded by a constant.

Therefore, the overall time complexity is:

`O(n)`

- Space complexity:

`O(n)`

The character information and queue contain at most `26` entries, which is `O(1)` auxiliary space.

However, the returned substrings can contain up to `O(n)` total characters.

Therefore, including the output:

`O(n)`

Auxiliary space excluding the output is:

`O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/solutions/8527189/)_

```python
class Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2:
    def maxNumOfSubstrings(self, s: str) -> list[str]:
        counts = Counter(s)
        first = {c: s.find(c) for c in counts}
        last = {c: s.rfind(c) for c in counts}

        res = []
        queue = deque()

        for c in counts:
            queue.appendleft([first[c], last[c], counts[c]])

            left = inf
            right = -inf
            total = 0

            for x, y, z in queue:
                total += z
                left = min(left, x)
                right = max(right, y)

                if total == right - left + 1:
                    break

            if total == right - left + 1:
                res.append(s[left:right + 1])
                queue.clear()

        return res
```

### 🐍 Python 3: ᯓ★ Trust me it's not Hard! • Sorting → Greedy | Visual Flow ⚡︎ • Easy Explanation!✈︎ — [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3.py`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3.py)

#### 📝 Explanation

***Growth comes from solving things you do not know yet!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

- The key idea is simple:
A valid substring must contain ALL occurrences of every character inside it.

So while scanning:

• Find a character → check its last occurrence.
• If its last occurrence is outside our current range → expand `r`.
• If `firstOccurrence[x] < l` → invalid, because `x` appeared before our substring.

Example:

- Keep expanding until every character is fully included.

**⧉ Approach With Visualization!**

>*The steps below follow the code from top to bottom.*

**Step 1 : Record First and Last Occurrence of Every Character**

**Step 2 : Loop Over Each Character as a Candidate Start**

- We set our initial window to span all occurrences of `c`:

**Step 3 : Scan Inside the Window, Character by Character**

- Every character `x` inside the window gets checked against two rules!

**Rule A: Reject If `x` Appeared Before `l`**

- If `x` already appeared *before* our start, including `x` would force us to reach outside the substring  impossible:

- So this whole candidate is thrown away.

**Rule B: Expand `r` to Swallow All of `x`**

- This is the heart of the algorithm. Watch it run on `"abaabbcaaabbbccd"` starting from `'a'`:

- Inside this window we meet `b` and `c`, and both extend beyond it:

- Because `r` grew, the loop keeps scanning into the newly added region. Final window:

Now every character inside `[l..r]` has all its occurrences included. Without this expansion we'd have wrongly accepted `[ a b a a b b c a a ]`, even though `b` and `c` live outside it.

**Step 4 : Save the Interval as `{r, l}`**

Notice the **reversed** order storing `{r, l}` instead of `{l, r}` means the default sort in the next step orders by **ending position**, which is exactly what the greedy step needs.

**Step 5 : Sort by Earliest Ending**

**Step 6 : Greedily Take Non-Overlapping Intervals**

---
**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/solutions/8527136/)_

```python
class Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3:
    def maxNumOfSubstrings(self, s):
        n = len(s)

        first = [n] * 26
        last = [-1] * 26

        # Find first and last occurrence
        for i, ch in enumerate(s):
            c = ord(ch) - ord('a')
            first[c] = min(first[c], i)
            last[c] = i

        intervals = []

        # Build valid intervals
        for c in range(26):
            if last[c] == -1:
                continue

            l, r = first[c], last[c]
            valid = True

            i = l
            while i <= r:
                x = ord(s[i]) - ord('a')

                # x has an occurrence before l
                if first[x] < l:
                    valid = False
                    break

                # Must include all occurrences of x
                r = max(r, last[x])
                i += 1

            if valid:
                intervals.append((r, l))

        # Earliest ending interval first
        intervals.sort()

        ans = []
        prevEnd = -1

        for r, l in intervals:
            if l > prevEnd:
                ans.append(s[l:r + 1])
                prevEnd = r

        return ans
```
