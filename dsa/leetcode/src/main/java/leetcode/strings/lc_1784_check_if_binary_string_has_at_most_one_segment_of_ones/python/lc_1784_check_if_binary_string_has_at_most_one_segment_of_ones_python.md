[← Back to Strings](../../README.md)

# 🧩 #1784 — Check if Binary String Has at Most One Segment of Ones (Python)

## 📖 Problem Statement

Given a binary string `s` **​​​​​without leading zeros** , return `true`​​​ _if_`s` _contains**at most one contiguous segment of ones**_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s = "1001"
    **Output:** false
    **Explanation:** The string has two segments of size 1.
    

**Example 2:**
    
    
    **Input:** s = "110"
    **Output:** true

**Constraints:**

  * `1 <= s.length <= 100`
  * `s[i]`​​​​ is either `'0'` or `'1'`.
  * `s[0]` is `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1_test.py`](../../../../../../test/python/strings/lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones/Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1_test.py) · [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2_test.py`](../../../../../../test/python/strings/lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones/Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2_test.py) · [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3_test.py`](../../../../../../test/python/strings/lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones/Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1.py`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1.py)

```python
class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1:
    def checkOnesSegment(self, s: str) -> bool:
        return "01" not in s
```

### 🐍 Python 2: 🔥Naruto Beats 100% VIDEO - SEE IT VISUALLY 🔥 — [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2.py`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2.py)

#### 📝 Explanation

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1784-check-binary-string-one-segment)👆🔗**

> [potd/1784-check-binary-string-one-segment](https://code-crusaders-leetcode.vercel.app/potd/1784-check-binary-string-one-segment)👆🔗

---
---

**🍥 Extra: Naruto Analogy For People Who Like It**

> (Skip the section if not interested)

During the **Chunin Exams**, Naruto fights **Neji Hyuga**.

Early in the fight, Neji shuts down Naruto’s tenketsu (chakra points) using the **Gentle Fist**.

Naruto:
“My chakra flow stopped…”

From the stands, **Shikamaru Nara** explains:

“Once Neji closes the chakra points, the flow shouldn’t start again.”

But if suddenly chakra bursts again:

Naruto:
“Wait… my chakra came back!”

Shikamaru:
“Then something unusual happened.”

Same rule as the string:

But if it becomes:

Shikamaru:

“Once it stops, it shouldn’t start again.”

---
---

**What Is The Question Really Asking?**

Given a **binary string `s`**.

Check if **all `1`s appear in only ONE continuous block**.

Valid:

Invalid:

Rule:

---

**Understand With Example**

| String   | Visual    | Segments of `1` | Result  |
| -------- | --------- | --------------- | ------- |
| `110`    | `11 0`    | 1 segment       | ✅ True  |
| `1001`   | `1 00 1`  | 2 segments      | ❌ False |
| `111000` | `111 000` | 1 segment       | ✅ True  |
| `101`    | `1 0 1`   | 2 segments      | ❌ False |

---

**Core Idea**

We track **whether a `0` has appeared after `1`s**.

> "Naruto: Once the shadow clone disappears, it shouldn't suddenly appear again. 😅"

Simple rule:

---

**Pattern Used**

**Single Pass + State Tracking**

Common interview pattern:

Pattern template:

---

**Step-by-Step Logic**

| Step | Current Char | State (`seenZero`) | Action                   |
| ---- | ------------ | ------------------ | ------------------------ |
| 1    | Start        | false              | begin scan               |
| 2    | `1`          | false              | continue                 |
| 3    | `1`          | false              | continue                 |
| 4    | `0`          | true               | mark zero seen           |
| 5    | `0`          | true               | continue                 |
| 6    | `1`          | true               | ❌ invalid → return false |

---

**Why This Is Efficient**

| Metric           | Value    |
| ---------------- | -------- |
| Time Complexity  | **O(n)** |
| Space Complexity | **O(1)** |

Reason:

---

**One-Line Trick**

Many people solve it with:

Simplest trick:

But **interviews prefer the loop version** because it shows your logic.

---

✅ **Key Notes**

---

**Upvote If It Helped 👍**

_Explanation source: [original post](https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/solutions/7628333/)_

```python
class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2:
    def checkOnesSegment(self, s: str) -> bool:
        seen_zero = False

        for c in s:
            if c == '0':
                seen_zero = True
            elif seen_zero:
                return False

        return True
```

### 🐍 Python 3: B K's Solution (100% Beats || HINT: No Leading Zeros || 1Line Solution) — [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3.py`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3.py)

#### 📝 Explanation

**Hint: No Leading Zeros and s[0] is always 1**

**If the String has "01" as a substring the output is always FALSE**

**Question in Simple English**

**No 1(One's) will appear after the occurance of 0(Zero's)**

**Examples**

**Example 1**

**Example 2**

**Example 3**

**Condition to check**

**Intuition**

1. We need to check if all the 1s in the binary string s form at most one contiguous segment.
2. My first thought was to iterate through the string and detect if there is any '1' appearing after a '0' has already followed previous 1s.
3. If such a situation occurs, it means there are multiple segments of 1s.

**Approach**

1. Start iterating from the second character of the string.

2. Whenever we find a 1 that is immediately after a 0, return False.

3. If we finish the iteration without finding such a case, return True.

This ensures that all 1s, if present, are part of a single contiguous segment.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**
**Solution 1**

**Solution 2**

**The if condition can be re-written as String without "01" as Substring**

_Explanation source: [original post](https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/solutions/7628429/)_

```python
class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3:
    def checkOnesSegment(self, s: str) -> bool:
        for i in range(1, len(s)):
            if s[i] == '1' and s[i - 1] == '0': 
                return False
        return True
```
