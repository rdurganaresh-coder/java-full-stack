[← Back to Strings](../../README.md)

# 🧩 #3324 — Find the Sequence of Strings Appeared on the Screen (Python)

## 📖 Problem Statement

You are given a string `target`.

Alice is going to type `target` on her computer using a special keyboard that has **only two** keys:

  * Key 1 appends the character `"a"` to the string on the screen.
  * Key 2 changes the **last** character of the string on the screen to its **next** character in the English alphabet. For example, `"c"` changes to `"d"` and `"z"` changes to `"a"`.



**Note** that initially there is an _empty_ string `""` on the screen, so she can **only** press key 1.

Return a list of _all_ strings that appear on the screen as Alice types `target`, in the order they appear, using the **minimum** key presses.

**Example 1:**

**Input:** target = "abc"

**Output:** ["a","aa","ab","aba","abb","abc"]

**Explanation:**

The sequence of key presses done by Alice are:

  * Press key 1, and the string on the screen becomes `"a"`.
  * Press key 1, and the string on the screen becomes `"aa"`.
  * Press key 2, and the string on the screen becomes `"ab"`.
  * Press key 1, and the string on the screen becomes `"aba"`.
  * Press key 2, and the string on the screen becomes `"abb"`.
  * Press key 2, and the string on the screen becomes `"abc"`.



**Example 2:**

**Input:** target = "he"

**Output:** ["a","b","c","d","e","f","g","h","ha","hb","hc","hd","he"]

**Constraints:**

  * `1 <= target.length <= 400`
  * `target` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen_test.py`](../../../../../../test/python/strings/lc_3324_find_the_sequence_of_strings_appeared_on_the_screen/Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen_test.py)

### 🐍 Python 1: Direct Construction — O(n·m) Time — [`Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen.py`](./Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen.py)

#### 📝 Explanation

**Intuition**

Alice can only:
1. Append 'a' to the current string
2. Increment the last character ('a' → 'b', ..., 'z' → 'a')

To build `target` with minimum key presses, we:
- Add 'a' for each new position
- Increment it step-by-step until it matches the target character

**Approach**

For each character `ch` in `target`:
1. Keep the already built prefix
2. Append all intermediate characters from 'a' to `ch`
3. Extend the prefix with `ch` for the next iteration

This avoids simulating each key press and directly generates all intermediate strings.

**Complexity**

- Time complexity: $$O(n \cdot m)$$
  - `n` = length of target
  - `m` = maximum distance from 'a' to target character (max 26)
  - Each character requires up to 26 iterations

- Space complexity: $$O(n^2)$$
  - Result contains strings of lengths 1, 2, ..., n
  - Total characters stored: 1 + 2 + ... + n = n(n+1)/2

_Explanation source: [original post](https://leetcode.com/problems/find-the-sequence-of-strings-appeared-on-the-screen/solutions/7638515/)_

```python
class Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen:
    def stringSequence(self, target: str) -> List[str]:
        res = []
        prefix = ""

        for ch in target:
            for code in range(ord('a'), ord(ch) + 1):
                res.append(prefix + chr(code))

            prefix += ch

        return res
```
