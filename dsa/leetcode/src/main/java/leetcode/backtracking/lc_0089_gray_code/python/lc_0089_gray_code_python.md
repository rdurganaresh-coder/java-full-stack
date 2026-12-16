[← Back to Backtracking](../../README.md)

# 🧩 #89 — Gray Code (Python)

## 📖 Problem Statement

An **n-bit gray code sequence** is a sequence of `2^n` integers where:

  * Every integer is in the **inclusive** range `[0, 2^n - 1]`,
  * The first integer is `0`,
  * An integer appears **no more than once** in the sequence,
  * The binary representation of every pair of **adjacent** integers differs by **exactly one bit** , and
  * The binary representation of the **first** and **last** integers differs by **exactly one bit**.



Given an integer `n`, return _any valid**n-bit gray code sequence**_.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** [0,1,3,2]
    **Explanation:**
    The binary representation of [0,1,3,2] is [00,01,11,10].
    - 0 _0_ and 0 _1_ differ by one bit
    - _0_ 1 and _1_ 1 differ by one bit
    - 1 _1_ and 1 _0_ differ by one bit
    - _1_ 0 and _0_ 0 differ by one bit
    [0,2,3,1] is also a valid gray code sequence, whose binary representation is [00,10,11,01].
    - _0_ 0 and _1_ 0 differ by one bit
    - 1 _0_ and 1 _1_ differ by one bit
    - _1_ 1 and _0_ 1 differ by one bit
    - 0 _1_ and 0 _0_ differ by one bit
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [0,1]
    

**Constraints:**

  * `1 <= n <= 16`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0089_GrayCode_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0089_gray_code/Solution0089_GrayCode_Approach1_test.py) · [`Solution0089_GrayCode_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0089_gray_code/Solution0089_GrayCode_Approach2_test.py)

### 🐍 Python 1: 🔥Simplest Logic Ever|🧠Crazy Explanation |⚡Defeats 100% Solutions[0ms] — [`Solution0089_GrayCode_Approach1.py`](./Solution0089_GrayCode_Approach1.py)

#### 📝 Explanation

**✅ Intuition**

**Gray Code** is a binary numeral system where **two successive values differ in only one bit**. This property is crucial in hardware design and encoding schemes to avoid transitional errors — especially in systems sensitive to signal changes.

Instead of brute-forcing combinations, we can directly generate the Gray code using a simple and elegant formula:

>> Gray(i)=i ⊕ (i/2)

where `i` is the integer value or an integer number

*or in code:*

This formula works because:

- The **most significant bit** (MSB) of the Gray code is the same as the MSB of the binary number.
- Every subsequent bit in the Gray code is computed by XOR'ing the current bit and the previous bit in the binary representation.
 (You might study this in any electronics related subject in your graduation or highh school.)

For example, converting binary `100110` to Gray code:
- Keep the first bit: `1`
- Then XOR each bit with the one before it:
  - `0 ⊕ 1 = 1`
  - `0 ⊕ 0 = 0`
  - `1 ⊕ 0 = 1`
  - `1 ⊕ 1 = 0`
  - `0 ⊕ 1 = 1`
- Final Gray code: `110101`

**-> Boom...Magic!!!**

The code `i ^ (i >> 1)` performs exactly this logic **in one step** using bitwise operations.
-

.

- Or we can just remeber that the formula to convert any number `i`(integer) to it's gray code equivalent is:

**Binary and Gray-Code Equivalnets**

**Example Dry-Run for your satisfaction**

---

**✅ Approach**

1. There are \(2^n\) values in the n-bit Gray code sequence.
2. For each number `i` from `0` to `2^n - 1`, calculate the corresponding Gray code using:

3. Collect all Gray codes into a datatype and return it.

---

**✅ Complexity**

- **Time complexity:**  O(2^n)

  We generate (2^n) Gray code values.

- **Space complexity:**  O(2^n)

  We store all results in a list/vector.

---

**✅ Code**

---

**💡 **Pro Tip (You'll find nowhere Else)**

 If you ever need to convert a Gray code *back to binary*, you can do it iteratively by XOR'ing all higher bits:

---

**📈 If you found this solution helpful, please UPVOTE!!**

**💡 If you found this solution helpful, please UPVOTE!!**

**✅ If you found this solution helpful, please UPVOTE!!**

_Explanation source: [original post](https://leetcode.com/problems/gray-code/solutions/6805603/)_

```python
class Solution0089_GrayCode_Approach1:
    def grayCode(self, n: int) -> List[int]:
        size = 1 << n  # 2^n
        return [i ^ (i >> 1) for i in range(size)]
```

### 🐍 Python 2: Top 100% solution — [`Solution0089_GrayCode_Approach2.py`](./Solution0089_GrayCode_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
By using xor gate we can calculate n'th gray number, \
and then we are able to save it in return array.

**Complexity**

- Time complexity:
O(2^n)

- Space complexity:
O(2^n)

_Explanation source: [original post](https://leetcode.com/problems/gray-code/solutions/7109318/)_

```python
class Solution0089_GrayCode_Approach2:
    def grayCode(self, n: int) -> List[int]:
        #calculating how many elements we will have
        iters = 1 << n 
        ret = [0]*iters

        for y in range(iters):
            #easiest way to convert binary to gray
            ret[y] = y ^ (y>>1)

        return ret
```
