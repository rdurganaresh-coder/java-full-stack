[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1738 — Find Kth Largest XOR Coordinate Value (Python)

## 📖 Problem Statement

You are given a 2D `matrix` of size `m x n`, consisting of non-negative integers. You are also given an integer `k`.

The **value** of coordinate `(a, b)` of the matrix is the XOR of all `matrix[i][j]` where `0 <= i <= a < m` and `0 <= j <= b < n` **(0-indexed)**.

Find the `k^th` largest value **(1-indexed)** of all the coordinates of `matrix`.

**Example 1:**
    
    
    **Input:** matrix = [[5,2],[1,6]], k = 1
    **Output:** 7
    **Explanation:** The value of coordinate (0,1) is 5 XOR 2 = 7, which is the largest value.
    

**Example 2:**
    
    
    **Input:** matrix = [[5,2],[1,6]], k = 2
    **Output:** 5
    **Explanation:** The value of coordinate (0,0) is 5 = 5, which is the 2nd largest value.
    

**Example 3:**
    
    
    **Input:** matrix = [[5,2],[1,6]], k = 3
    **Output:** 4
    **Explanation:** The value of coordinate (1,0) is 5 XOR 1 = 4, which is the 3rd largest value.

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 1000`
  * `0 <= matrix[i][j] <= 10^6`
  * `1 <= k <= m * n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1738_FindKthLargestXorCoordinateValue_Approach1_test.py`](../../../../../../test/python/heaps/lc_1738_find_kth_largest_xor_coordinate_value/Solution1738_FindKthLargestXorCoordinateValue_Approach1_test.py) · [`Solution1738_FindKthLargestXorCoordinateValue_Approach2_test.py`](../../../../../../test/python/heaps/lc_1738_find_kth_largest_xor_coordinate_value/Solution1738_FindKthLargestXorCoordinateValue_Approach2_test.py) · [`Solution1738_FindKthLargestXorCoordinateValue_Approach3_test.py`](../../../../../../test/python/heaps/lc_1738_find_kth_largest_xor_coordinate_value/Solution1738_FindKthLargestXorCoordinateValue_Approach3_test.py)

### 🐍 Python 1: ✅ Numpy is All You Need | One Line | Beats 100% — [`Solution1738_FindKthLargestXorCoordinateValue_Approach1.py`](./Solution1738_FindKthLargestXorCoordinateValue_Approach1.py)

#### 📝 Explanation

**Intuition**

The value of  is the XOR of the whole rectangle from  to . A 2D prefix like that is just two 1D prefixes: a running XOR down each column, then a running XOR along each row. No inclusion–exclusion needed.

Sorted, the values are , so k = 1, 2, 3 give 7, 5, 4: the three examples. But we never need the full order, only the value that would land at position .

**Approach | O(m·n)**

1. : running XOR down each column.
2. : running XOR along each row. Now every cell holds its value.
3. : flattens the grid and puts the k-th largest value at index , with smaller values before it and larger ones after, without sorting the rest.
4. : turns the  back into a Python .

**Complexity:**
- Time: $$O(m·n)$$. Two passes, plus , whose introselect is $$O(n)$$ even in the worst case.
- Space: $$O(m·n)$$ for the prefix grid.

_Explanation source: [original post](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/solutions/8588524/)_

```python
import numpy as np

class Solution1738_FindKthLargestXorCoordinateValue_Approach1:
    def kthLargestValue(self, matrix: List[List[int]], k: int) -> int:
        return int(np.partition(
            np.bitwise_xor.accumulate(np.bitwise_xor.accumulate(matrix, axis=0), axis=1),
            -k, axis=None
        )[-k])
```

### 🐍 Python 2: 🟡 MATRIX XOR temp =[[0]m*n]   🟡firstRow, 🟡firstCol,  🟡restOfGrid -->> grid[i][j]^ left^up^diag — [`Solution1738_FindKthLargestXorCoordinateValue_Approach2.py`](./Solution1738_FindKthLargestXorCoordinateValue_Approach2.py)

#### 📝 Explanation

**in XOR    0^a ===> a   always #that is why intilalising temp with 0 BESt**

**------------------------------------------------**

_Explanation source: [original post](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/solutions/8402031/)_

```python
class Solution1738_FindKthLargestXorCoordinateValue_Approach2:
    def kthLargestValue(self, grid: List[List[int]], k: int) -> int:
        n = len(grid)
        m = len(grid[0])
        # the value of the n is 1000 so we need to create a temp matrix in O(n^2) only

        #---------------------------------------------------------------------------
        temp = [[0]*m for _ in range(n)]
        temp[0][0] = grid[0][0]
        # in XOR    0^a ====>>a   always #that is why intilalising temp with 0 BESt
        #----------------------------------------------------------------------
        #-----------------------------------------
        #firstrow
        for j in range(1,m):
            temp[0][j] = temp[0][j-1] ^grid[0][j]

        #firstcolumn
        for i in range(1,n):
            temp[i][0] = temp[i-1][0] ^grid[i][0]

        #-----------------------------------------
        #filling temp
        for i in range(1,n):
            for j in range(1,m):
                temp[i][j] =  grid[i][j]  ^ temp[i-1][j] ^temp[i][j-1] ^ temp[i-1][j-1]
                #                                left          up                diag
        #---------------------------------------------------------------------------------
        # print(f"{temp=}")

        #---------------------------------------------------------------------
        arr = []
        for row in temp:
            arr.extend(row)
        # now either do the sorting thing in this array -->>> tc : O(n*n) *log(n*n)
        # or we can use heap upto k  i guess -->>> tc : O(n*n) *log(k)

        #firstly trying the sorting approach
        arr.sort(reverse = True)
        return arr[k-1]    #k-1 becaue in prblm they said 1 indexig stupid
        #---------------------------------------------------------------------



#APPROACH 2  using a single pass for loop and heap simultaneously, pushing in the min heap 
#=====================================================================================================

        temp = [[0]*m for _ in range(n)]
        pq = []
        #-----------------------------------------------
        for i in range(n):
            for j in range(m):
                temp[i][j] = grid[i][j]

                if j>0: #firstrow
                    temp[i][j] ^= temp[i][j-1] 


                if i>0: #firstcolumn
                    temp[i][j] ^= temp[i-1][j] 

                if i>0 and j>0:#inside elements
                    temp[i][j] ^= temp[i-1][j-1] # diag

                #---------------------------------------
                heapq.heappush(pq, temp[i][j])
                while len(pq)>k:
                    heapq.heappop(pq)
                #---------------------------------------


        return pq[0]
        #---------------------------------------------------------------------------------

        # Using MinHeap works here. 

#=====================================================================================================
```

### 🐍 Python 3: Python3 | Dynamic Programming + Min Heap🔥🔥 — [`Solution1738_FindKthLargestXorCoordinateValue_Approach3.py`](./Solution1738_FindKthLargestXorCoordinateValue_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem by using a dynamic programming approach with heap as my data structure.

We start by doing normal DP, the way we use DP in the problem is simply filling up the graph. Each `dp[i][j]` is equal to:
`matrix[i][j] XOR dp[i-1][j] XOR dp[i][j-1] XOR dp[i-1][j-1]`

Then once we're done updating the value for `dp[i][j]`, we need a data structure to store our values in a sorted order for us to use later. Here is where heap comes into play. We use minimum heap in this case where we store `dp[i][j]`, if we've store more than `k` values in the heap, we pop out the smallest one.

Once all of our operations has finished we will simply return the first value left in `heap`, because that would be the Kth largest.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(M * N * logk)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(M*N)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/solutions/8149152/)_

```python
class Solution1738_FindKthLargestXorCoordinateValue_Approach3:
    def kthLargestValue(self, matrix: List[List[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        dp = [[0] * (n+1) for _ in range(m+1)]
        heap = []
        for i in range(1, m+1):
            for j in range(1, n+1):
                dp[i][j] = matrix[i-1][j-1] ^ dp[i-1][j] ^ dp[i][j-1] ^ dp[i-1][j-1]
                heapq.heappush(heap, dp[i][j])
                if len(heap) > k:
                    heapq.heappop(heap)
        return heap[0] if heap else 0
```
