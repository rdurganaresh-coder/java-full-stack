[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1323 — Maximum 69 Number (Python)

## 📖 Problem Statement

You are given a positive integer `num` consisting only of digits `6` and `9`.

Return _the maximum number you can get by changing**at most** one digit (_`6` _becomes_`9` _, and_`9` _becomes_`6` _)_.

**Example 1:**
    
    
    **Input:** num = 9669
    **Output:** 9969
    **Explanation:** 
    Changing the first digit results in 6669.
    Changing the second digit results in 9969.
    Changing the third digit results in 9699.
    Changing the fourth digit results in 9666.
    The maximum number is 9969.
    

**Example 2:**
    
    
    **Input:** num = 9996
    **Output:** 9999
    **Explanation:** Changing the last digit 6 to 9 results in the maximum number.
    

**Example 3:**
    
    
    **Input:** num = 9999
    **Output:** 9999
    **Explanation:** It is better not to apply any change.
    

**Constraints:**

  * `1 <= num <= 10^4`
  * `num` consists of only `6` and `9` digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1323_Maximum69Number_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1323_maximum_69_number/Solution1323_Maximum69Number_Approach1_test.py) · [`Solution1323_Maximum69Number_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1323_maximum_69_number/Solution1323_Maximum69Number_Approach2_test.py) · [`Solution1323_Maximum69Number_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1323_maximum_69_number/Solution1323_Maximum69Number_Approach3_test.py)

### 🐍 Python 1: ✅ Simple Trick💡| 100% Runtime Beat ⚡🧩🚀 | 🔍 Maximum 69 Number in O(1) 🪄 — [`Solution1323_Maximum69Number_Approach1.py`](./Solution1323_Maximum69Number_Approach1.py)

#### 📝 Explanation

**1323. Maximum 69 Number —**

**🔍 Problem Recap**

We are given a number that contains only the digits **6** and **9**.
We can **change at most one digit**:
- If it’s a **6**, we can make it **9**.
- If it’s a **9**, we can make it **6**.

Our goal is to get the **biggest possible number** after making at most one change.

---

**💡 Intuition**

The number will be largest if we change the **first 6 we see** (from left to right) into a **9**.
Why?
- Digits on the left have a higher value than digits on the right.
- Changing a leftmost digit affects the number more than changing any digit on the right.

---

**📝 Approach**

1. **Convert the number into characters** so we can look at each digit easily.
2. **Scan from left to right**:
   - If we find a '6', change it to '9'.
   - Stop immediately after the first change (since we can only change one digit).
3. Convert the characters back into a number.
4. Return that number.

---

**📌 Example**

**Input: `9669`**

- Step 1: Convert to `['9', '6', '6', '9']`
- Step 2: First digit is 9 → skip
- Step 3: Second digit is 6 → change it to 9
- Step 4: Now it’s `['9', '9', '6', '9']` → **9969**
- That’s our answer.

---

**⏱ Complexity Analysis**

- **Time Complexity:** `O(n)` — we scan the number’s digits once (where `n` is the number of digits).
- **Space Complexity:** `O(n)` — for storing the digits as a character array.
  *(If we used a math-only method, we could make space `O(1)`)*

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-69-number/solutions/7085948/)_

```python
# Python
class Solution1323_Maximum69Number_Approach1:
    def maximum69Number(self, num: int) -> int:
        return int(str(num).replace('6', '9', 1))
```

### 🐍 Python 2: Single loop no string||C++ Py3 beats 100% — [`Solution1323_Maximum69Number_Approach2.py`](./Solution1323_Maximum69Number_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use single loop with successive divsions by 10 with remainder.
No string conversion.
Both C++ & Python codes are made.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitle which explains the 3rd approach]
1. let `a=-1`
2. Proceed a loop with divsion by 10 as follows

3. If a=-1, there is no 6 in num return the original `num`; otherwise replace the digit 6 at position `a` with 9, i.e. `num+3*pow(10,a)`
4. A variant without `pow` is made.
5. Python code is done in the similar way
6. 3rd C++ is added which proceeds most sigificant digit first; the python is also done
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\log num)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++ 0ms**

**C++ variant & Py3|C++ Py3 0ms**

**3rd Approach |Py3 C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-69-number/solutions/7085969/)_

```python
class Solution1323_Maximum69Number_Approach2:
    def maximum69Number (self, num: int) -> int:
        three10=(0, 3, 30, 300, 3000)# tuple is faster than list
        a, n, d=-1, num, 0
        while n>0:
            n, r=divmod(n, 10)
            if r==6: 
                a=d
            d+=1
        return num+three10[a+1]
```

### 🐍 Python 3: 🔥 Greedy Flip for Maximum Number 🚀 | Simple & Clean (C++ & Python) — [`Solution1323_Maximum69Number_Approach3.py`](./Solution1323_Maximum69Number_Approach3.py)

#### 📝 Explanation

**💡 Problem Recap**

You are given a positive integer `num` consisting only of digits **6** and **9**.
You may change **at most one digit** (turn `6 → 9` or `9 → 6`) to maximize the number.

---

**🧠 Intuition**

* The number is maximized by flipping the **first 6 from the left** into a **9**.
* Why? Because higher place values (thousands > hundreds > tens > ones) contribute more to the final number.
* As soon as we flip, we break (no need to check further).

---

**📊 Step-by-Step Dry Run (Example: `num = 9669`)**

| Iteration | `i`  | `num // i` | `(num // i) % 10` | Action           | Current `num` |
| --------- | ---- | ---------- | ----------------- | ---------------- | ------------- |
| 1         | 1000 | 9          | 9                 | No change        | 9669          |
| 2         | 100  | 96         | 6                 | Found `6` → flip | 9969 ✅        |
| 3         | 10   | -          | -                 | (loop breaks)    | 9969          |

👉 Once we flip the **hundreds digit**, we immediately stop, because the number is already maximized.

---

**✨ C++ & 🐍 Python Solutions**

---

**📝 Why `+ 3 * i`?**

* A digit `6` at place `i` contributes `6 * i` to the number.
* Changing it to `9` contributes `9 * i`.
* The **difference** is `3 * i`.
* So instead of rewriting digits, we simply add `3 * i` to the number. ✅

---

**🔄 Alternative Approach (String Manipulation)**

Another simple method is to work with the number as a string:

* Convert `num` to a string.
* Replace the **first occurrence** of `'6'` with `'9'`.
* Convert back to integer.

**Python (String)**

This is more concise, but the arithmetic approach avoids string conversion and feels more "mathematical".

---

**✅ Complexity Analysis**

* **Time:** `O(d)` where `d` = number of digits (≤ 4). → practically constant.
* **Space:** `O(1)` in arithmetic approach, `O(d)` in string approach.

---

**🙌 Final Note**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-69-number/solutions/7086444/)_

```python
class Solution1323_Maximum69Number_Approach3:
    def maximum69Number(self, num: int) -> int:
        i = 1000
        while i > 0:
            if (num // i) % 10 == 6:
                num += 3 * i  # flip 6 → 9
                break
            i //= 10
        return num
```
