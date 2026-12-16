[← Back to Strings](../../README.md)

# 🧩 #3228 — Maximum Number of Operations to Move Ones to the End (Python)

## 📖 Problem Statement

You are given a binary string `s`.

You can perform the following operation on the string **any** number of times:

  * Choose **any** index `i` from the string where `i + 1 < s.length` such that `s[i] == '1'` and `s[i + 1] == '0'`.
  * Move the character `s[i]` to the **right** until it reaches the end of the string or another `'1'`. For example, for `s = "010010"`, if we choose `i = 1`, the resulting string will be `s = "0** _001_** 10"`.



Return the **maximum** number of operations that you can perform.

**Example 1:**

**Input:** s = "1001101"

**Output:** 4

**Explanation:**

We can perform the following operations:

  * Choose index `i = 0`. The resulting string is `s = "_**001**_ 1101"`.
  * Choose index `i = 4`. The resulting string is `s = "0011 _**01**_ 1"`.
  * Choose index `i = 3`. The resulting string is `s = "001** _01_** 11"`.
  * Choose index `i = 2`. The resulting string is `s = "00** _01_** 111"`.



**Example 2:**

**Input:** s = "00111"

**Output:** 0

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1_test.py`](../../../../../../test/python/strings/lc_3228_maximum_number_of_operations_to_move_ones_to_the_end/Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1_test.py) · [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2_test.py`](../../../../../../test/python/strings/lc_3228_maximum_number_of_operations_to_move_ones_to_the_end/Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2_test.py) · [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3_test.py`](../../../../../../test/python/strings/lc_3228_maximum_number_of_operations_to_move_ones_to_the_end/Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1.py`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1.py)

```python
class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1:
    def maxOperations(self, s: str) -> int:
        count_one = 0
        ans = 0
        i = 0
        while i < len(s):
            if s[i] == "0":
                while i + 1 < len(s) and s[i + 1] == "0":
                    i += 1
                ans += count_one
            else:
                count_one += 1
            i += 1
        return ans
```

### 🐍 Python 2: Passing Cars | Prefix Sum | Counting | Greedy || Beats 100% — [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2.py`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2.py)

#### 📝 Explanation

**Simulation**

<div align = center>

</div>

---

**Intuition**

**Let's use the leetcode example**

$$
\begin{aligned}
[1,0,0,1,1,0,1]
\end{aligned}
$$

Imagine there are cars on the road.
Let $1$ represents a car, and space between each car is $0$.

Cars wanted to go to the end of the road.

<div align = center>

</div>

As long as there is an empty space, the cars shall move to the right until it reaches the end or blocked by another car.

<div align = center>

</div>

---

**Starting from the leftmost car**

To compute how many movement operations it will take for the car(s) to move the right:

We count the number cars as seen from the left of "zero"

---
Here, we found a group of zeroes (empty space).
- No. of cars as seen from the left: $1$
- No. of operations: $1$

<div align = center>

</div>

---

When we found another empty space, we add up the car count to the total operations.

- No. of cars as seen from the left: $3$
- No. of operations: $1+3 = 4$

<div align = center>

</div>

---

Now, the all cars reached the end, the total operations is $4$.

<div align = center>

</div>

**The number of operations is indeed 4 in the Leetcode Example.**

---

**The Role of Zeroes**

Let's modify the input by appending $0$

$$
\begin{aligned}
[1,0,0,1,1,0,1,0]
\end{aligned}
$$

Here, every single car takes another $1$ operation to move to the end.

<div align = center>

</div>

Applying the logic:

> When we found another empty space, we add up the car count to the total operations.

- No. of cars seen as from the left: $4$
- No. of operations: $(1+3)+4 = 8$

Hence, the total operations is $8$.

Notice that when there is a new $0$ after $1$, it increases the number of operations exactly by the number of previous $1's$

---

**Implementation**

<div align = center>

</div>

---

Prefix Sum | with Extra Space (concise):

Counting | No Extra Space

---

**Time Complexity**: $O(n)$
**Space Complexity**: $O(1) - O(n)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/solutions/7344834/)_

```python
class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach2:

    def maxOperations(self, s: str) -> int:

        pref = list(accumulate(int(c) for c in s))

        return sum({pref[i] for i, c in enumerate(s) if c == '0'})
```

### 🐍 Python 3: Greedy — [`Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3.py`](./Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3.py)

#### 📝 Explanation

**Approach**

1. A **'1'** in the string can only move if it is immediately followed by a **'0'**. When a **'1'** moves, it continues to shift right until it encounters another **'1'** or reaches the end of the string.
3. To determine the maximum number of operations, follow these steps:

3. In the code, this is achieved by:

- Iterating through the string while maintaining a count of **'1's** (cnt).
- Whenever a **'0'** is encountered, adding the current count of **'1's** to the total number of operations (ans).
- **Skipping** over consecutive **'0's** until the next **'1'** is found or the end of the string is reached.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

**Alternate Loop**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/solutions/5508962/)_

```python
class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3:
    def maxOperations(self, s: str) -> int:
        n = len(s)
        cnt = 0
        ans = 0
        i = 0
        while i < n:
            if s[i] == '0':
                ans += cnt
                while i < n and s[i] != '1':
                    i += 1
            cnt += 1
            i += 1
        return ans
```
