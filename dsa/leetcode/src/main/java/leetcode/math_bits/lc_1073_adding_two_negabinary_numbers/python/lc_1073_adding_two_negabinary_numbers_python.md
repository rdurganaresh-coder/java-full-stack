[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1073 — Adding Two Negabinary Numbers (Python)

## 📖 Problem Statement

Given two numbers `arr1` and `arr2` in base **-2** , return the result of adding them together.

Each number is given in _array format_ : as an array of 0s and 1s, from most significant bit to least significant bit. For example, `arr = [1,1,0,1]` represents the number `(-2)^3 + (-2)^2 + (-2)^0 = -3`. A number `arr` in _array, format_ is also guaranteed to have no leading zeros: either `arr == [0]` or `arr[0] == 1`.

Return the result of adding `arr1` and `arr2` in the same format: as an array of 0s and 1s with no leading zeros.

**Example 1:**
    
    
    **Input:** arr1 = [1,1,1,1,1], arr2 = [1,0,1]
    **Output:** [1,0,0,0,0]
    **Explanation:** arr1 represents 11, arr2 represents 5, the output represents 16.
    

**Example 2:**
    
    
    **Input:** arr1 = [0], arr2 = [0]
    **Output:** [0]
    

**Example 3:**
    
    
    **Input:** arr1 = [0], arr2 = [1]
    **Output:** [1]
    

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 1000`
  * `arr1[i]` and `arr2[i]` are `0` or `1`
  * `arr1` and `arr2` have no leading zeros

---

## 🐍 Python Solutions

**Python tests:** [`Solution1073_AddingTwoNegabinaryNumbers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1073_adding_two_negabinary_numbers/Solution1073_AddingTwoNegabinaryNumbers_Approach1_test.py) · [`Solution1073_AddingTwoNegabinaryNumbers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1073_adding_two_negabinary_numbers/Solution1073_AddingTwoNegabinaryNumbers_Approach2_test.py) · [`Solution1073_AddingTwoNegabinaryNumbers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1073_adding_two_negabinary_numbers/Solution1073_AddingTwoNegabinaryNumbers_Approach3_test.py)

### 🐍 Python 1: python3 — [`Solution1073_AddingTwoNegabinaryNumbers_Approach1.py`](./Solution1073_AddingTwoNegabinaryNumbers_Approach1.py)

```python
class Solution1073_AddingTwoNegabinaryNumbers_Approach1:
    def addNegabinary(self, arr1: List[int], arr2: List[int]) -> List[int]:
        ans = list()
        m, n = len(arr1), len(arr2)
        i, j = m-1, n-1
        def add(a, b):                                         # A helper function to add -2 based numbers
            if a == 1 and b == 1:
                cur, carry = 0, -1
            elif (a == -1 and b == 0) or (a == 0 and b == -1):    
                cur = carry = 1
            else:    
                cur, carry = a+b, 0
            return cur, carry                                  # Return current value and carry
        carry = 0
        while i >= 0 or j >= 0:                                # Two pointers from right side
            cur, carry_1, carry_2 = carry, 0, 0
            if i >= 0:
                cur, carry_1 = add(cur, arr1[i])
            if j >= 0:    
                cur, carry_2 = add(cur, arr2[j])
            carry = carry_1 + carry_2
            ans.append(cur)
            i, j = i-1, j-1
        ans = [1,1] + ans[::-1] if carry == -1 else ans[::-1]  # Add [1, 1] if there is a carry -1 leftover
        for i, v in enumerate(ans):                            # Remove leading zero and return
            if v == 1:
                return ans[i:]
        else:
            return [0]
```

### 🐍 Python 2: Explain carrying — [`Solution1073_AddingTwoNegabinaryNumbers_Approach2.py`](./Solution1073_AddingTwoNegabinaryNumbers_Approach2.py)

#### 📝 Explanation

**Approach**

Everything should be the same as adding in positive base execpt how we carry leftover to the next power.

Below is how to derive it. Note that only 0 and 1 are allowed to stay in the position. The possible sums need to think about carrying are `-1, 2, 3`

_Explanation source: [original post](https://leetcode.com/problems/adding-two-negabinary-numbers/solutions/8385927/)_

```python
class Solution1073_AddingTwoNegabinaryNumbers_Approach2:
    def addNegabinary(self, arr1: List[int], arr2: List[int]) -> List[int]:

        L1, L2 = len(arr1), len(arr2)

        if L1 < L2:
            return self.addNegabinary(arr2, arr1)

        carry = 0
        idx1, idx2 = L1 - 1, L2 - 1
        for d in range(L2):
            cur = arr1[idx1 - d] + arr2[idx2 - d] + carry
            if cur == -1:
                arr1[idx1 - d] = 1
                carry = 1
            elif 0 <= cur <= 1:
                arr1[idx1 - d] = cur
                carry = 0
            elif cur == 2:
                arr1[idx1 - d] = 0
                carry = -1
            else:
                arr1[idx1 - d] = 1
                carry = -1

        for d in range(L2, L1):
            cur = arr1[idx1 - d] + carry
            if cur == -1:
                arr1[idx1 - d] = 1
                carry = 1
            elif 0 <= cur <= 1:
                arr1[idx1 - d] = cur
                carry = 0
            elif cur == 2:
                arr1[idx1 - d] = 0
                carry = -1
            else:
                arr[idx1 - d] = 1
                carry = -1

        if carry != 0:
            left = [1, 1] if carry == -1 else [1]
            arr1 = left + arr1

        if arr1[0] == 0:
            i = 0
            while i + 1 < len(arr1) and arr1[i] == 0:
                i += 1
            if i == len(arr1):
                return [0]
            else:
                return arr1[i:]

        return arr1
```

### 🐍 Python 3: Linear Scan + Backtracking — [`Solution1073_AddingTwoNegabinaryNumbers_Approach3.py`](./Solution1073_AddingTwoNegabinaryNumbers_Approach3.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/adding-two-negabinary-numbers/solutions/8391351/)_

```python
class Solution1073_AddingTwoNegabinaryNumbers_Approach3:
    def recursion(self, i: int) -> None:
        res = self.res

        if res[i] >= 2:
            res[i] -= 2
            if i + 1 < len(res) and res[i + 1] == 1:
                res[i + 1] = 0
                return
            for j in range(i + 2, i, -1):
                while len(res) <= j: res.append(0)
                res[j] += 1
                self.recursion(j)

    def addNegabinary(self, arr1: List[int], arr2: List[int]) -> List[int]:
        arr1 = list(arr1)
        arr2 = list(arr2)
        if len(arr2) > len(arr1):
            arr1, arr2 = arr2, arr1

        arr1 = arr1[::-1]
        arr2 = arr2[::-1]
        while len(arr1) > len(arr2):
            arr2.append(0)

        res = []
        self.res = res
        for i in range(len(arr1)):
            if i == len(res): res.append(0)
            v1 = arr1[i]
            v2 = arr2[i]
            res[i] += v1 + v2
            self.recursion(i)

        while len(res) > 1 and res[-1] == 0:
            res.pop() 

        return res[::-1]
```
