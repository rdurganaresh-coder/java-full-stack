[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #556 — Next Greater Element III (Python)

## 📖 Problem Statement

Given a positive integer `n`, find _the smallest integer which has exactly the same digits existing in the integer_ `n` _and is greater in value than_ `n`. If no such positive integer exists, return `-1`.

**Note** that the returned integer should fit in **32-bit integer** , if there is a valid answer but it does not fit in **32-bit integer** , return `-1`.

**Example 1:**
    
    
    **Input:** n = 12
    **Output:** 21
    

**Example 2:**
    
    
    **Input:** n = 21
    **Output:** -1
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0556_NextGreaterElementIii_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0556_next_greater_element_iii/Solution0556_NextGreaterElementIii_Approach1_test.py) · [`Solution0556_NextGreaterElementIii_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0556_next_greater_element_iii/Solution0556_NextGreaterElementIii_Approach2_test.py)

### 🐍 Python 1: Elegant Python3 Solution | Outperforms 100% 🚀 — [`Solution0556_NextGreaterElementIii_Approach1.py`](./Solution0556_NextGreaterElementIii_Approach1.py)

#### 📝 Explanation

[](https://leetcode.com/problems/next-greater-element-iii/submissions/1501627445/)

**Intuition**

The task is to find the next lexicographical permutation of the digits of \( n \). The solution follows the classic algorithm for generating the next permutation.

---

**Approach**

1. **Convert \( n \) to a list of digits**:
   - This allows easy manipulation of individual digits.

2. **Find the pivot**:
   - Traverse the digits from right to left to find the first digit that is smaller than its next digit. This is the "pivot" point. If no such digit is found, the digits are in descending order, and no larger number can be formed. Return \(-1\) in this case.

3. **Find the smallest digit larger than the pivot**:
   - Traverse the digits to the right of the pivot to find the smallest digit larger than the pivot. This ensures the next permutation is the smallest possible.

4. **Swap the pivot with the identified digit**:
   - Swap these two digits to create the next greater number.

5. **Reverse the digits after the pivot**:
   - Reverse the digits to the right of the pivot to form the smallest lexicographical order for this segment.

6. **Check for 32-bit overflow**:
   - Convert the modified list of digits back to an integer and ensure it fits within the 32-bit signed integer range. If not, return \(-1\).

---

**Complexity**

- **Time Complexity**: \( O(n) \), where \( n \) is the number of digits:
  - Finding the pivot and the smallest larger digit each takes \( O(n) \).
  - Reversing the digits takes \( O(n) \).

- **Space Complexity**: \( O(n) \), for storing the digits as a list.

---

**Example Walkthrough**

**Input: \( n = 1243 \)**

1. **Convert to digits**: \([1, 2, 4, 3]\).
2. **Find the pivot**: \( 2 \) at index 1 (\( 2 < 4 \)).
3. **Find the smallest digit larger than pivot**: \( 3 \) at index 3.
4. **Swap**: \([1, 3, 4, 2]\).
5. **Reverse digits after pivot**: \([1, 3, 2, 4]\).
6. **Result**: \( 1324 \).

**Output**: \( 1324 \).

---

**Edge Cases**

1. **Descending digits** (\( n = 21 \)): Return \(-1\).
2. **Largest 32-bit integer overflow** (\( n = 1999999999 \)): Return \(-1\).
3. **Single digit** (\( n = 7 \)): Return \(-1\).

This solution is efficient and handles all edge cases gracefully.

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iii/solutions/6248449/)_

```python
class Solution0556_NextGreaterElementIii_Approach1:
    def nextGreaterElement(self, n: int) -> int:
        # Step 1: Convert number to a list of digits
        digits = list(map(int, str(n)))
        l = len(digits)

        # Step 2: Find the pivot (first decreasing element from the right)
        i = l - 2
        while i >= 0 and digits[i] >= digits[i + 1]:
            i -= 1

        # If no pivot found, no next greater number can be formed
        if i < 0:
            return -1

        # Step 3: Find the smallest digit larger than digits[i]
        j = l - 1
        while digits[j] <= digits[i]:
            j -= 1

        # Step 4: Swap digits[i] with digits[j]
        digits[i], digits[j] = digits[j], digits[i]

        # Step 5: Reverse the digits after the pivot
        digits[i + 1:] = reversed(digits[i + 1:])

        # Step 6: Convert back to integer and check for overflow
        next_n = int(''.join(map(str, digits)))
        return next_n if next_n < 2**31 else -1
```

### 🐍 Python 2: 556. Next Greater Element III — [`Solution0556_NextGreaterElementIii_Approach2.py`](./Solution0556_NextGreaterElementIii_Approach2.py)

#### 📝 Explanation

**🔢 Next Greater Element III – Full Documentation**

---

**1. Problem Statement**

Given a **positive integer `n`**, find the **smallest integer** that:

* Has **exactly the same digits** as `n`.
* Is **greater than `n`**.
* **Fits in a 32-bit signed integer**.

If no such number exists, return `-1`.

**🔸 Example 1**

**🔸 Example 2**

---

**2. Intuition**

This is a classic "next permutation" problem:

> Find the next number that is greater than the current one by rearranging its digits.

We seek the **next lexicographical permutation** of the digits in `n`.

---

**3. Key Observations**

* If digits are sorted in descending order (like 321), no greater permutation exists.
* To form the next permutation:

  1. Find a **pivot**: the first digit from the right which is **smaller** than the digit next to it.
  2. Find the **smallest digit on the right side** of the pivot that is **greater** than the pivot.
  3. Swap the pivot with this digit.
  4. Reverse the digits to the right of the pivot.

---

**4. Approach**

1. Convert the number into a list of digits.
2. Traverse from right to left to find the first decreasing digit.
3. If not found, return -1.
4. Find the smallest digit greater than this pivot on its right.
5. Swap and reverse the sublist.
6. Convert back to integer and return if within 32-bit limit.

---

**5. Edge Cases**

* Input has only one digit → return -1.
* All digits are in descending order → return -1.
* Result exceeds `2^31 - 1` → return -1.
* Duplicates exist → still valid if reordering forms a greater number.

---

**6. Complexity Analysis**

**⏱️ Time Complexity**

* **O(n)** where `n` is the number of digits.

**💾 Space Complexity**

* **O(n)** for storing digits as a list.

---

**7. Alternative Approaches**

* **Brute Force**: Generate all permutations, sort and find next → Inefficient: O(n!) time.
* **Using built-in next\_permutation (C++)**: Fast but not available in all languages.
* **Heap-based methods**: Overkill for this problem.

---

**8. Algorithm**

1. Convert number to list of digits.
2. Find the first index `i` from the end such that `digits[i] < digits[i+1]`.
3. If no such index exists, return -1.
4. Find index `j` such that `digits[j] > digits[i]`, starting from the end.
5. Swap `digits[i]` and `digits[j]`.
6. Reverse the sublist from `i+1` to the end.
7. Convert the list back to integer and check if it fits in 32-bit.

---

**9. Flowchart**

---

**10. Code Implementation**

---

**11. Test Cases**

| Input        | Output | Description                  |
| ------------ | ------ | ---------------------------- |
| `12`         | `21`   | Next permutation exists.     |
| `21`         | `-1`   | No greater permutation.      |
| `1234`       | `1243` | Smallest next permutation.   |
| `4321`       | `-1`   | Already highest permutation. |
| `1999999999` | `-1`   | Result exceeds 32-bit limit. |

---

**12. Final Thoughts**

This problem blends **math, logic, and algorithm design**. It’s a great case of:

* Understanding permutations.
* Applying optimal O(n) solution.
* Handling constraints like integer bounds.

👉 Recommended to practice similar "next permutation" problems to solidify your understanding.

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iii/solutions/6878499/)_

```python
class Solution0556_NextGreaterElementIii_Approach2:
    def nextGreaterElement(self, n: int) -> int:
        digits = list(str(n))  # Step 1: Convert to list of characters
        i = len(digits) - 2

        # Step 2: Find the first digit that is smaller than its next digit
        while i >= 0 and digits[i] >= digits[i + 1]:
            i -= 1

        # Step 3: If no such digit is found, return -1
        if i == -1:
            return -1

        # Step 4: Find the smallest digit on the right side of i that is bigger than digits[i]
        j = len(digits) - 1
        while digits[j] <= digits[i]:
            j -= 1

        # Step 5: Swap them
        digits[i], digits[j] = digits[j], digits[i]

        # Step 6: Reverse the subarray to the right of i
        digits[i + 1:] = reversed(digits[i + 1:])

        # Step 7: Convert back to integer
        result = int(''.join(digits))

        # Step 8: Check 32-bit constraint
        return result if result < (1 << 31) else -1
```
