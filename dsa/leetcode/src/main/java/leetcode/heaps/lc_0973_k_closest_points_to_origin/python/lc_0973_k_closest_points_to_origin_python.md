[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #973 — K Closest Points to Origin (Python)

## 📖 Problem Statement

Given an array of `points` where `points[i] = [x_i, y_i]` represents a point on the **X-Y** plane and an integer `k`, return the `k` closest points to the origin `(0, 0)`.

The distance between two points on the **X-Y** plane is the Euclidean distance (i.e., `√(x_1 - x_2)^2 + (y_1 - y_2)^2`).

You may return the answer in **any order**. The answer is **guaranteed** to be **unique** (except for the order that it is in).

**Example 1:**

![](../java/images/lc_0973_k_closest_points_to_origin_img1.jpg)
    
    
    **Input:** points = [[1,3],[-2,2]], k = 1
    **Output:** [[-2,2]]
    **Explanation:**
    The distance between (1, 3) and the origin is sqrt(10).
    The distance between (-2, 2) and the origin is sqrt(8).
    Since sqrt(8) < sqrt(10), (-2, 2) is closer to the origin.
    We only want the closest k = 1 points from the origin, so the answer is just [[-2,2]].
    

**Example 2:**
    
    
    **Input:** points = [[3,3],[5,-1],[-2,4]], k = 2
    **Output:** [[3,3],[-2,4]]
    **Explanation:** The answer [[-2,4],[3,3]] would also be accepted.
    

**Constraints:**

  * `1 <= k <= points.length <= 10^4`
  * `-10^4 <= x_i, y_i <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0973_KClosestPointsToOrigin_Approach1_test.py`](../../../../../../test/python/heaps/lc_0973_k_closest_points_to_origin/Solution0973_KClosestPointsToOrigin_Approach1_test.py) · [`Solution0973_KClosestPointsToOrigin_Approach2_test.py`](../../../../../../test/python/heaps/lc_0973_k_closest_points_to_origin/Solution0973_KClosestPointsToOrigin_Approach2_test.py)

### 🐍 Python 1: Beats 100% | All Approaches Explained| MaxHeap| Sorting| C++| Java | Python — [`Solution0973_KClosestPointsToOrigin_Approach1.py`](./Solution0973_KClosestPointsToOrigin_Approach1.py)

#### 📝 Explanation

**📍 Problem: K Closest Points to Origin**

You are given an array of **points**, where `points[i] = [xi, yi]` represents a point on the X–Y plane, and an integer `k`.
Your task is to **return the k closest points** to the origin `(0, 0)` based on their **Euclidean distance**.

The **Euclidean distance** between `(x, y)` and `(0, 0)` is:

\[
\sqrt{x^2 + y^2}
\]

Since the square root doesn’t affect the order of distances,
we can compare **squared distances** (`x² + y²`) instead for better performance.

---

**🧩 Examples**

**Example 1**

**Explanation:**
- Distance of (1,3) = √(10)
- Distance of (-2,2) = √(8)
→ (-2,2) is closer.

---

**Example 2**

**Explanation:** Both `(3,3)` and `(-2,4)` are closer than `(5,-1)`.

---

**⚙️ Constraints**

- `1 <= k <= points.length <= 10⁴`
- `-10⁴ <= xi, yi <= 10⁴`

---

**💡 Approach 1: Sorting Method**

**🔹 Idea**

- Compute squared distances for all points.
- Sort all points by their distance from origin.
- Return the first `k` points.

**🧠 Complexity**

| Type | Complexity |
|------|-------------|
| Time | **O(N log N)** (sorting) |
| Space | **O(1)** (in-place sort) |

---

**💻 Code**

---

**💡 Approach 2: Max Heap (Priority Queue) - (Efficient Approach)**

**🔹 Idea**

- Keep a **max heap** of size `k`.
- Push points into heap based on distance.
- If heap size exceeds `k`, remove the farthest point.
- After processing all points, heap contains the `k` closest.

**🧠 Complexity**

| Type | Complexity |
|------|-------------|
| Time | **O(N log K)** |
| Space | **O(K)** |

---

**💻 Code**

---

**🚀 Approach 3 (Optional): QuickSelect (Average O(N))**

- Uses partitioning (like QuickSort) to place the `k` smallest distances in front.
- Average O(N), worst O(N²).
- Useful for very large inputs.

---

✅ **Best Choice:**
- For **small–medium inputs**, use **Sorting (Approach 1)** — simple and fast.
- For **large N, small K**, use **Heap (Approach 2)** — memory efficient and optimized.

**Please UPVOTE if it helped!**

_Explanation source: [original post](https://leetcode.com/problems/k-closest-points-to-origin/solutions/7295948/)_

```python
class Solution0973_KClosestPointsToOrigin_Approach1:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:
        points.sort(key=lambda p: p[0]**2 + p[1]**2)
        return points[:k]
```

### 🐍 Python 2: NeetCode Python — [`Solution0973_KClosestPointsToOrigin_Approach2.py`](./Solution0973_KClosestPointsToOrigin_Approach2.py)

```python
class Solution0973_KClosestPointsToOrigin_Approach2:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:
        minHeap = []
        for x, y in points:
            dist = (x ** 2) + (y ** 2)
            minHeap.append((dist, x, y))
        
        heapq.heapify(minHeap)
        res = []
        for _ in range(k):
            _, x, y = heapq.heappop(minHeap)
            res.append((x, y))
        return res
```
