[← Back to Strings](../../README.md)

# 🧩 #2264 — Largest 3-Same-Digit Number in String (Python)

## 📖 Problem Statement

You are given a string `num` representing a large integer. An integer is **good** if it meets the following conditions:

  * It is a **substring** of `num` with length `3`.
  * It consists of only one unique digit.



Return _the**maximum good** integer as a **string** or an empty string _`""`_if no such integer exists_.

Note:

  * A **substring** is a contiguous sequence of characters within a string.
  * There may be **leading zeroes** in `num` or a good integer.



**Example 1:**
    
    
    **Input:** num = "6** _777_** 133339"
    **Output:** "777"
    **Explanation:** There are two distinct good integers: "777" and "333".
    "777" is the largest, so we return "777".
    

**Example 2:**
    
    
    **Input:** num = "23** _000_** 19"
    **Output:** "000"
    **Explanation:** "000" is the only good integer.
    

**Example 3:**
    
    
    **Input:** num = "42352338"
    **Output:** ""
    **Explanation:** No substring of length 3 consists of only one unique digit. Therefore, there are no good integers.
    

**Constraints:**

  * `3 <= num.length <= 1000`
  * `num` only consists of digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2264_Largest3SameDigitNumberInString_Approach1_test.py`](../../../../../../test/python/strings/lc_2264_largest_3_same_digit_number_in_string/Solution2264_Largest3SameDigitNumberInString_Approach1_test.py) · [`Solution2264_Largest3SameDigitNumberInString_Approach2_test.py`](../../../../../../test/python/strings/lc_2264_largest_3_same_digit_number_in_string/Solution2264_Largest3SameDigitNumberInString_Approach2_test.py) · [`Solution2264_Largest3SameDigitNumberInString_Approach3_test.py`](../../../../../../test/python/strings/lc_2264_largest_3_same_digit_number_in_string/Solution2264_Largest3SameDigitNumberInString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2264_Largest3SameDigitNumberInString_Approach1.py`](./Solution2264_Largest3SameDigitNumberInString_Approach1.py)

```python
class Solution2264_Largest3SameDigitNumberInString_Approach1:
    def largestGoodInteger(self, num: str) -> str:
        same_digit_numbers = ["999", "888", "777", "666", "555", "444", "333", "222", "111", "000"]

        # Check whether the 'num' string contains the 'same_digit_number' string or not.
        def contains(same_digit_number):
            for index in range(len(num) - 2):
                if num[index] == same_digit_number[0] and \
                   num[index + 1] == same_digit_number[1] and \
                   num[index + 2] == same_digit_number[2]:
                    return True
            return False

        # Iterate on all 'same_digit_numbers' and check if the string 'num' contains it.
        for same_digit_number in same_digit_numbers:
            if contains(same_digit_number):
                # Return the current 'same_digit_number'.
                return same_digit_number
        # No 3 consecutive same digits are present in the string 'num'.
        return ""
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2264_Largest3SameDigitNumberInString_Approach2.py`](./Solution2264_Largest3SameDigitNumberInString_Approach2.py)

```python
class Solution2264_Largest3SameDigitNumberInString_Approach2:
    def largestGoodInteger(self, num: str) -> str:
        # Assign 'max_digit' to NUL character (smallest ASCII value character)
        max_digit = '\0'

        # Iterate on characters of the num string.
        for index in range(len(num) - 2):
            # If 3 consecutive characters are the same,
            # store the character in 'max_digit' if it's bigger than what it already stores.
            if num[index] == num[index + 1] == num[index + 2]:
                max_digit = max(max_digit, num[index])

        # If 'max_digit' is NUL, return an empty string; otherwise, return a string of size 3 with 'max_digit' characters.
        return '' if max_digit == '\0' else max_digit * 3
```

### 🐍 Python 3: ✅ Simple Trick💡|100% Runtime Beat⚡🧩🚀 Sliding Window 💡🚀|🔍Largest Good Integer via Direct Scan🎯 — [`Solution2264_Largest3SameDigitNumberInString_Approach3.py`](./Solution2264_Largest3SameDigitNumberInString_Approach3.py)

#### 📝 Explanation

**2264. Largest 3-Same-Digit Number in String**

**Problem Restatement**

We are given a string `num` that represents a large integer.
We need to find the **largest substring** of length **3** where all digits are the same.
If there is no such substring, return an empty string.

---

**Intuition**

A "good integer" is:
1. Exactly **3 digits long**.
2. All three digits are **identical**.

Example of good integers: `"000"`, `"777"`, `"555"`.
Example of non-good integers: `"123"`, `"455"`, `"989"`.

We just need to check each substring of length 3, verify if all digits match, and keep track of the largest one.

---

**Approach**

1. Loop through each possible starting index `i` from `0` to `len(num) - 3`.
2. Extract the substring `num[i:i+3]`.
3. Check if all three characters are equal (`num[i] == num[i+1] == num[i+2]`).
4. If yes, compare it with the current best substring and update if it's larger.
5. After the loop, return the best found substring. If none found, return an empty string.

---

**Example Walkthrough**

**Example 1**

num = "6777133339"

i=0: "677" → ❌
i=1: "777" → ✅ best = "777"
i=2: "771" → ❌
i=3: "713" → ❌
i=4: "133" → ❌
i=5: "333" → ✅ compare with "777" → keep "777"
i=6: "333" → ✅ keep "777"
i=7: "339" → ❌

Output: "777"

**Example 2**

num = "2300019"

i=0: "230" → ❌
i=1: "300" → ❌
i=2: "000" → ✅ best = "000"
i=3: "001" → ❌
i=4: "019" → ❌

Output: "000"

**Example 3**

num = "42352338"

No substring of length 3 has all same digits → return ""

---

**Complexity Analysis**

- **Time Complexity**: `O(n)` — We check each substring of length 3 once.
- **Space Complexity**: `O(1)` — We store only the best substring found.

---

**Method 2: Pre-Sorted Direct Match**

**Idea**

Instead of scanning the string character-by-character, we can take advantage of the fact that:
- There are **only 10 possible good integers** of length 3.
- They can be pre-sorted from largest to smallest:
  `"999", "888", "777", ..., "000"`.
- If we check in descending order, the **first one found** will be the largest good integer.

---

**Approach**

1. Create a fixed array of all possible 3-digit repeated numbers, sorted from largest to smallest.
2. Iterate through this array:
   - Use `String.contains()` to check if the given string contains this pattern.
   - If found, return it immediately (since it's the largest possible match).
3. If none match, return an empty string.

---

**Example Walkthrough**

**Example: `num = "6777133339"`**

- `"999"` → ❌
- `"888"` → ❌
- `"777"` → ✅ → Return `"777"` immediately.

---

**Complexity Analysis**

- **Time Complexity**:
  At most 10 checks. Each `contains` is O(n), so `O(10 * n)` → O(n) in total.
- **Space Complexity**:
  O(1) — Only a fixed-size array is used.

---

_Explanation source: [original post](https://leetcode.com/problems/largest-3-same-digit-number-in-string/solutions/7077567/)_

```python
class Solution2264_Largest3SameDigitNumberInString_Approach3:
    def largestGoodInteger(self, num: str) -> str:
        best = ""
        for i in range(len(num) - 2):
            if num[i] == num[i+1] == num[i+2]:
                best = max(best, num[i:i+3])
        return best
```
