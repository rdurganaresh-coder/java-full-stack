[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1007 — Minimum Domino Rotations For Equal Row (Python)

## 📖 Problem Statement

In a row of dominoes, `tops[i]` and `bottoms[i]` represent the top and bottom halves of the `i^th` domino. (A domino is a tile with two numbers from 1 to 6 - one on each half of the tile.)

We may rotate the `i^th` domino, so that `tops[i]` and `bottoms[i]` swap values.

Return the minimum number of rotations so that all the values in `tops` are the same, or all the values in `bottoms` are the same.

If it cannot be done, return `-1`.

**Example 1:**

![](../java/images/lc_1007_minimum_domino_rotations_for_equal_row_img1.png)
    
    
    **Input:** tops = [2,1,2,4,2,2], bottoms = [5,2,6,2,3,2]
    **Output:** 2
    **Explanation:** 
    The first figure represents the dominoes as given by tops and bottoms: before we do any rotations.
    If we rotate the second and fourth dominoes, we can make every value in the top row equal to 2, as indicated by the second figure.
    

**Example 2:**
    
    
    **Input:** tops = [3,5,1,2,3], bottoms = [3,6,3,3,4]
    **Output:** -1
    **Explanation:** 
    In this case, it is not possible to rotate the dominoes to make one row of values equal.
    

**Constraints:**

  * `2 <= tops.length <= 2 * 10^4`
  * `bottoms.length == tops.length`
  * `1 <= tops[i], bottoms[i] <= 6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1007_MinimumDominoRotationsForEqualRow_Approach1_test.py`](../../../../../../test/python/arrays/lc_1007_minimum_domino_rotations_for_equal_row/Solution1007_MinimumDominoRotationsForEqualRow_Approach1_test.py) · [`Solution1007_MinimumDominoRotationsForEqualRow_Approach2_test.py`](../../../../../../test/python/arrays/lc_1007_minimum_domino_rotations_for_equal_row/Solution1007_MinimumDominoRotationsForEqualRow_Approach2_test.py) · [`Solution1007_MinimumDominoRotationsForEqualRow_Approach3_test.py`](../../../../../../test/python/arrays/lc_1007_minimum_domino_rotations_for_equal_row/Solution1007_MinimumDominoRotationsForEqualRow_Approach3_test.py)

### 🐍 Python 1: [Java/Python 3] one pass counting, O(A + B) w/ brief explanation and analysis. — [`Solution1007_MinimumDominoRotationsForEqualRow_Approach1.py`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach1.py)

#### 📝 Explanation

1. Count the frequency of each number in A and B, respectively;
2. Count the frequency of A[i] if A[i] == B[i];
3. If countA[i] + countB[i] - same[i] == A.length, we find a solution; otherwise, return -1;
4. min(countA[i], countB[i]) - same[i] is the answer. `countA[i] + countB[i] - same[i]` is like finding the union of two set `A` and set `B` <=> `A + B - (A & B)` -- credit to **@StarInTheNight**

_Explanation source: [original post](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/solutions/252633/)_

```python
from collections import Counter

class Solution1007_MinimumDominoRotationsForEqualRow_Approach1:
    def minDominoRotations(self, A: List[int], B: List[int]) -> int:
        if len(A) != len(B): return -1
        same, countA, countB = Counter(), Counter(A), Counter(B)
        for a, b in zip(A, B):
            if a == b:
                same[a] += 1
        for i in range(1, 7):
            if countA[i] + countB[i] - same[i] == len(A):
                return min(countA[i], countB[i]) - same[i]        
        return -1
```

### 🐍 Python 2: ☕100% efficient ||🎲 Minimum Domino Rotations — Make a Row Uniform! — [`Solution1007_MinimumDominoRotationsForEqualRow_Approach2.py`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

To make either the top or bottom row of dominoes uniform, the target value must be present in **every domino** (either on top or bottom). So we test every possible value from 1 to 6 as a candidate and check how many rotations are needed.

---

**⚙️ Approach**

We iterate through all 6 possible domino values (1 to 6) and for each, we try to make every domino show that value either on the top or bottom. For each candidate:
- Count how many rotations are required to make all **top** values equal.
- Count how many rotations are required to make all **bottom** values equal.
- If at any index, neither top nor bottom has the candidate, this number is invalid.

At the end, return the minimum number of rotations across all valid candidates.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$ — We go through all 6 values and for each, scan the dominoes once.
- **Space complexity:** $$O(1)$$ — Only constant space used for counters.

---

---
**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/solutions/6709418/)_

```python
class Solution1007_MinimumDominoRotationsForEqualRow_Approach2:
    def minDominoRotations(self, tops, bottoms):
        res = float('inf')
        for val in range(1, 7):
            top_swaps = bottom_swaps = 0
            valid = True
            for t, b in zip(tops, bottoms):
                if t != val and b != val:
                    valid = False
                    break
                if t != val:
                    top_swaps += 1
                if b != val:
                    bottom_swaps += 1
            if valid:
                res = min(res, top_swaps, bottom_swaps)
        return -1 if res == float('inf') else res
```

### 🐍 Python 3: 3 different kinds of solutions||beats 100% — [`Solution1007_MinimumDominoRotationsForEqualRow_Approach3.py`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Provide several different approaches.
1st approach is to try all values equal to tops[0] or bottoms[0]
2nd approach is to count the freq for the tops, bottoms & same letters
3rd approach uses bitset to find candidates for X.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. 1st approach is to to try all values equal to `X=tops[0]` or `Y=bottoms[0]`
2.  set variables `swapXT=0, swapXB=0, swapYT=0, swapYB=0` for counting all possible ones.
3. Set boolean variables `hasX=1, hasY=1`; it's to exclude the impossible case & may take an early stop if `hasX==0 and hasY==0`
4. 2nd approach is to count the freq for the tops, bottoms & same letters in `T[], B[], S[]`
5. 2nd loop is find the answer `if (T[x]+B[x]-S[x]==n)
                ans=min(ans, min(n-T[x], n-B[x]));` for x=1..6
6. 3rd approach uses bitset to find the candidates for X.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code check all values equal to tops[0] or bottoms[0]| ver2 is in more compact form|C++ 0ms Py3 23ms Beats 92.41%**

**Count freq for T, B &S||0ms**

**C++ using bitset||0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/solutions/6709103/)_

```python
class Solution1007_MinimumDominoRotationsForEqualRow_Approach3:
    def minDominoRotations(self, tops: List[int], bottoms: List[int]) -> int:
        n = len(tops)
        X, Y = tops[0], bottoms[0]
        hasX = hasY = True
        swapXB = swapXT = 0 
        swapYB = swapYT = 0  

        for i in range(n):
            # Check for value X
            if hasX:
                if tops[i] != X and bottoms[i] != X:
                    hasX = False
                else:
                    if tops[i] != X:
                        swapXT += 1
                    if bottoms[i] != X:
                        swapXB += 1

            # Check for value Y
            if hasY:
                if tops[i] != Y and bottoms[i] != Y:
                    hasY = False
                else:
                    if tops[i] != Y:
                        swapYT += 1
                    if bottoms[i] != Y:
                        swapYB += 1

            if not hasX and not hasY:
                return -1

        ans = (1<<32)
        if hasX:
            ans = min(ans, swapXT, swapXB)
        if hasY:
            ans = min(ans, swapYT, swapYB)
        return ans
```
