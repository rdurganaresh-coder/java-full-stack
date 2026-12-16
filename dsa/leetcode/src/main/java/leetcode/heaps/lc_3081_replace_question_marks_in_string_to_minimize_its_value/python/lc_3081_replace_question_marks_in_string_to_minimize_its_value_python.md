[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3081 — Replace Question Marks in String to Minimize Its Value (Python)

## 📖 Problem Statement

You are given a string `s`. `s[i]` is either a lowercase English letter or `'?'`.

For a string `t` having length `m` containing **only** lowercase English letters, we define the function `cost(i)` for an index `i` as the number of characters **equal** to `t[i]` that appeared before it, i.e. in the range `[0, i - 1]`.

The **value** of `t` is the **sum** of `cost(i)` for all indices `i`.

For example, for the string `t = "aab"`:

  * `cost(0) = 0`
  * `cost(1) = 1`
  * `cost(2) = 0`
  * Hence, the value of `"aab"` is `0 + 1 + 0 = 1`.



Your task is to **replace all** occurrences of `'?'` in `s` with any lowercase English letter so that the **value** of `s` is **minimized**.

Return _a string denoting the modified string with replaced occurrences of_`'?'`_. If there are multiple strings resulting in the**minimum value** , return the lexicographically smallest one._

**Example 1:**

**Input:** s = "???" 

**Output:** "abc" 

**Explanation:** In this example, we can replace the occurrences of `'?'` to make `s` equal to `"abc"`.

For `"abc"`, `cost(0) = 0`, `cost(1) = 0`, and `cost(2) = 0`.

The value of `"abc"` is `0`.

Some other modifications of `s` that have a value of `0` are `"cba"`, `"abz"`, and, `"hey"`.

Among all of them, we choose the lexicographically smallest.

**Example 2:**

**Input:** s = "a?a?"

**Output:** "abac"

**Explanation:** In this example, the occurrences of `'?'` can be replaced to make `s` equal to `"abac"`.

For `"abac"`, `cost(0) = 0`, `cost(1) = 0`, `cost(2) = 1`, and `cost(3) = 0`.

The value of `"abac"` is `1`.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either a lowercase English letter or `'?'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue_test.py`](../../../../../../test/python/heaps/lc_3081_replace_question_marks_in_string_to_minimize_its_value/Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue_test.py)

### 🐍 Python 1:  minimizeStringValue — [`Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue.py`](./Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue.py)

#### 📝 Explanation

**Intuition**

 Replace '?' with letters to make the final string lexicographically minimal.
 We must also balance character frequencies: always use the least-frequent letter.
 But if we insert letters immediately, the string may become lexicographically worse.
 Solution: choose letters by minimal frequency, collect them, sort them, then place them.

**Approach**

 1. Count frequencies of existing letters.
 2. Store indices of '?'.
 3. Use a min-heap of (frequency, letter).
 4. For each '?', pop the least-frequent letter, increase freq, and store chosen letters.
 5. Sort chosen letters to achieve lexicographically smallest result.
 6. Fill '?' positions with sorted letters.
 7. Return result.

**Complexity**

 Time: O(m log m), m = number of '?'.
 Space: O(m + 26).

_Explanation source: [original post](https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/solutions/7777353/)_

```python
class Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue:
    def minimizeStringValue(self, s: str) -> str:

        freq = [0]*26
        q_idx = []

        for i, c in enumerate(s):
            if c == '?':
                q_idx.append(i)
            else:
                freq[ord(c)-97] += 1

        heap = [(freq[i], i) for i in range(26)]
        heapq.heapify(heap)

        assigned = []
        for _ in q_idx:
            f, ch = heapq.heappop(heap)
            assigned.append(ch)
            heapq.heappush(heap, (f+1, ch))

        assigned.sort()

        ans = list(s)
        for i, idx in enumerate(q_idx):
            ans[idx] = chr(assigned[i] + 97)

        return "".join(ans)
```
