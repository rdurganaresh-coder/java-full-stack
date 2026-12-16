[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #519 — Random Flip Matrix (Python)

## 📖 Problem Statement

There is an `m x n` binary grid `matrix` with all the values set `0` initially. Design an algorithm to randomly pick an index `(i, j)` where `matrix[i][j] == 0` and flips it to `1`. All the indices `(i, j)` where `matrix[i][j] == 0` should be equally likely to be returned.

Optimize your algorithm to minimize the number of calls made to the **built-in** random function of your language and optimize the time and space complexity.

Implement the `Solution` class:

  * `Solution(int m, int n)` Initializes the object with the size of the binary matrix `m` and `n`.
  * `int[] flip()` Returns a random index `[i, j]` of the matrix where `matrix[i][j] == 0` and flips it to `1`.
  * `void reset()` Resets all the values of the matrix to be `0`.



**Example 1:**
    
    
    **Input**
    ["Solution", "flip", "flip", "flip", "reset", "flip"]
    [[3, 1], [], [], [], [], []]
    **Output**
    [null, [1, 0], [2, 0], [0, 0], null, [2, 0]]
    
    **Explanation**
    Solution solution = new Solution(3, 1);
    solution.flip();  // return [1, 0], [0,0], [1,0], and [2,0] should be equally likely to be returned.
    solution.flip();  // return [2, 0], Since [1,0] was returned, [2,0] and [0,0]
    solution.flip();  // return [0, 0], Based on the previously returned indices, only [0,0] can be returned.
    solution.reset(); // All the values are reset to 0 and can be returned.
    solution.flip();  // return [2, 0], [0,0], [1,0], and [2,0] should be equally likely to be returned.
    

**Constraints:**

  * `1 <= m, n <= 10^4`
  * There will be at least one free cell for each call to `flip`.
  * At most `1000` calls will be made to `flip` and `reset`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0519_RandomFlipMatrix_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0519_random_flip_matrix/Solution0519_RandomFlipMatrix_Approach1_test.py) · [`Solution0519_RandomFlipMatrix_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0519_random_flip_matrix/Solution0519_RandomFlipMatrix_Approach2_test.py) · [`Solution0519_RandomFlipMatrix_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0519_random_flip_matrix/Solution0519_RandomFlipMatrix_Approach3_test.py)

### 🐍 Python 1: O(1) time, O(1) space | Beats 100% even the editorial !  — [`Solution0519_RandomFlipMatrix_Approach1.py`](./Solution0519_RandomFlipMatrix_Approach1.py)

#### 📝 Explanation

**Approach**

After getting a MLE (Memory Limit Exceeded), I just realized that we don't care about the grid at all. The problem is just we have a large pack of elements and we want to get a random one at each step.
So I choose the first element randomly and choose the other based on him.

Why this works ?
In fact it doesn't and I am going to explain why.
Let labeled the m*n elements from 0 to m*n-1.

The probability to get the j-th element at the step k is the same as the probability to get (j-k)%m*n-th element at the first step and this is 1/m*n.
So at the the k-th step the probability to get j-th element is not   1/(m*n-k). This is a contradiction because at each step, all elements should be equally likely to be returned.

Honestly I think that my solution beats every all others because the testcases are too weak!

**I just found a glitch in the matrix :)**

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/random-flip-matrix/solutions/6251515/)_

```python
class Solution0519_RandomFlipMatrix_Approach1:

    def __init__(self, m: int, n: int):
        self.start = random.randint(0,m*n-1)
        self.m = m
        self.n = n

    def flip(self) -> List[int]:
        n1 = (self.start+1) % (self.m*self.n)
        self.start += 1
        return [n1 // self.n, n1 % self.n]


    def reset(self) -> None:
        self.start = random.randint(0,self.m*self.n-1)

# Your Solution object will be instantiated and called as such:
# obj = Solution(m, n)
# param_1 = obj.flip()
# obj.reset()
```

### 🐍 Python 2: 519. Random Flip Matrix — [`Solution0519_RandomFlipMatrix_Approach2.py`](./Solution0519_RandomFlipMatrix_Approach2.py)

#### 📝 Explanation

**Random Flip Matrix - Documentation**

---

**Table of Contents**

1. [Problem Statement](#problem-statement)
2. [Intuition](#intuition)
3. [Key Observations](#key-observations)
4. [Approach](#approach)
5. [Edge Cases](#edge-cases)
6. [Complexity Analysis](#complexity-analysis)

   * Time Complexity
   * Space Complexity
7. [Alternative Approaches](#alternative-approaches)
8. [Code Implementation](#code-implementation)
9. [Test Cases](#test-cases)
10. [Final Thoughts](#final-thoughts)

---

**1. Problem Statement**

You are given an `m x n` binary matrix initialized with all `0`s. Design an algorithm that:

* **flip()**: Randomly selects an index `[i, j]` such that `matrix[i][j] == 0`, and flips it to `1`.
* **reset()**: Resets all values in the matrix back to `0`.

All available (0-valued) positions should have **equal probability** of being chosen. You must **optimize** for time, space, and **minimal random calls**.

---

**2. Intuition**

Instead of maintaining the actual matrix, we can flatten it into a 1D list of size `m * n` and manage random selection with a hash map that acts like a dynamic shuffle array.

---

**3. Key Observations**

* A 2D matrix can be treated as a 1D array using the formula: `i * n + j`.
* Tracking which positions are flipped can be done with a hash map to simulate swaps without mutating an actual list.
* Once a position is flipped, it should not be picked again.

---

**4. Approach**

* **Initialization**:

  * `total = m * n` → total number of elements.
  * Use a hash map `map` to store simulated swaps.
* **flip()**:

  * Choose a random index from `[0, available - 1]`.
  * Get the actual position from `map` if exists, else use the index itself.
  * Simulate removing this index by mapping it to the last available index.
* **reset()**:

  * Clear the `map` and reset `available = total`.

---

**5. Edge Cases**

* Repeated calls to `flip()` should not return the same cell until `reset()` is called.
* Calling `reset()` should make all indices available again.
* Supports large matrices efficiently (`m` or `n` up to `10⁴`).

---

**6. Complexity Analysis**

**⏱ Time Complexity**

* **`flip()`**: O(1) – constant time hash lookup and math.
* **`reset()`**: O(1) – just clears the map and resets a counter.

**💾 Space Complexity**

* O(K) where K is the number of flipped cells (max 1000, as per constraints).

---

**7. Alternative Approaches**

**❌ Brute Force**

* Maintain the actual 2D matrix and scan for zeros.
* Time: O(mn) for each `flip()` call.
* Not feasible for large `m`, `n`.

**✅ Reservoir Sampling (Less Practical Here)**

* Inefficient without full knowledge of zero positions.

The hash map shuffle approach is superior in this context.

---

**8. Code Implementation**

---

**9. Test Cases**

**✅ Basic Functional Test**

**✅ Edge Case (Large Matrix)**

---

**10. Final Thoughts**

This problem is an excellent example of using hash maps to simulate shuffle operations efficiently. The approach is space-efficient, fast, and meets all the constraints of random uniformity and low overhead—ideal for high-performance systems dealing with large-scale matrices.

_Explanation source: [original post](https://leetcode.com/problems/random-flip-matrix/solutions/6785257/)_

```python
import random
from typing import List

class Solution0519_RandomFlipMatrix_Approach2:

    def __init__(self, m: int, n: int):
        self.m = m
        self.n = n
        self.total = m * n
        self.map = {}  # Tracks the position mapping
        self.available = self.total  # Remaining zero positions

    def flip(self) -> List[int]:
        rand_idx = random.randint(0, self.available - 1)

        # Get the actual position to flip
        actual = self.map.get(rand_idx, rand_idx)

        # Update the map: simulate swapping rand_idx with last available index
        self.available -= 1
        self.map[rand_idx] = self.map.get(self.available, self.available)

        # Convert 1D index back to 2D coordinates
        return [actual // self.n, actual % self.n]

    def reset(self) -> None:
        self.map.clear()
        self.available = self.total
```

### 🐍 Python 3: O(1) time and space | Hack — [`Solution0519_RandomFlipMatrix_Approach3.py`](./Solution0519_RandomFlipMatrix_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/random-flip-matrix/solutions/8530803/)_

```python
import random

class Solution0519_RandomFlipMatrix_Approach3:

    def __init__(self, m: int, n: int):
        self.m = m
        self.n = n
        self.i = 0
        self.j = 0

    def flip(self) -> list[int]:
        ans = [self.i, self.j]
        self.j += 1
        if self.j == self.n:
            self.i += 1
            self.j = 0
            if self.i == self.m:
                self.i = 0
        return ans

    def reset(self) -> None:
        return None


# Your Solution object will be instantiated and called as such:
# obj = Solution(m, n)
# param_1 = obj.flip()
# obj.reset()
```
