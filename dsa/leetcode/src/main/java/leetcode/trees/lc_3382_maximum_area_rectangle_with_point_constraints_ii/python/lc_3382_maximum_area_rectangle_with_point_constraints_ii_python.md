[← Back to Trees & Tries](../../README.md)

# 🧩 #3382 — Maximum Area Rectangle With Point Constraints II (Python)

## 📖 Problem Statement

There are n points on an infinite plane. You are given two integer arrays `xCoord` and `yCoord` where `(xCoord[i], yCoord[i])` represents the coordinates of the `i^th` point.

Your task is to find the **maximum** area of a rectangle that:

  * Can be formed using **four** of these points as its corners.
  * Does **not** contain any other point inside or on its border.
  * Has its edges **parallel** to the axes.



Return the **maximum area** that you can obtain or -1 if no such rectangle is possible.

**Example 1:**

**Input:** xCoord = [1,1,3,3], yCoord = [1,3,1,3]

**Output:** 4

**Explanation:**

**![Example 1 diagram](../java/images/lc_3382_maximum_area_rectangle_with_point_constraints_ii_img1.png)**

We can make a rectangle with these 4 points as corners and there is no other point that lies inside or on the border. Hence, the maximum possible area would be 4.

**Example 2:**

**Input:** xCoord = [1,1,3,3,2], yCoord = [1,3,1,3,2]

**Output:** -1

**Explanation:**

**![Example 2 diagram](../java/images/lc_3382_maximum_area_rectangle_with_point_constraints_ii_img2.png)**

There is only one rectangle possible is with points `[1,1], [1,3], [3,1]` and `[3,3]` but `[2,2]` will always lie inside it. Hence, returning -1.

**Example 3:**

**Input:** xCoord = [1,1,3,3,1,3], yCoord = [1,3,1,3,2,2]

**Output:** 2

**Explanation:**

**![Example 3 diagram](../java/images/lc_3382_maximum_area_rectangle_with_point_constraints_ii_img3.png)**

The maximum area rectangle is formed by the points `[1,3], [1,2], [3,2], [3,3]`, which has an area of 2. Additionally, the points `[1,1], [1,2], [3,1], [3,2]` also form a valid rectangle with the same area.

**Constraints:**

  * `1 <= xCoord.length == yCoord.length <= 2 * 10^5`
  * `0 <= xCoord[i], yCoord[i] <= 8 * 10^7`
  * All the given points are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3382_maximum_area_rectangle_with_point_constraints_ii/Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1_test.py) · [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3382_maximum_area_rectangle_with_point_constraints_ii/Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2_test.py)

### 🐍 Python 1: No Segment tree, No Fenwick tree. Beginner friendly O(NlogN) approach — [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1.py`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We can use prefix sum to quickly query whether there's a point in the middle.

**Approach**

<!-- Describe your approach to solving the problem. -->
Sort by x value, compute the number of point with y values less than current y, this is the count the number of points directly left below the point. Using 2d prefix sum can quickly query the number of point inside the area.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
I guess it is O(NlogN) time assuming sortedlist function well.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(N) space

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/solutions/7835369/)_

```python
class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1:
    def maxRectangleArea(self, xCoord: List[int], yCoord: List[int]) -> int:
        sl = SortedList()
        c = sorted(list(zip(xCoord,yCoord)))
        d = {}
        best = -1
        p = [inf,inf,inf]
        for i,j in c:
            ps = sl.bisect_right(j)
            pre = d[p[1],j] if (p[1],j) in d else (inf,inf)
            if p[0]==i and pre[0]==ps-p[-1]-2:
                best = max(best, (i-pre[1])*(j-p[1]))
            if p[0]==i:
                d[p[1],j] = (ps-p[-1],i)
            sl.add(j)
            p = (i,j,sl.bisect_left(j))
        return best
```

### 🐍 Python 2: Segment tree | Based on the hints | Python3 — [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2.py`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This is referenced by this solution: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/solutions/6143311/segment-tree-with-diagram-explanation-by-k2hh/
The hints is about finding the closest x for each pair (y1,y2), which is opposite to his/her solution. Hence, I re-wrote based on following the hints for folks who have tried using those hints.
**Complexity**

- Time complexity: $$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/solutions/7379518/)_

```python
class ST:
    def __init__(self,n):
        self.n=n
        self.st=[-inf]*(2*n)
    def query(self,l,r):
        l+=self.n
        r+=self.n+1
        res=-inf
        while l<r:
            if l&1:
                res=max(res,self.st[l])
                l+=1
            if r&1:
                r-=1
                res=max(res,self.st[r])
            l>>=1
            r>>=1
        return res
    def update(self,i,v):
        node=i+self.n
        self.st[node]=v
        while node>1:
            self.st[node>>1]=max(self.st[node],self.st[node^1])
            node>>=1
class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2:
    def maxRectangleArea(self, xCoord: List[int], yCoord: List[int]) -> int:
        Y=list(sorted(set(yCoord)))
        st=ST(len(Y))
        y2i={Y[i]:i for i in range(len(Y))}
        x2ys=defaultdict(list)
        for i in range(len(xCoord)): x2ys[xCoord[i]].append(yCoord[i])
        mxPrevX={y:-inf for y in Y}
        res=-1
        for x2 in sorted(x2ys.keys()):
            ys=list(sorted(x2ys[x2]))
            for i in range(len(ys)-1):
                y1=ys[i];y2=ys[i+1]
                x11=mxPrevX[y1];x12=mxPrevX[y2]
                if x11==x12 and x11!=-inf:
                    x1=x11
                    if st.query(y2i[y1]+1,y2i[y2]-1)<x1: res=max(res,(x2-x1)*(y2-y1))
            for y in ys:
                st.update(y2i[y],x2)
                mxPrevX[y]=max(mxPrevX[y],x2)
        return res
```
