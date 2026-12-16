[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #67 — Add Binary (Python)

## 📖 Problem Statement

Given two binary strings `a` and `b`, return _their sum as a binary string_.

**Example 1:**
    
    
    **Input:** a = "11", b = "1"
    **Output:** "100"
    

**Example 2:**
    
    
    **Input:** a = "1010", b = "1011"
    **Output:** "10101"
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^4`
  * `a` and `b` consist only of `'0'` or `'1'` characters.
  * Each string does not contain leading zeros except for the zero itself.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0067_AddBinary_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0067_add_binary/Solution0067_AddBinary_Approach1_test.py) · [`Solution0067_AddBinary_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0067_add_binary/Solution0067_AddBinary_Approach2_test.py)

### 🐍 Python 1: 【Video】Iterate from the end — [`Solution0067_AddBinary_Approach1.py`](./Solution0067_AddBinary_Approach1.py)

#### 📝 Explanation

**Intuition**

Iterate from the end

**Solution Video Link**

**[⭐️ 67. Add Binary video is available from here](https://youtu.be/OtZSR_Ab-tQ)**

Thank you for your support!

---

**Approach**

In this case,

From above example, we have two points.

---

⭐️ Points

1. It's easy to iterate through from the end, so that we can calculate one places, tens place...
2. We have carry when we reach `2`.

---

Let's see one by one.

First of all, ones place is `2`. In that case, we should put `0` at ones place and keep `1` as a carry.

**How can we put `0`?**

My strategy is to devide by `2` and use remainder. If we want to put `1`, it will also work.

After that, we want to calculate the carry. In this case, we devide by `2` but it's not remainder.

Looks good!

we keep the result with array.

Next

Next

All we have to do is just reverse them, connect them and convert them to string.

---

---

**Complexity**

This is based on Python. Other language might be different.

- Time complexity: $$O(max(a, b))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(max(a, b))$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

---

**Step 1: Initialize Variables**

- **Purpose**:
  - `carry`: To keep track of the carry during the binary addition (starts at 0).
  - `res`: A list to store the result of the binary addition (as characters) in reverse order.
  - `idxA` and `idxB`: Pointers to the last index of strings `a` and `b`, respectively.

---

**Step 2: Loop Through the Strings**

- **Purpose**:
  - Continue iterating as long as:
    - There are unprocessed digits in `a` (`idxA >= 0`).
    - There are unprocessed digits in `b` (`idxB >= 0`).
    - There is a carry to process (`carry == 1`).

---

**Step 3: Process the Current Digit of `a`**

- **Purpose**:
  - If there are remaining digits in `a` (when `idxA >= 0`):
    - Add the value of the current digit of `a` to `carry`.
    - Move the pointer `idxA` to the next digit (leftward).

---

**Step 4: Process the Current Digit of `b`**

- **Purpose**:
  - If there are remaining digits in `b` (when `idxB >= 0`):
    - Add the value of the current digit of `b` to `carry`.
    - Move the pointer `idxB` to the next digit (leftward).

---

**Step 5: Compute the Current Binary Digit and Update the Carry**

- **Purpose**:
  - Append the least significant bit of the sum (`carry % 2`) to the result list `res`.
  - Update `carry` to the quotient when dividing by 2 (`carry // 2`), which will be used in the next iteration.

---

**Step 6: Reverse and Join the Result**

- **Purpose**:
  - `res` contains the binary result in reverse order (from least significant bit to most significant bit).
  - Reverse the list using slicing (`res[::-1]`) and join the characters into a string using `"".join()`.

---

**Bonus**

We can write a solution code like this.

---

**⭐️ Subscribe URL**

---

**[⭐️ 66. Plus One video is available from here](https://youtu.be/9Ea9RH7Dm-g)**

_Explanation source: [original post](https://leetcode.com/problems/add-binary/solutions/6072669/)_

```python
class Solution0067_AddBinary_Approach1:
    def addBinary(self, a: str, b: str) -> str:
        carry = 0
        res = []

        idxA, idxB = len(a) - 1, len(b) - 1

        while idxA >= 0 or idxB >= 0 or carry == 1:
            if idxA >= 0:
                carry += int(a[idxA])
                idxA -= 1            
            if idxB >= 0:
                carry += int(b[idxB])
                idxB -= 1            

            res.append(str(carry % 2))
            carry = carry // 2

        return "".join(res[::-1])
```

### 🐍 Python 2: NeetCode Python — [`Solution0067_AddBinary_Approach2.py`](./Solution0067_AddBinary_Approach2.py)

```python
class Solution0067_AddBinary_Approach2:
    def addBinary(self, a: str, b: str) -> str:
        res = ""
        carry = 0

        a, b = a[::-1], b[::-1]
        for i in range(max(len(a), len(b))):
            bitA = ord(a[i]) - ord('0') if i < len(a) else 0
            bitB = ord(b[i]) - ord('0') if i < len(b) else 0

            total = bitA + bitB + carry
            char = str(total % 2)
            res = char + res
            carry = total // 2

        if carry:
            res = "1" + res

        return res
```
