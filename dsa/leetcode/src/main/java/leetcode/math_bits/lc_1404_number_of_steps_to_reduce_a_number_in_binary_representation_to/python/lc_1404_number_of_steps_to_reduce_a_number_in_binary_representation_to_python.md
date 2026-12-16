[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1404 — Number of Steps to Reduce a Number in Binary Representation to One (Python)

## 📖 Problem Statement

Given the binary representation of an integer as a string `s`, return _the number of steps to reduce it to_`1` _under the following rules_ :

  * If the current number is even, you have to divide it by `2`.

  * If the current number is odd, you have to add `1` to it.




It is guaranteed that you can always reach one for all test cases.

**Example 1:**
    
    
    **Input:** s = "1101"
    **Output:** 6
    **Explanation:** "1101" corressponds to number 13 in their decimal representation.
    Step 1) 13 is odd, add 1 and obtain 14. 
    Step 2) 14 is even, divide by 2 and obtain 7.
    Step 3) 7 is odd, add 1 and obtain 8.
    Step 4) 8 is even, divide by 2 and obtain 4.  
    Step 5) 4 is even, divide by 2 and obtain 2. 
    Step 6) 2 is even, divide by 2 and obtain 1.  
    

**Example 2:**
    
    
    **Input:** s = "10"
    **Output:** 1
    **Explanation:** "10" corresponds to number 2 in their decimal representation.
    Step 1) 2 is even, divide by 2 and obtain 1.  
    

**Example 3:**
    
    
    **Input:** s = "1"
    **Output:** 0
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of characters '0' or '1'
  * `s[0] == '1'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1404_number_of_steps_to_reduce_a_number_in_binary_representation_to/Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach1_test.py) · [`Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1404_number_of_steps_to_reduce_a_number_in_binary_representation_to/Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2_test.py) · [`Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1404_number_of_steps_to_reduce_a_number_in_binary_representation_to/Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach1.py`](./Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach1.py)

```python
class Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach1:
    def divide_by_two(self, s):
        s.pop()

    def add_one(self, s):
        i = len(s) - 1

        # Iterating while the character is 1 and changing to 0
        while i >= 0 and s[i] != "0":
            s[i] = "0"
            i -= 1

        if i < 0:
            s.insert(0, "1")
        else:
            s[i] = "1"

    def numSteps(self, s: str) -> int:
        s = list(s)
        operations = 0

        while len(s) > 1:
            N = len(s)

            if s[N - 1] == "0":
                self.divide_by_two(s)
            else:
                self.add_one(s)

            operations += 1

        return operations
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2.py`](./Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2.py)

```python
class Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2:
    def numSteps(self, s: str) -> int:
        N = len(s)

        operations = 0
        carry = 0
        for i in range(N - 1, 0, -1):
            digit = int(s[i]) + carry
            if digit % 2 == 1:
                operations += 2
                carry = 1
            else:
                operations += 1

        return operations + carry
```

### 🐍 Python 3: 🔥 Naruto Beats 100% | See It In Action Video 🔥 — [`Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach3.py`](./Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach3.py)

#### 📝 Explanation

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1404-reduce-binary-to-one) 🔥🔗**

> [potd/1404-reduce-binary-to-one](https://code-crusaders-leetcode.vercel.app/potd/1404-reduce-binary-to-one) 🔗👆

**Problem**

You are given a binary string `s`.

Rules:

* If the number is even → divide by 2
* If the number is odd → add 1

Repeat until the number becomes `"1"`.

Return the number of steps.

Constraints:

* `1 <= s.length <= 500`
* `s` contains only `'0'` and `'1'`
* `s[0] == '1'`

---

**Key Observations**

1. In binary:

   * Even numbers end with `0`
   * Odd numbers end with `1`

Example:

2. Dividing by 2 in binary = removing the last bit.

Example:

3. Adding 1 can cause carry.

Example:

> “So the real problem is managing carry properly.”

> Shikamaru:
“Yes. Once carry starts, it spreads.”

> Naruto:
“Like losing control of Kurama early on.
One slip… and the power spreads everywhere.”

>👉 Reference: Early Naruto losing control in fights.
👉 Meaning: Carry spreads if not contained.

---

**Approach 1 — Convert to Integer (Simple Simulation)**

**Idea**

1. Convert binary string to integer.
2. While number != 1:

   * If even → divide by 2
   * If odd → add 1
3. Count steps.

**Complexity**

Time Complexity: O(n)
Space Complexity: O(1)

⚠️ Not ideal for very large binary strings due to integer limits.

---

**Approach 2 — Pure Binary Simulation (Optimal)**

**Idea**

Instead of converting, simulate binary operations from right to left.

Maintain:

For each bit (from right to left, skipping index 0):

If:

* `bit == 1` → odd → 2 steps (add + divide), carry = 1
* `bit == 0 or 2` → even → 1 step (divide)

At the end, return `steps + carry`.

**Walkthrough Example**

Input:

Initial:

| Position | Original Bit | Carry Before | Bit + Carry | Odd/Even | Steps Added | Carry After | Total Steps |
| -------- | ------------ | ------------ | ----------- | -------- | ----------- | ----------- | ----------- |
| 3        | 1            | 0            | 1           | Odd      | +2          | 1           | 2           |
| 2        | 0            | 1            | 1           | Odd      | +2          | 1           | 4           |
| 1        | 1            | 1            | 2           | Even     | +1          | 1           | 5           |
| 0        | 1            | 1            | 2           | Even     | +1          | 1           | 6           |

Final answer:

>You:
“So we simulate what would happen instead of modifying the string.”

> Shikamaru:
“Yes. We predict operations using carry.”
"Think through every step before acting.”

> Naruto:
“Like when you fought Hidan.
You didn’t rush. You calculated the entire trap first.”

>👉 Reference: Shikamaru planning the forest trap for Hidan.
👉 Meaning: We predict operations instead of brute forcing changes.

**Complexity (Approach 2)**

Let n = length of string.

Time Complexity: O(n)
Space Complexity: O(1)

---

**Recap**

* Work from right to left.
* Track carry.
* Odd → 2 steps.
* Even → 1 step.
* Add final carry.

>You:
“So it’s just binary math simulation.”

>Shikamaru:
“Exactly. Controlled, step-by-step.”

> Naruto:
“Like chakra control training.
If you waste even a little, the whole technique fails.”

> 👉 Reference: Tree climbing / water walking training.
👉 Meaning: Precision matters. Small mistakes compound.

---

**Please UPVOTE If It Helped 👍**

_Explanation source: [original post](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/solutions/7609580/)_

```python
class Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach3:
    def numSteps(self, s: str) -> int:
        num = int(s, 2)
        steps = 0

        while num != 1:
            if num % 2 == 0:
                num //= 2
            else:
                num += 1
            steps += 1

        return steps
```
