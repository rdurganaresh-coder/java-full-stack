[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3235 — Check if the Rectangle Corner Is Reachable (Python)

## 📖 Problem Statement

You are given two positive integers `xCorner` and `yCorner`, and a 2D array `circles`, where `circles[i] = [x_i, y_i, r_i]` denotes a circle with center at `(x_i, y_i)` and radius `r_i`.

There is a rectangle in the coordinate plane with its bottom left corner at the origin and top right corner at the coordinate `(xCorner, yCorner)`. You need to check whether there is a path from the bottom left corner to the top right corner such that the **entire path** lies inside the rectangle, **does not** touch or lie inside **any** circle, and touches the rectangle **only** at the two corners.

Return `true` if such a path exists, and `false` otherwise.

**Example 1:**

**Input:** xCorner = 3, yCorner = 4, circles = [[2,1,1]]

**Output:** true

**Explanation:**

![](../java/images/lc_3235_check_if_the_rectangle_corner_is_reachable_img1.png)

The black curve shows a possible path between `(0, 0)` and `(3, 4)`.

**Example 2:**

**Input:** xCorner = 3, yCorner = 3, circles = [[1,1,2]]

**Output:** false

**Explanation:**

![](../java/images/lc_3235_check_if_the_rectangle_corner_is_reachable_img2.png)

No path exists from `(0, 0)` to `(3, 3)`.

**Example 3:**

**Input:** xCorner = 3, yCorner = 3, circles = [[2,1,1],[1,2,1]]

**Output:** false

**Explanation:**

![](../java/images/lc_3235_check_if_the_rectangle_corner_is_reachable_img3.png)

No path exists from `(0, 0)` to `(3, 3)`.

**Example 4:**

**Input:** xCorner = 4, yCorner = 4, circles = [[5,5,1]]

**Output:** true

**Explanation:**

![](../java/images/lc_3235_check_if_the_rectangle_corner_is_reachable_img4.png)

**Constraints:**

  * `3 <= xCorner, yCorner <= 10^9`
  * `1 <= circles.length <= 1000`
  * `circles[i].length == 3`
  * `1 <= x_i, y_i, r_i <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3235_CheckIfTheRectangleCornerIsReachable_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3235_check_if_the_rectangle_corner_is_reachable/Solution3235_CheckIfTheRectangleCornerIsReachable_Approach1_test.py) · [`Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3235_check_if_the_rectangle_corner_is_reachable/Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2_test.py)

### 🐍 Python 1: ✅Passes EVERY test, Very detailed Solution (with images) — [`Solution3235_CheckIfTheRectangleCornerIsReachable_Approach1.py`](./Solution3235_CheckIfTheRectangleCornerIsReachable_Approach1.py)

#### 📝 Explanation

**Explanation**

The goal is to see whether the top right corner is reachable starting from the bottom left corner while staying in the rectangle and avoiding all circles.

We can quickly see that for the circles to block the path, they must form a continuous path joining either:
- The bottom edge to the top edge
- The left edge to the right edge
- The bottom edge to the left edge
- The top edge to the right edge

If some of the circles aren't defining such a path, then the top right corner will always be reachable. Therefore, the problem transforms to the following:
**Can we define a path staying purely inside the circles that joins two problematic edges?**

First let pose some definitions:
- A circle of radius ``R`` touches an edge when there exists any point of the segment that is a distance `d <= R` of the center of the circle. (It would be more exact to speak of disk-segment overlapping)
- Two circles of radius `R1, R2` are touching if their centers are at a distance `d <= R1 + R2`.

There, we would just have to do some graph exploration (each circle being a node), and check if at any moment problematic edges can be joined.

This approach is simple and can pass most of the test cases, but it is not general enough.

As we can see, by our definition, we can form a path joining two problematic edge, but because our path is leaving the rectangle, we are not actually blocking the path.

Indeed, in this example, we shouldn't consider the two circles to be touching (ie. we shouldn't consider the two nodes to be neighbors) because they are overlapping **OUTSIDE of the rectangle**.

We shall already revisit our definition:
- Two circles of radius are touching (ie. neighbors) if they are overlapping AND the overlapping area overlaps the rectangle (we're checking if there is a overlapping area between the two disks and the rectangle).

This definition is already way trickier to code, so stay with me we're gonna go through this.

**The implementation**

First, we can immediately filter out any circle that doesn't touch the rectangle as they're useless. For this, we can simply check if the rectangle doesn't touch any edge and if its center isn't in the rectangle.

In the same time, we can check if any circle is touching problematic edges by itself as that would directly answer the question.

At this point, we're only left with circles that are either
- Stricly inside the rectangle (touching 0 edges)
- Touching 1 edge
- Touching 2 edges (either the top and left one or the bottom and right one)

With no trivial case left, we need to set each circle's neighbors. Setting each neighbors will allow us to do some graph exploration and answer the question easily. The whole complexity here lies in actually detecting which circles are neighbors and which aren't.

**Detecting neighbors**

Obviously, if two circles are not even touching outside the rectangle, they can't be touching inside the rectangle so they can't be neighbors.

**Easy cases**

At this stage, we're only left with circles that are touching inside or outside the rectangle (or both).

Also, if the two circles centers are inside the rectangle, then they must touch inside the rectangle.

Another easy case is when any of the two circles is stricly inside the rectangle. Then the overlap is inside the rectangle.

The last easy case occurs when both circles are touching two edges. Remember that at this point, if a circle touches two edges, it can only be:
- The top and left one
- The bottom and right one

If both circles are touching the same two edges, then we know for a fact that they are overlapping inside the rectangle. (This is only true because we filtered out all pairs of circles that aren't close enough to touch, so the two circles are overlapping).

**Complex cases**

We're now left with pairs of circles that are overlapping, with both circles not strictly contained in the rectangle, and both touching at least 1 edge of the rectangle. Furthermore, if both circles are touching two edges, then one must be touching the left and top one, while the other touches the right and bottom one.

**Circles that share a common touched edge**

We'll start by circles that are touching a common edge.

Let p1, p2 be the two points of intersection between the edge (extended to an infinite line) and the first circle.
In the same way, let p3, p4 be the two points of intersection between the line and the 2nd circle. *(Note: in case of a singular point of intersection, we will define the two returned points to be equal)*

The only way for the two circles to overlap inside the rect and not outside is for the intersection points to be entangled. That is, if we define an ordering based on their position on the line, that either:
- p1 <= p3 <= p2 <= p4
- p1 <= p3 <= p4 <= p2
- **OR** (by symmetry)
- p3 <= p1 <= p4 <= p2
- p3 <= p1 <= p2 <= p4

Theses conditions can be reduced to:
- p1 <= p3 <= p2
- **OR** (by symmetry)
- p3 <= p1 <= p4

That way, we can now check whether two circles touching a common edge are overlapping inside or purely outside of the rectangle.

**Circles with no common edge**

At this point, the circles are either touching adjacent sides, or opposite ones.

It can be verified then, that if one circle's center is inside the rectangle, then because they are touching, then they are overlapping inside the rectangle.

Otherwise, this is really the most complicated case. There is no more easy calculation method to determine whether the two circles are overlapping inside or outside the rect. Then we must apply the following method *(Note that this method might have been applicable since the beginning - not totally sure about that -, but other methods are way faster to calculate)*.

- **Step 1:** Get the intersection points between the circles
    - This can be solved exactely with a formula https://mathworld.wolfram.com/Circle-CircleIntersection.html
    - If the circles are touching in a singular point, we just have to check if that point is inside the rect
- **Step 2:** Define the line passing by the two intersection points
- **Step 3:** Get the intersection points between this line and the rect
    - If there is no intersection point, then no overlap is happening inside the rect
    - If there is only one intersection point, consider it double
- **Step 4:** Check if the intersection points are entangled

**If that helped you, please upvote!**

Also tell me if you have any improvments ideas, I'll be very happy to hear them

_Explanation source: [original post](https://leetcode.com/problems/check-if-the-rectangle-corner-is-reachable/solutions/6706071/)_

```python
import math
from typing import Optional, Tuple

class Circle:
    def __init__(self, x: float, y: float, r: float, x_corner: float, y_corner: float):
        self.x = x
        self.y = y
        self.r = r

        self.neighbors = []

        self.center_inside_rect = 0 <= x <= x_corner and 0 <= y <= y_corner
        self.set_touches(x_corner, y_corner)
        self.n_touching_sides = int(self.top) + int(self.bot) + int(self.left) + int(self.right)

    def set_touches(self, x_corner: float, y_corner: float) -> None:
        # La proj sur le bord bas est (clamp(x, 0, x_corner), 0)
        proj_x = min(max(self.x, 0), x_corner)
        self.bot = (self.x - proj_x) ** 2 + (self.y) ** 2 <= self.r ** 2

        # La proj sur le bord haut est (clamp(x, 0, x_corner), y_corner)
        self.top = (self.x - proj_x) ** 2 + (self.y - y_corner) ** 2 <= self.r ** 2

        # La proj sur le bord gauche est (0, clamp(y, 0, y_corner))
        proj_y = min(max(self.y, 0), y_corner)
        self.left = (self.x) ** 2 + (self.y - proj_y) ** 2 <= self.r ** 2

        # La proj sur le bord droit est (x_corner, clamp(y, 0, y_corner))
        self.right = (self.x - x_corner) ** 2 + (self.y - proj_y) ** 2 <= self.r ** 2

    def touches_problematic_sides(self) -> bool:
        """
        Tests if the circle blocks the start or ending, or blocks the path horizontally or vertically
        """
        return  self.bot and self.top or \
                self.left and self.right or \
                self.left and self.bot or \
                self.top and self.right

    def is_touching(self, other_circle: 'Circle') -> bool:
        return (self.x - other_circle.x) ** 2 + (self.y - other_circle.y) ** 2 <= (self.r + other_circle.r) ** 2

    def get_intersection_with_hor_line(self, y_level: float) -> Tuple[Optional[float]]:
        """
        Returns the X coord of the points of intersection between the circle and the horizontal line y=y_level with ascending order.
        In case of a single point, still returns two coords but indentic.
        In case of no intersection, returns (None, None).
        """
        dy = abs(self.y - y_level)
        if dy > self.r:
            return None, None

        dx = math.sqrt(self.r ** 2 - dy ** 2)
        return self.x-dx, self.x+dx

    def get_intersection_with_vert_line(self, x_level: float) -> Tuple[Optional[float]]:
        """
        Returns the Y coord of the points of intersection between the circle and the vertical line x=x_level with ascending order.
        In case of a single point, still returns two coords but indentic.
        In case of no intersection, returns (None, None).
        """
        dx = abs(self.x - x_level)
        if dx > self.r:
            return None, None

        dy = math.sqrt(self.r ** 2 - dx ** 2)
        return self.y-dy, self.y+dy

    def outside_adjacent_circle_overlap(self, other_circle: 'Circle', x_corner: float, y_corner: float) -> bool:
        """
        Calculates the intersection points between the two circles, and the intersections between the lines passing by theses points and the rect.
        Returns whether the intersection points are well ordered.
        """

        # https://mathworld.wolfram.com/Circle-CircleIntersection.html
        # We assume that both circles are touching and that no circle is containing the other one
        # There is therefore at least one point of intersection

        dx = other_circle.x - self.x
        dy = other_circle.y - self.y

        norm_factor = 1.0 / math.sqrt(dx ** 2 + dy ** 2)
        dx_normed = dx * norm_factor
        dy_normed = dy * norm_factor

        # Let d be the distance between both centers
        d_squared = dx ** 2 + dy ** 2
        d = math.sqrt(d_squared)

        # The line connecting the intersection points is passing by a point P that lies on the line connecting both centers.
        # Let k define P such that P = (self.x + k * dx, self.y + k * dy)
        k = (d_squared - other_circle.r ** 2 + self.r ** 2) / (2.0 * d)

        # Let a be the distance from both intersection points. Each intersection point will be at a distance a/2 of P.
        temp = 4 * d_squared * self.r ** 2 - (d_squared - other_circle.r ** 2 + self.r ** 2) ** 2
        a = math.sqrt(temp) / d

        px = self.x + dx_normed * k
        py = self.y + dy_normed * k
        nx = dy_normed
        ny = -dx_normed
        # We now have the point P and the direction of the line (that is normal to the segment joining both circles)

        if a == 0:
            # There is only one point of intersection.
            # We only need to check whether the point of intersection is inside the rect
            return 0 <= px <= x_corner and 0 <= py <= y_corner

        p1, p2 = -a/2, a/2

        inter_with_rect = self.intersect_line_rect(px, py, nx, ny, x_corner, y_corner)

        if len(inter_with_rect) == 0:
            return False

        if len(inter_with_rect) == 1:
            p3, p4 = inter_with_rect[0], inter_with_rect[0]
        else:
            # Two points of intsection max
            p3, p4 = inter_with_rect

        return self.intersect_point_means_overlap(p1, p2, p3, p4)

    def intersect_point_means_overlap(self, p1: float, p2: float, p3: float, p4: float)-> bool:
        return p1 <= p3 <= p2 or p3 <= p1 <= p4

    def intersect_line_rect(self, px, py, dx, dy, x_corner, y_corner):
        """
        Returns a list of `k` values such that:
        (px + k*dx, py + k*dy) are the intersection points between the line and the rectangle.

        The rectangle is axis-aligned, defined by corners (x1, y1) and (x2, y2).
        """
        ks = []

        # Intersect with vertical rectangle sides (x = xmin and x = xmax)
        if dx != 0:
            for x_edge in [0, x_corner]:
                k = (x_edge - px) / dx
                y = py + k * dy
                if 0 <= y <= y_corner:
                    ks.append(k)

        # Intersect with horizontal rectangle sides (y = ymin and y = ymax)
        if dy != 0:
            for y_edge in [0, y_corner]:
                k = (y_edge - py) / dy
                x = px + k * dx
                if 0 <= x <= x_corner:
                    ks.append(k)

        # Optional: sort ks if you want them ordered
        ks.sort()
        return ks

    def overlap_inside_rect(self, other_circle: 'Circle', x_corner: float, y_corner: float) -> bool:
        if not self.is_touching(other_circle):
            return False

        if  self.center_inside_rect and other_circle.center_inside_rect or \
            self.n_touching_sides == 0 or other_circle.n_touching_sides == 0 or \
            self.n_touching_sides == 2 and other_circle.n_touching_sides == 2 and (self.left and other_circle.left or self.bot and other_circle.bot):
            return True

        # Only cases possible now: 
        # - Both circles are touching 1 side
        # - One circle is touching 1 side and the other one 2
        # - Both circles are touching 2 sides, but they are opposite

        # Common side checks
        if self.bot and other_circle.bot:
            # Calculate intersection points between circles and horizontal line passing by bottom edge
            x1, x2 = self.get_intersection_with_hor_line(0)
            x3, x4 = other_circle.get_intersection_with_hor_line(0)
            return self.intersect_point_means_overlap(x1, x2, x3, x4)

        if self.top and other_circle.top:
            # Calculate intersection points between circles and horizontal line passing by top edge
            x1, x2 = self.get_intersection_with_hor_line(y_corner)
            x3, x4 = other_circle.get_intersection_with_hor_line(y_corner)
            return self.intersect_point_means_overlap(x1, x2, x3, x4)

        if self.left and other_circle.left:
            # Calculate intersection points between circles and vertical line passing by left edge
            y1, y2 = self.get_intersection_with_vert_line(0)
            y3, y4 = other_circle.get_intersection_with_vert_line(0)
            return self.intersect_point_means_overlap(y1, y2, y3, y4)

        if self.right and other_circle.right:
            # Calculate intersection points between circles and vertical line passing by right edge
            y1, y2 = self.get_intersection_with_vert_line(x_corner)
            y3, y4 = other_circle.get_intersection_with_vert_line(x_corner)
            return self.intersect_point_means_overlap(y1, y2, y3, y4)

        # At this point, circles have no common touching side
        # They are either touching adjacent sides, or opposite side

        # If the center of one of them is inside the rect, they are touching inside the rect
        if self.center_inside_rect or other_circle.center_inside_rect:
            return True

        return self.outside_adjacent_circle_overlap(other_circle, x_corner, y_corner)

class Solution3235_CheckIfTheRectangleCornerIsReachable_Approach1(object):
    def canReachCorner(self, xCorner, yCorner, circles):
        """
        :type xCorner: int
        :type yCorner: int
        :type circles: List[List[int]]
        :rtype: bool
        """

        """
        Pour que ca soit impossible,
        il faut qu'il existe un chemin dans les cercles reliant un côté du rectangle à son côté opposé
        OU
        un chemin dans les cercles reliant le côté du bas au côté gauche
        OU
        un chemin dans les cercles reliant le côté du haut au côté droit

        Donc en gros ca se transforme en DFS pour moi

        Pour ca, les tests initiaux (x-r <= 0, x+r >= xCorner, ...) ne sont pas du tout suffisant
        En réalité il faut check la distance de chaque centre de cercle aux 4 bords pour check les intersections

        Pour ca, on passe en SDF

        # CE NOUVEAU CHECK REND L'ETAPE SUIVANTE INUTILE
        # MAIS avant il faut filtrer tous les cercles qui ne sont pas du tout en intersection avec le rectangle
        # Pour ca, petite SDF
        # Important car le check pour toucher un côté est chiant sinon

        Mais en plus ne suffit pas vraiment car un cercle peut toucher le top mais pas le coin de sortie,
        un autre peut toucher le bord droit mais pas le coin de sortie
        et ces deux cercles peuvent s'overlap en dehors du rectangle
        (ex avec xCorner = 15, yCorner = 15, circles = [[1,99,85],[99,1,85]])
        Dans ce cas là il existe bien un chemin dans les cercles qui passe du bord droit au bord haut mais ce chemin passe par en dehors du rectangle.

        Donc en fait pour la recherche de voisin il faut considérer les intersections entre les cercles et le rectangle.
        Dans ce cas là pour savoir si deux cercles sont connectés DANS le rect, 
        on prend rect INTER cercle1, et on regarde la distance du centre du cercle 2 à cette forme
        Si cette distance est <= alors connexion.

        Et pour ca on peut juste prendre le max des deux SDF
        """
        filtered_circles = []
        for x, y, r in circles:
            c = Circle(x, y, r, xCorner, yCorner)

            if not c.center_inside_rect and c.n_touching_sides == 0:
                # A useless circle
                continue

            if c.touches_problematic_sides():
                return False

            filtered_circles.append(c)

        for i, c in enumerate(filtered_circles):
            for j in range(i):
                c2 = filtered_circles[j]

                if c.overlap_inside_rect(c2, xCorner, yCorner):
                    c.neighbors.append(j)
                    c2.neighbors.append(i)


        visited = set()
        for i in range(len(filtered_circles)):
            if i in visited:
                continue

            bot, left, right, top = False, False, False, False

            stack = [i]
            visited.add(i)

            while stack:
                idx = stack.pop()

                c = filtered_circles[idx]

                bot = bot or c.bot
                top = top or c.top
                left = left or c.left
                right = right or c.right

                if bot and top or left and right or bot and left or top and right:
                    return False

                for other in c.neighbors:
                    if other in visited:
                        continue
                    stack.append(other)
                    visited.add(other)

        return True
```

### 🐍 Python 2: [Python] Best DSU Solution here — [`Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2.py`](./Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2.py)

#### 📝 Explanation

After a lot of pain and corner cases, here is the best DSU solution in Python (most don't pass all cases).  Theory is available [here](https://leetcode.com/problems/check-if-the-rectangle-corner-is-reachable/solutions/5647548/working-solution/).

_Explanation source: [original post](https://leetcode.com/problems/check-if-the-rectangle-corner-is-reachable/solutions/6531064/)_

```python
class Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2:
    def canReachCorner(self, X: int, Y: int, circles: List[List[int]]) -> bool:
        N = len(circles)
        # Node N: left/top (x=0, y=Y)
        # Node N+1: right/bot (x=X, y=0)
        dsu = DSU(N + 2)

        def inter_circles(x1, y1, r1, x2, y2, r2) -> bool:
            # True iff circles have an intersection strictly inside the rectangle.
            d = hypot(x2 - x1, y2 - y1)
            if d == 0 or d < abs(r1 - r2) or d > r1 + r2:
                return 0

            a = (r1**2 - r2**2 + d**2) / (2 * d)
            h = sqrt(r1**2 - a**2)
            x = x1 + a * (x2 - x1) / d
            y = y1 + a * (y2 - y1) / d
            dx = h * (y2 - y1) / d
            dy = h * (x2 - x1) / d
            return 0 < x-dx < X and 0 < y+dy < Y or 0 < x+dx < X and 0 < y-dy < Y

        def inter_circle_seg(xc, yc, rc, x1, y1, x2, y2) -> bool:
            if x1 == x2:
                return (xc - x1)**2 + (yc - min(yc, Y))**2 <= rc**2
            return (xc - min(xc, X))**2 + (yc - y1)**2 <= rc**2

        for i, (x1, y1, r1) in enumerate(circles):
            for j in range(i + 1, N):
                x2, y2, r2 = circles[j]
                if inter_circles(x1, y1, r1, x2, y2, r2):
                    dsu.union(i, j)

            if inter_circle_seg(x1, y1, r1, 0, 0, 0, Y):
                dsu.union(i, N)
            if inter_circle_seg(x1, y1, r1, 0, Y, X, Y):
                dsu.union(i, N)
            if inter_circle_seg(x1, y1, r1, 0, 0, X, 0):
                dsu.union(i, N + 1)
            if inter_circle_seg(x1, y1, r1, X, 0, X, Y):
                dsu.union(i, N + 1)

        return dsu.find(N) != dsu.find(N + 1)

class DSU:
    def __init__(self, N: int):
        self.par = list(range(N))
        self.sz = [1] * N

    def find(self, x: int) -> int:
        if self.par[x] != x:
            self.par[x] = self.find(self.par[x])
        return self.par[x]

    def union(self, x: int, y: int) -> bool:
        xr, yr = self.find(x), self.find(y)
        if xr == yr:
            return False
        if self.sz[xr] < self.sz[yr]:
            xr, yr = yr, xr
        self.par[yr] = xr
        self.sz[xr] += self.sz[yr]
        return True

    def size(self, x: int) -> int:
        return self.sz[self.find(x)]
```
