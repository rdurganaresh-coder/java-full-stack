[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1632 — Rank Transform of a Matrix (Python)

## 📖 Problem Statement

Given an `m x n` `matrix`, return _a new matrix_`answer` _where_`answer[row][col]`_is the_ _**rank** of _`matrix[row][col]`.

The **rank** is an **integer** that represents how large an element is compared to other elements. It is calculated using the following rules:

  * The rank is an integer starting from `1`.
  * If two elements `p` and `q` are in the **same row or column** , then: 
    * If `p < q` then `rank(p) < rank(q)`
    * If `p == q` then `rank(p) == rank(q)`
    * If `p > q` then `rank(p) > rank(q)`
  * The **rank** should be as **small** as possible.



The test cases are generated so that `answer` is unique under the given rules.

**Example 1:**

![](../java/images/lc_1632_rank_transform_of_a_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,2],[3,4]]
    **Output:** [[1,2],[2,3]]
    **Explanation:**
    The rank of matrix[0][0] is 1 because it is the smallest integer in its row and column.
    The rank of matrix[0][1] is 2 because matrix[0][1] > matrix[0][0] and matrix[0][0] is rank 1.
    The rank of matrix[1][0] is 2 because matrix[1][0] > matrix[0][0] and matrix[0][0] is rank 1.
    The rank of matrix[1][1] is 3 because matrix[1][1] > matrix[0][1], matrix[1][1] > matrix[1][0], and both matrix[0][1] and matrix[1][0] are rank 2.
    

**Example 2:**

![](../java/images/lc_1632_rank_transform_of_a_matrix_img2.jpg)
    
    
    **Input:** matrix = [[7,7],[7,7]]
    **Output:** [[1,1],[1,1]]
    

**Example 3:**

![](../java/images/lc_1632_rank_transform_of_a_matrix_img3.jpg)
    
    
    **Input:** matrix = [[20,-21,14],[-19,4,19],[22,-47,24],[-19,4,19]]
    **Output:** [[4,2,3],[1,3,4],[5,1,6],[1,3,4]]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 500`
  * `-10^9 <= matrix[row][col] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1632_RankTransformOfAMatrix_Approach1_test.py`](../../../../../../test/python/graphs/lc_1632_rank_transform_of_a_matrix/Solution1632_RankTransformOfAMatrix_Approach1_test.py) · [`Solution1632_RankTransformOfAMatrix_Approach2_test.py`](../../../../../../test/python/graphs/lc_1632_rank_transform_of_a_matrix/Solution1632_RankTransformOfAMatrix_Approach2_test.py) · [`Solution1632_RankTransformOfAMatrix_Approach3_test.py`](../../../../../../test/python/graphs/lc_1632_rank_transform_of_a_matrix/Solution1632_RankTransformOfAMatrix_Approach3_test.py)

### 🐍 Python 1: Rank Transform of a Matrix. — [`Solution1632_RankTransformOfAMatrix_Approach1.py`](./Solution1632_RankTransformOfAMatrix_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rank-transform-of-a-matrix/solutions/8098337/)_

```python
class Solution1632_RankTransformOfAMatrix_Approach1:
    def matrixRankTransform(self, matrix: List[List[int]]) -> List[List[int]]:
        m, n = len(matrix), len(matrix[0]) # dimension 
        # mapping from value to index 
        mp = {} 
        for i in range(m):
            for j in range(n): 
                mp.setdefault(matrix[i][j], []).append((i, j))

        def find(p):
            """Find root of p."""
            if p != parent[p]:
                parent[p] = find(parent[p])
            return parent[p]

        rank = [0]*(m+n)
        ans = [[0]*n for _ in range(m)]

        for k in sorted(mp): # from minimum to maximum 
            parent = list(range(m+n))
            for i, j in mp[k]: 
                ii, jj = find(i), find(m+j) # find 
                parent[ii] = jj # union 
                rank[jj] = max(rank[ii], rank[jj]) # max rank 

            seen = set()
            for i, j in mp[k]:
                ii = find(i)
                if ii not in seen: rank[ii] += 1
                seen.add(ii)
                rank[i] = rank[m+j] = ans[i][j] = rank[ii]
        return ans
```

### 🐍 Python 2: Python3. Using Sorting + DFS.  — [`Solution1632_RankTransformOfAMatrix_Approach2.py`](./Solution1632_RankTransformOfAMatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rank-transform-of-a-matrix/solutions/7245398/)_

```python
class Solution1632_RankTransformOfAMatrix_Approach2:
    def matrixRankTransform(self, x: List[List[int]]) -> List[List[int]]:

        def f(i,j):
            if res[i][j] != 0: return            

            nonlocal ma
            res[i][j] = ma

            if i not in row_visited:
                row_visited.add(i)
                for e in row_val[i][x[i][j]]:
                    f(i,e)

            if j not in col_visited:
                col_visited.add(j)
                for d in col_val[j][x[i][j]]:
                    f(d,j)


        m, n = len(x), len(x[0])

        res = [[0 for i in range(n)] for j in range(m)]

        row = [0]*m
        col = [0]*n

        row_val = [defaultdict(list) for i in range(m)]
        col_val = [defaultdict(list) for i in range(n)]


        q = defaultdict(list)

        for i in range(m):
            for j in range(n):
                q[x[i][j]].append((i,j))
                row_val[i][x[i][j]].append(j)
                col_val[j][x[i][j]].append(i)


        for val in sorted(q.keys()):




            z = defaultdict(list)

            for i,j in q[val]:
                ma = max(row[i], col[j])+1
                z[ma].append((i,j))

            row_visited = set()
            col_visited = set()

            for ma in sorted(z.keys(), reverse = True):
                for i,j in z[ma]:
                    f(i,j)

            for i,j in q[val]:
                row[i] = max(row[i], res[i][j])
                col[j] = max(col[j], res[i][j])

        return res
```

### 🐍 Python 3: Python Union Find + Sort on groups — [`Solution1632_RankTransformOfAMatrix_Approach3.py`](./Solution1632_RankTransformOfAMatrix_Approach3.py)

#### 📝 Explanation

**Intuition**

This question is tough because the toughest part is to make values that are same and on the same row, same column equal. Let's say `(3, 4), (4, 10), (10, 100)` are equal in value, you reached `(3,4)` and if you only look at the row and column `(3, 4)` is at then you would miss `(10, 100)`. So, what can you do? Group them together!

**Approach**

We group items in the matrix that are of same value and on same column and same row together, then sort the groups. Then we update each group from lowest value to highest value. And because when we are updating a single group, we are 100% the groups we processed that are of the same value won't be encountered, we would just take max rank and add 1.

**Complexity**

- Time complexity:
O(NMlogNM)

For each group we iterate through each element of it twice, the maximum total number of iteration we do is still O(N*M). However, because the maxium number of groups is O(NM), sorting them is O(NMlogNM)

- Space complexity:
O(N*M)

_Explanation source: [original post](https://leetcode.com/problems/rank-transform-of-a-matrix/solutions/6405714/)_

```python
class Solution1632_RankTransformOfAMatrix_Approach3:
    def matrixRankTransform(self, matrix: List[List[int]]) -> List[List[int]]:
        import heapq
        import math
        M = len(matrix)
        N = len(matrix[0])

        answer = [[-1 for _ in range(N)] for _ in range(M)]

        groups = [[(i, j, 1) for j in range(N)] for i in range(M)]
        def find(i, j):
            if groups[i][j][0] == i and groups[i][j][1] == j: return (i, j)
            else:
                g = find(groups[i][j][0], groups[i][j][1])
                groups[i][j] = (g[0], g[1], groups[i][j][2])
                return g

        def union(i1, j1, i2, j2):
            g1 = find(i1, j1)
            g2 = find(i2, j2)
            if groups[g1[0]][g1[1]][2] > groups[g2[0]][g2[1]][2]:
                groups[g2[0]][g2[1]] = (g1[0], g1[1], groups[g2[0]][g2[1]][2])
                groups[g1[0]][g1[1]] = (g1[0], g1[1], groups[g1[0]][g1[1]][2] + groups[g2[0]][g2[1]][2])
            else:
                groups[g1[0]][g1[1]] = (g2[0], g2[1], groups[g1[0]][g1[1]][2])
                groups[g2[0]][g2[1]] = (g2[0], g2[1], groups[g1[0]][g1[1]][2] + groups[g2[0]][g2[1]][2])


        value2col = [dict() for _ in range(N)]
        value2row = [dict() for _ in range(M)]
        for i in range(M):
            for j in range(N):
                v = matrix[i][j]
                if v not in value2col[j]:
                    value2col[j][v] = [(i, j)]
                else: value2col[j][v].append((i, j))
                if v not in value2row[i]:
                    value2row[i][v] = [(i, j)]
                else: value2row[i][v].append((i, j))

        for i in range(M):
            for k, l in value2row[i].items():
                first = l[0]
                for index in range(1, len(l)):
                    union(first[0], first[1], l[index][0], l[index][1])

        for j in range(N):
            for k, l in value2col[j].items():
                first = l[0]
                for index in range(1, len(l)):
                    union(first[0], first[1], l[index][0], l[index][1])

        groups2indices = dict()
        for i in range(M):
            for j in range(N):
                g = find(i, j)
                if g not in groups2indices:
                    groups2indices[g] = [(i, j)]
                else:
                    groups2indices[g].append((i, j))

        heap = []
        for g, l in groups2indices.items():
            heap.append((matrix[l[0][0]][l[0][1]], g))
        heapq.heapify(heap)

        row_level = [0 for _ in range(M)]
        col_level = [0 for _ in range(N)]

        while heap:
            v, g = heapq.heappop(heap)
            level = 1
            for i, j in groups2indices[g]:
                level = max(level, max(row_level[i], col_level[j]) + 1)

            for i, j in groups2indices[g]:
                row_level[i] = level
                col_level[j] = level
                answer[i][j] = level
        return answer
```
