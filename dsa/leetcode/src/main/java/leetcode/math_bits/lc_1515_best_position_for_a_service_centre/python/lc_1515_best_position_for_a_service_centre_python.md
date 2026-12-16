[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1515 — Best Position for a Service Centre (Python)

## 📖 Problem Statement

A delivery company wants to build a new service center in a new city. The company knows the positions of all the customers in this city on a 2D-Map and wants to build the new center in a position such that **the sum of the euclidean distances to all customers is minimum**.

Given an array `positions` where `positions[i] = [x_i, y_i]` is the position of the `ith` customer on the map, return _the minimum sum of the euclidean distances_ to all customers.

In other words, you need to choose the position of the service center `[x_centre, y_centre]` such that the following formula is minimized:

![](../java/images/lc_1515_best_position_for_a_service_centre_img1.jpg)

Answers within `10^-5` of the actual value will be accepted.

**Example 1:**

![](../java/images/lc_1515_best_position_for_a_service_centre_img2.jpg)
    
    
    **Input:** positions = [[0,1],[1,0],[1,2],[2,1]]
    **Output:** 4.00000
    **Explanation:** As shown, you can see that choosing [x_centre, y_centre] = [1, 1] will make the distance to each customer = 1, the sum of all distances is 4 which is the minimum possible we can achieve.
    

**Example 2:**

![](../java/images/lc_1515_best_position_for_a_service_centre_img3.jpg)
    
    
    **Input:** positions = [[1,1],[3,3]]
    **Output:** 2.82843
    **Explanation:** The minimum possible sum of distances = sqrt(2) + sqrt(2) = 2.82843
    

**Constraints:**

  * `1 <= positions.length <= 50`
  * `positions[i].length == 2`
  * `0 <= x_i, y_i <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1515_BestPositionForAServiceCentre_test.py`](../../../../../../test/python/math_bits/lc_1515_best_position_for_a_service_centre/Solution1515_BestPositionForAServiceCentre_test.py)

### 🐍 Python 1: 4-Direction Greedy Approach + Simulation — [`Solution1515_BestPositionForAServiceCentre.py`](./Solution1515_BestPositionForAServiceCentre.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
I started with the service centre at (0, 0) and used diff = 1.

For every iteration, I check what happens if I move the centre by diff in all four directions:

(x, y + diff)
(x, y - diff)
(x - diff, y)
(x + diff, y)

If one of these movements gives a smaller total distance, I move the centre in that direction.

Initially, diff = 1, so I search using movements of size 1. Once I reach a point where none of the four movements improves the answer, the actual optimal point may be somewhere between the current point and the points I just checked.

For example, the optimal position might require a movement of:

0.5
0.05
0.005
0.0005
...

So instead of continuing with a movement of 1, I reduce the movement size by 10:

diff /= 10;

Now I search the same area with more precision.

The search therefore becomes:

    diff = 1
    ↓
    search
    ↓
    diff = 0.1
    ↓
    search
    ↓
    diff = 0.01
    ↓
    search
    ↓
    diff = 0.001
   ↓
...

So I first move quickly toward the optimal region with larger steps, and then gradually reduce the step size to find the answer with higher decimal precision.
**Approach**

<!-- Describe your approach to solving the problem. -->
For the current centre (x, y), calculate the sum of Euclidean distances to all customer positions.

At every iteration:

Calculate the current total distance.
Calculate the total distance after moving diff units in each of the four directions.
If one direction gives a smaller distance, move the centre in that direction.
If none of the directions improves the current position, reduce diff by 10.
Repeat the process for 1000 iterations.
Keep the smallest total distance encountered as the answer.

The total distance for a centre (x,y) is:
    $$sum =  ∑ (​ ( x − xi​ ) ^2 +( y − yi ​) ^2 ) ^(1/2)$$

​	​

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
 $$O(1000n)= O(n) $$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
 $$O(1) $$

_Explanation source: [original post](https://leetcode.com/problems/best-position-for-a-service-centre/solutions/8479003/)_

```python
import math

class Solution1515_BestPositionForAServiceCentre:

    def distance(self, x, y, x1, y1):
        xdif = abs(x - x1)
        ydif = abs(y - y1)

        return math.sqrt(xdif * xdif + ydif * ydif)

    def getMinDistSum(self, positions):
        x = 0.0
        y = 0.0

        ans = 100000.0
        diff = 1.0

        n = len(positions)

        for _ in range(1000):

            up = 0.0
            down = 0.0
            left = 0.0
            right = 0.0
            cur = 0.0

            for x1, y1 in positions:

                cur += self.distance(x, y, x1, y1)

                # Up
                up += self.distance(x, y + diff, x1, y1)

                # Down
                down += self.distance(x, y - diff, x1, y1)

                # Left
                left += self.distance(x - diff, y, x1, y1)

                # Right
                right += self.distance(x + diff, y, x1, y1)

            ans = min(ans, up, down, left, right)

            if cur <= ans:
                diff /= 10

            elif up <= down and up <= left and up <= right:
                y += diff

            elif down <= up and down <= left and down <= right:
                y -= diff

            elif left <= right and left <= up and left <= down:
                x -= diff

            elif right <= left and right <= down and right <= up:
                x += diff

        return ans
```
