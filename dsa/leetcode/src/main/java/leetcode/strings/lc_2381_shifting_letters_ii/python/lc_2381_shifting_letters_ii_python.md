[← Back to Strings](../../README.md)

# 🧩 #2381 — Shifting Letters II (Python)

## 📖 Problem Statement

You are given a string `s` of lowercase English letters and a 2D integer array `shifts` where `shifts[i] = [start_i, end_i, direction_i]`. For every `i`, **shift** the characters in `s` from the index `start_i` to the index `end_i` (**inclusive**) forward if `direction_i = 1`, or shift the characters backward if `direction_i = 0`.

Shifting a character **forward** means replacing it with the **next** letter in the alphabet (wrapping around so that `'z'` becomes `'a'`). Similarly, shifting a character **backward** means replacing it with the **previous** letter in the alphabet (wrapping around so that `'a'` becomes `'z'`).

Return _the final string after all such shifts to_`s` _are applied_.

**Example 1:**
    
    
    **Input:** s = "abc", shifts = [[0,1,0],[1,2,1],[0,2,1]]
    **Output:** "ace"
    **Explanation:** Firstly, shift the characters from index 0 to index 1 backward. Now s = "zac".
    Secondly, shift the characters from index 1 to index 2 forward. Now s = "zbd".
    Finally, shift the characters from index 0 to index 2 forward. Now s = "ace".

**Example 2:**
    
    
    **Input:** s = "dztz", shifts = [[0,0,0],[1,1,1]]
    **Output:** "catz"
    **Explanation:** Firstly, shift the characters from index 0 to index 0 backward. Now s = "cztz".
    Finally, shift the characters from index 1 to index 1 forward. Now s = "catz".
    

**Constraints:**

  * `1 <= s.length, shifts.length <= 5 * 10^4`
  * `shifts[i].length == 3`
  * `0 <= start_i <= end_i < s.length`
  * `0 <= direction_i <= 1`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2381_ShiftingLettersIi_Approach1_test.py`](../../../../../../test/python/strings/lc_2381_shifting_letters_ii/Solution2381_ShiftingLettersIi_Approach1_test.py) · [`Solution2381_ShiftingLettersIi_Approach2_test.py`](../../../../../../test/python/strings/lc_2381_shifting_letters_ii/Solution2381_ShiftingLettersIi_Approach2_test.py) · [`Solution2381_ShiftingLettersIi_Approach3_test.py`](../../../../../../test/python/strings/lc_2381_shifting_letters_ii/Solution2381_ShiftingLettersIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2381_ShiftingLettersIi_Approach1.py`](./Solution2381_ShiftingLettersIi_Approach1.py)

```python
class Solution2381_ShiftingLettersIi_Approach1:
    def shiftingLetters(self, s: str, shifts: list[list[int]]) -> str:
        n = len(s)
        diff_array = [
            0
        ] * n  # Initialize a difference array with all elements set to 0

        # Process each shift operation
        for shift in shifts:
            if shift[2] == 1:  # If direction is forward (1)
                diff_array[shift[0]] += 1  # Increment at the start index
                if shift[1] + 1 < n:
                    diff_array[
                        shift[1] + 1
                    ] -= 1  # Decrement at the end+1 index
            else:  # If direction is backward (0)
                diff_array[shift[0]] -= 1  # Decrement at the start index
                if shift[1] + 1 < n:
                    diff_array[
                        shift[1] + 1
                    ] += 1  # Increment at the end+1 index

        result = list(s)
        number_of_shifts = 0

        # Apply the shifts to the string
        for i in range(n):
            number_of_shifts = (
                number_of_shifts + diff_array[i]
            ) % 26  # Update cumulative shifts, keeping within the alphabet range
            if number_of_shifts < 0:
                number_of_shifts += 26  # Ensure non-negative shifts

            # Calculate the new character by shifting `s[i]`
            shifted_char = chr(
                (ord(s[i]) - ord("a") + number_of_shifts) % 26 + ord("a")
            )
            result[i] = shifted_char

        return "".join(result)
```

### 🐍 Python 2: Optimised Prefix Sum Detailed Expiation Beats 100% — [`Solution2381_ShiftingLettersIi_Approach2.py`](./Solution2381_ShiftingLettersIi_Approach2.py)

#### 📝 Explanation

**🧠 Problem Understanding and Intuition**

The problem asks us to perform shifts on a string, where each shift operation modifies the letters in a specified range. The challenge is to compute the final result after applying all shifts efficiently.

**🔑 Key Insight**

Instead of applying shifts directly for each operation, we can use a **difference array** technique, which will allow us to perform all operations in an optimal time complexity.

---

**6 jan solution https://surl.li/gmdfks**

**🛠️ Approach**

**🔄 Difference Array**

We use an auxiliary array (difference array) to efficiently manage range update operations. Instead of updating all elements within a range directly, we mark the starting and ending points of the range and use a prefix sum to process the updates later.

**Steps for Range Update**

**1. Marking the Start (L) of the Range**

- If the direction of the shift is **right** (increment), we mark the start of the range by:
  `Diff[L] += 1`
- If the direction is **left** (decrement), we mark it as:
  `Diff[L] -= 1`

**2. Marking the End (R) of the Range**

- If the direction is **right** (increment), mark the end by:
  `Diff[R+1] -= 1`
- If the direction is **left** (decrement), mark the end as:
  `Diff[R+1] += 1`

**3. Processing the Queries**

- After marking the ranges, we compute the **prefix sum** of the `Diff[]` array to get the final updated values.

**Formula for Marking the Range**

- If the direction is **right**:
  `Diff[L] += 1` and `Diff[R+1] -= 1`
- If the direction is **left**:
  `Diff[L] -= 1` and `Diff[R+1] += 1`

**📈 Apply Shift**

- After marking the differences in the auxiliary array, we compute the **cumulative sum** using prefix Sum to determine how much each index of the string should be shifted.

**🔠 Shifting Characters**

- Once we have the cumulative shifts, we apply the shifts to the string characters and return the modified string.
- `Formula =  s[i] = 'a' + (s[i] - 'a' + netShift) % 26; netShift = number of total shift at index i`

---

**📝 Example Walkthrough**

**🔍 Given**

- **String:** `"abc"`
- **Shifts:** `[[0, 1, 1], [1, 2, 0]]`

---

**🔄 Step-by-Step Breakdown**

|| **Initial String:** `"abc"` ||
| --- | --- |
| **Shifts:** `[[0, 1, 1], [1, 2, 0]]` |

**🛠️ Apply Shifts Using Difference Array**

- Create a Difference Array `shift[]` initialized with zeros:

| index | 0 | 1 | 2 | 3 |
| ---   | --- | --- | --- | --- |
| shift | 0 | 0 | 0 | 0 |

**🔼 First Shift [0, 1, 1]** (Shift from index 0 to 1 in +1 direction):

| index | 0 | 1 | 2 | 3 |
| ---   | --- | --- | --- | --- |
| shift | +1 | 0 | -1 | 0 |

**🔽 Second Shift [1, 2, 0]** (Shift from index 1 to 2 in 0 direction):

| index | 0 | 1 | 2 | 3 |
| ---   | --- | --- | --- | --- |
| shift | +1 | -1 | -1 | +1 |

**🔢 Compute Cumulative Shifts**

Now, compute the cumulative sum of the `shift[]` array:

| index            | 0 | 1 | 2 |  3 |
| ---              | --- | --- | --- | --- |
| cumulative shift | 1 | 0 | -1 | +1 |

---

**📝 Apply Shifts to String**

- `'a'` at index 0 is shifted by 1, resulting in `'b'`.
- `'b'` at index 1 is shifted by 0, resulting in `'b'`.
- `'c'` at index 2 is shifted by -1, resulting in `'b'`.

Thus, the final result after applying all the shifts is:

|| **Resulting String:** `"bbb"` ||

---

**🧮 Complexity Analysis**

**⏱️ Time Complexity**

The time complexity is `O(n + m)`, where:
- `n` is the length of the string.
- `m` is the number of shift operations.

This is because:
- We only make two passes through the string—one for processing the shifts and one for applying the final shifts.

**💾 Space Complexity**

The space complexity is `O(n)` due to the auxiliary array used for the shifts.

---

**💻 Final Solution Code**

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters-ii/solutions/6231675/)_

```python
class Solution2381_ShiftingLettersIi_Approach2:
    def shiftingLetters(self, s: str, shifts: list[list[int]]) -> str:
        n = len(s)
        shift = [0] * (n + 1)

        for shiftOp in shifts:
            start, end, direction = shiftOp
            shift[start] += (1 if direction == 1 else -1)
            if end + 1 < n:
                shift[end + 1] -= (1 if direction == 1 else -1)

        currentShift = 0
        shiftList = list(s)
        for i in range(n):
            currentShift += shift[i]
            netShift = (currentShift % 26 + 26) % 26
            shiftList[i] = chr((ord(shiftList[i]) - ord('a') + netShift) % 26 + ord('a'))

        return ''.join(shiftList)
```

### 🐍 Python 3: Line sweep+partial_sum|C++, Python|beats 100% — [`Solution2381_ShiftingLettersIi_Approach3.py`](./Solution2381_ShiftingLettersIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Consider the tuples (s, e, d) in `shifts`, use the concept of line sweep to set

Then use `partial_sum( accumulate in Python)` for the the prefix sum
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize the vector `apply` with `n+1` times `0`
2. Use a loop to proceed for  `(s, e-1, d) in shifts`:
`apply[s]+=d; apply[e]-=d;`
3. apply `paritial_sum` to `apply`
4. Transverse for each char& `c=s[i]` in `s`

5. return `s`
6. Python code is made. Use `accumulate` for prefix sum. The Python string is immutable, slight more complicated than the one in C++.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n+|shifts|)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**Code partial_sum|C++ 0ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters-ii/solutions/6231666/)_

```python
class Solution2381_ShiftingLettersIi_Approach3:
    def shiftingLetters(self, s: str, shifts: List[List[int]]) -> str:
        n, sz= len(s), len(shifts)
        app=[0]*(n+1)
        for b, e, d in shifts:
            app[b]+=(d*2-1)
            app[e+1]-=(d*2-1)
        app=list(accumulate(app))
        s0=[]
        for i, c in enumerate(s):
            t=(app[i]+ord(c)-97)%26+97
            if t<97: t+=26
            s0.append(chr(t))
        return "".join(s0)
```
