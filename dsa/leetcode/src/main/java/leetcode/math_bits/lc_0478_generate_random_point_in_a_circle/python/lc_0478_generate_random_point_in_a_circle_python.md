[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #478 — Generate Random Point in a Circle (Python)

## 📖 Problem Statement

Given the radius and the position of the center of a circle, implement the function `randPoint` which generates a uniform random point inside the circle.

Implement the `Solution` class:

  * `Solution(double radius, double x_center, double y_center)` initializes the object with the radius of the circle `radius` and the position of the center `(x_center, y_center)`.
  * `randPoint()` returns a random point inside the circle. A point on the circumference of the circle is considered to be in the circle. The answer is returned as an array `[x, y]`.



**Example 1:**
    
    
    **Input**
    ["Solution", "randPoint", "randPoint", "randPoint"]
    [[1.0, 0.0, 0.0], [], [], []]
    **Output**
    [null, [-0.02493, -0.38077], [0.82314, 0.38945], [0.36572, 0.17248]]
    
    **Explanation**
    Solution solution = new Solution(1.0, 0.0, 0.0);
    solution.randPoint(); // return [-0.02493, -0.38077]
    solution.randPoint(); // return [0.82314, 0.38945]
    solution.randPoint(); // return [0.36572, 0.17248]
    

**Constraints:**

  * `0 < radius <= 10^8`
  * `-10^7 <= x_center, y_center <= 10^7`
  * At most `3 * 10^4` calls will be made to `randPoint`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0478_GenerateRandomPointInACircle_test.py`](../../../../../../test/python/math_bits/lc_0478_generate_random_point_in_a_circle/Solution0478_GenerateRandomPointInACircle_test.py)

### 🐍 Python 1: 🎡 Geometric Measure: Saturated Sampling as an Alternative to Rejection Sampling — [`Solution0478_GenerateRandomPointInACircle.py`](./Solution0478_GenerateRandomPointInACircle.py)

#### 📝 Explanation

**Intuition**

In this solution we explored a more rigorous alternative to Rejection Sampling and therefore we moved from a search to a **Transformation of Measure**.

**Approach**

**1. The Trap: The Non-Linearity of Area**

A common pitfall is sampling the radius ($r$) and the angle ($\theta$) uniformly from a flat distribution. However, because the area of a disk grows quadratically ($r^2$), a uniform distribution of $r$ leads to a "clumping" of points near the origin.

To achieve a uniform spatial distribution, we must account for the **Area Element** ($dA = r \, dr \, d\theta$). We are not just picking numbers; we are ensuring that the probability measure remains invariant across the entire geometric manifold of the disk.

**2. The Solution: Inverse Transform Sampling**

Instead of a "guess-and-check" loop, we use a direct mapping. By applying the **Inverse Transform Method**, we map a uniform random variable $U \in [0, 1]$ through the square root function to compensate for the area's growth:

$$R = \text{radius} \cdot \sqrt{U_1}$$
$$\Theta = 2\pi \cdot U_2$$

This transformation ensures that the points **saturate** the space uniformly. It replaces the uncertainty of rejection sampling with a deterministic, $O(1)$ **constant-time projection**.

**3. Engineering Precision: Why it is different**

The "Maze" of Rejection Sampling is conceptually simple, but it lacks the elegance of a direct coordinate transformation. By identifying the underlying geometric transformation, the complexity of the problem evaporates. The result is a numerically stable solution that replaces conditional branching with a direct calculation.

When you stop seeing a maze to search and start seeing a **space to saturate**, the implementation becomes both faster and more elegant.

_Explanation source: [original post](https://leetcode.com/problems/generate-random-point-in-a-circle/solutions/7717287/)_

```python
import math
import random

class Solution0478_GenerateRandomPointInACircle:

    def __init__(self, radius: float, x_center: float, y_center: float):
        self.radius = radius
        self.x = x_center
        self.y = y_center        

    def randPoint(self) -> List[float]:
        # 1. Coordinate Mapping (Low-Discrepancy Flow)
        # We transform a uniform 1D 'flow' into a 2D area-consistent distribution
        r = self.radius * math.sqrt(random.random())
        theta = 2 * math.pi * random.random()

        # 2. Coordinate Projection
        return [self.x + r * math.cos(theta), self.y + r * math.sin(theta)]        


# Your Solution object will be instantiated and called as such:
# obj = Solution(radius, x_center, y_center)
# param_1 = obj.randPoint()
```
