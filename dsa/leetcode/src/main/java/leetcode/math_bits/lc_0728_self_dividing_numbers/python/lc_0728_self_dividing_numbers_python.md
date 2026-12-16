[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #728 — Self Dividing Numbers (Python)

## 📖 Problem Statement

A **self-dividing number** is a number that is divisible by every digit it contains.

  * For example, `128` is **a self-dividing number** because `128 % 1 == 0`, `128 % 2 == 0`, and `128 % 8 == 0`.



A **self-dividing number** is not allowed to contain the digit zero.

Given two integers `left` and `right`, return _a list of all the**self-dividing numbers** in the range_ `[left, right]` (both **inclusive**).

**Example 1:**
    
    
    **Input:** left = 1, right = 22
    **Output:** [1,2,3,4,5,6,7,8,9,11,12,15,22]
    

**Example 2:**
    
    
    **Input:** left = 47, right = 85
    **Output:** [48,55,66,77]
    

**Constraints:**

  * `1 <= left <= right <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0728_SelfDividingNumbers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0728_self_dividing_numbers/Solution0728_SelfDividingNumbers_Approach1_test.py) · [`Solution0728_SelfDividingNumbers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0728_self_dividing_numbers/Solution0728_SelfDividingNumbers_Approach2_test.py) · [`Solution0728_SelfDividingNumbers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0728_self_dividing_numbers/Solution0728_SelfDividingNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0728_SelfDividingNumbers_Approach1.py`](./Solution0728_SelfDividingNumbers_Approach1.py)

```python
class Solution0728_SelfDividingNumbers_Approach1:
    def selfDividingNumbers(self, left: int, right: int) -> List[int]:
        # Helper function to check if a number is self-dividing
        def self_dividing(n: int) -> bool:
            for d in str(n):
                if d == "0" or n % int(d) > 0:
                    return False
            return True

        """
        def self_dividing(n: int) -> bool:
            x = n
            while x > 0:
                d = x % 10
                if d == 0 or (n % d) > 0:
                    return False
                x //= 10
            return True
        """

        # List to store self-dividing numbers
        ans = []

        # Iterate over the range and find self-dividing numbers
        for n in range(left, right + 1):
            if self_dividing(n):
                ans.append(n)

        # Alternatively: return list(filter(self_dividing, range(left, right + 1)))
        return ans
```

### 🐍 Python 2: Best Optimal Solution | Full Explanation | Java | C++ | Python | JS — [`Solution0728_SelfDividingNumbers_Approach2.py`](./Solution0728_SelfDividingNumbers_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

A **Self Dividing Number** is a number that satisfies two conditions:

1️⃣ Every digit of the number **divides the number itself**.
2️⃣ The number **does not contain the digit `0`**.

Example:

Digits:

Check divisibility:

Since all digits divide the number, **128 is a Self Dividing Number**.

---

Example of an invalid case:

Digits:

This is invalid because **division by 0 is not allowed**.

---

**⚙️ Approach**

We check every number from `left` to `right`.

For each number:

1️⃣ Extract digits one by one using:

2️⃣ Check two conditions:

OR

If any condition fails → the number is **not self-dividing**.

3️⃣ If all digits divide the number, we add it to the result list.

---

**Example Walkthrough**

Check numbers:

Result:

---

**⏱️ Complexity Analysis**

**Time Complexity:**

Where:

- `n` = numbers between `left` and `right`
- `d` = number of digits

For each number we check all its digits.

---

**Space Complexity:**

Only the result list is used.

---

**💻 Code**

---

**✅ Key Idea**

A **Self Dividing Number** must satisfy:

for every digit, and it **must not contain 0**.

We simply **extract each digit and check this condition**.

---

_Explanation source: [original post](https://leetcode.com/problems/self-dividing-numbers/solutions/7643380/)_

```python
class Solution0728_SelfDividingNumbers_Approach2:
    def selfDividingNumbers(self, left, right):

        result = []

        for num in range(left, right + 1):
            if self.isDivisible(num):
                result.append(num)

        return result


    def isDivisible(self, num):

        temp = num

        while temp > 0:

            rem = temp % 10

            if rem == 0 or num % rem != 0:
                return False

            temp //= 10

        return True
```

### 🐍 Python 3: ✅Simple Iterative Solution | Java & Python | Clean & Easy to Understand | C++, Java, Python — [`Solution0728_SelfDividingNumbers_Approach3.py`](./Solution0728_SelfDividingNumbers_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- A number can be called self-dividing if it doesn’t contain 0 as a digit and each digit divides the number completely (i.e., number % digit == 0).
- So we iterate through each number and check if it meets the criteria.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Loop from left to right.

- For each number:

    - Store a copy of the number.

    - Loop through each digit.

        - If the digit is 0 or number % digit != 0, mark it invalid.

- If it passes the checks, add it to the result list.
**Complexity**

- Time complexity : **O(n * d)**,
    - where n = right - left + 1 and
    - d is the number of digits (at most 5 for numbers <100000).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : **O(1)**
    - extra space (excluding the result list).

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/self-dividing-numbers/solutions/7041682/)_

```python
class Solution0728_SelfDividingNumbers_Approach3:
    def selfDividingNumbers(self, left: int, right: int) -> list[int]:
        ans = []
        for i in range(left, right + 1):
            n = i
            flag = True
            while n > 0:
                rem = n % 10
                if rem == 0 or i % rem != 0:
                    flag = False
                    break
                n //= 10
            if flag:
                ans.append(i)
        return ans
```
