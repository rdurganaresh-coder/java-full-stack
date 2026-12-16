[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1424 — Diagonal Traverse II (Python)

## 📖 Problem Statement

Given a 2D integer array `nums`, return _all elements of_`nums` _in diagonal order as shown in the below images_.

**Example 1:**

![](../java/images/lc_1424_diagonal_traverse_ii_img1.png)
    
    
    **Input:** nums = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [1,4,2,7,5,3,8,6,9]
    

**Example 2:**

![](../java/images/lc_1424_diagonal_traverse_ii_img2.png)
    
    
    **Input:** nums = [[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]
    **Output:** [1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i].length <= 10^5`
  * `1 <= sum(nums[i].length) <= 10^5`
  * `1 <= nums[i][j] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1424_DiagonalTraverseIi_Approach1_test.py`](../../../../../../test/python/heaps/lc_1424_diagonal_traverse_ii/Solution1424_DiagonalTraverseIi_Approach1_test.py) · [`Solution1424_DiagonalTraverseIi_Approach2_test.py`](../../../../../../test/python/heaps/lc_1424_diagonal_traverse_ii/Solution1424_DiagonalTraverseIi_Approach2_test.py) · [`Solution1424_DiagonalTraverseIi_Approach3_test.py`](../../../../../../test/python/heaps/lc_1424_diagonal_traverse_ii/Solution1424_DiagonalTraverseIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1424_DiagonalTraverseIi_Approach1.py`](./Solution1424_DiagonalTraverseIi_Approach1.py)

```python
class Solution1424_DiagonalTraverseIi_Approach1:
    def findDiagonalOrder(self, nums: List[List[int]]) -> List[int]:
        groups = defaultdict(list)
        for row in range(len(nums) - 1, -1, -1):
            for col in range(len(nums[row])):
                diagonal = row + col
                groups[diagonal].append(nums[row][col])

        ans = []
        curr = 0

        while curr in groups:
            ans.extend(groups[curr])
            curr += 1

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1424_DiagonalTraverseIi_Approach2.py`](./Solution1424_DiagonalTraverseIi_Approach2.py)

```python
class Solution1424_DiagonalTraverseIi_Approach2:
    def findDiagonalOrder(self, nums: List[List[int]]) -> List[int]:
        queue = deque([(0, 0)])
        ans = []

        while queue:
            row, col = queue.popleft()
            ans.append(nums[row][col])

            if col == 0 and row + 1 < len(nums):
                queue.append((row + 1, col))

            if col + 1 < len(nums[row]):
                queue.append((row, col + 1))

        return ans
```

### 🐍 Python 3: ✅ One Line Solution — [`Solution1424_DiagonalTraverseIi_Approach3.py`](./Solution1424_DiagonalTraverseIi_Approach3.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training)

**Code #1.1 - Oneliner**

Time complexity: $$O(n*log(n))$$. Space complexity: $$O(n)$$.

**Code #1.2 - Unwrapped**

---
See also similar solutions:
- [498. Diagonal Traverse](https://leetcode.com/problems/diagonal-traverse/solutions/7120528/two-simple-lines-of-code-by-mikposp)
- [3446. Sort Matrix by Diagonals](https://leetcode.com/problems/sort-matrix-by-diagonals/solutions/7113503/four-simple-lines-of-code-by-mikposp)
---
(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/diagonal-traverse-ii/solutions/4316505/)_

```python
class Solution1424_DiagonalTraverseIi_Approach3:
    def findDiagonalOrder(self, a: List[List[int]]) -> List[int]:
        return [v for _,_,v in sorted((i+j,j,v) for i,r in enumerate(a) for j,v in enumerate(r))]
```
