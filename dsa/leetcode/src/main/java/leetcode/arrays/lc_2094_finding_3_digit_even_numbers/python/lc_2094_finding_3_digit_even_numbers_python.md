[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2094 — Finding 3-Digit Even Numbers (Python)

## 📖 Problem Statement

You are given an integer array `digits`, where each element is a digit. The array may contain duplicates.

You need to find **all** the **unique** integers that follow the given requirements:

  * The integer consists of the **concatenation** of **three** elements from `digits` in **any** arbitrary order.
  * The integer does not have **leading zeros**.
  * The integer is **even**.



For example, if the given `digits` were `[1, 2, 3]`, integers `132` and `312` follow the requirements.

Return _a**sorted** array of the unique integers._

**Example 1:**
    
    
    **Input:** digits = [2,1,3,0]
    **Output:** [102,120,130,132,210,230,302,310,312,320]
    **Explanation:** All the possible integers that follow the requirements are in the output array. 
    Notice that there are no **odd** integers or integers with **leading zeros**.
    

**Example 2:**
    
    
    **Input:** digits = [2,2,8,8,2]
    **Output:** [222,228,282,288,822,828,882]
    **Explanation:** The same digit can be used as many times as it appears in digits. 
    In this example, the digit 8 is used twice each time in 288, 828, and 882. 
    

**Example 3:**
    
    
    **Input:** digits = [3,7,5]
    **Output:** []
    **Explanation:** No **even** integers can be formed using the given digits.
    

**Constraints:**

  * `3 <= digits.length <= 100`
  * `0 <= digits[i] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2094_Finding3DigitEvenNumbers_Approach1_test.py`](../../../../../../test/python/arrays/lc_2094_finding_3_digit_even_numbers/Solution2094_Finding3DigitEvenNumbers_Approach1_test.py) · [`Solution2094_Finding3DigitEvenNumbers_Approach2_test.py`](../../../../../../test/python/arrays/lc_2094_finding_3_digit_even_numbers/Solution2094_Finding3DigitEvenNumbers_Approach2_test.py) · [`Solution2094_Finding3DigitEvenNumbers_Approach3_test.py`](../../../../../../test/python/arrays/lc_2094_finding_3_digit_even_numbers/Solution2094_Finding3DigitEvenNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2094_Finding3DigitEvenNumbers_Approach1.py`](./Solution2094_Finding3DigitEvenNumbers_Approach1.py)

```python
class Solution2094_Finding3DigitEvenNumbers_Approach1:
    def findEvenNumbers(self, digits: List[int]) -> List[int]:
        nums = set()  # Target even set
        n = len(digits)
        # Traverse the indices of three digits
        for i in range(n):
            for j in range(n):
                for k in range(n):
                    # Determine whether it meets the condition of the target even number
                    if i == j or j == k or i == k:
                        continue
                    num = digits[i] * 100 + digits[j] * 10 + digits[k]
                    if num >= 100 and num % 2 == 0:
                        nums.add(num)
        # Converted to an array sorted in ascending order
        res = sorted(list(nums))
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2094_Finding3DigitEvenNumbers_Approach2.py`](./Solution2094_Finding3DigitEvenNumbers_Approach2.py)

```python
class Solution2094_Finding3DigitEvenNumbers_Approach2:
    def findEvenNumbers(self, digits: List[int]) -> List[int]:
        res = []  # Target even number array
        freq = Counter(
            digits
        )  # The frequency of each number in the integer array
        # Enumerate all three-digit even numbers, maintain the frequency of each digit in the integer, and compare and judge whether it is the target even number
        for i in range(100, 1000, 2):
            freq1 = Counter([int(d) for d in str(i)])
            if all(freq[d] >= freq1[d] for d in freq1.keys()):
                res.append(i)
        return res
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2094_Finding3DigitEvenNumbers_Approach3.py`](./Solution2094_Finding3DigitEvenNumbers_Approach3.py)

#### 📝 Explanation

---
----

---

**🔍 Intuition**

We are given a list of digits (0–9), and we want to find all **unique three-digit even numbers** that can be formed using **exactly 3 digits** from the list. Each digit can only be used as many times as it appears.

Since even numbers end in 0, 2, 4, 6, or 8, we can **brute force** all even numbers from 100 to 998 and check if we can build them from the digits provided.

---

**🧠 Approach**

1. Count the frequency of each digit from the input list.
2. Loop through all 3-digit even numbers from 100 to 998.
3. For each number:

   * Split it into its digits.
   * Check if it can be built using the given digits (by comparing frequencies).
   * If yes, add it to the result list.
4. Return the list of all such numbers.

---

**📊 Complexity**

* **Time Complexity**: $O(900 \cdot d) = O(900)$
  (We check at most 900 numbers, and digit frequency comparison is constant since max 10 digits)
* **Space Complexity**: $O(1)$
  (Fixed-size frequency maps, output list of at most 900 numbers)

---
 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/finding-3-digit-even-numbers/solutions/6736359/)_

```python
class Solution2094_Finding3DigitEvenNumbers_Approach3:
    def findEvenNumbers(self, digits):
        from collections import Counter
        freq = Counter(digits)
        res = []
        for num in range(100, 1000, 2):
            parts = [num // 100, (num // 10) % 10, num % 10]
            count = Counter(parts)
            if all(freq[d] >= count[d] for d in count):
                res.append(num)
        return res
```
