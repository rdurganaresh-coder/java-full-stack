[← Back to Trees & Tries](../../README.md)

# 🧩 #218 — The Skyline Problem (Python)

## 📖 Problem Statement

A city's **skyline** is the outer contour of the silhouette formed by all the buildings in that city when viewed from a distance. Given the locations and heights of all the buildings, return _the**skyline** formed by these buildings collectively_.

The geometric information of each building is given in the array `buildings` where `buildings[i] = [left_i, right_i, height_i]`:

  * `left_i` is the x coordinate of the left edge of the `i^th` building.
  * `right_i` is the x coordinate of the right edge of the `i^th` building.
  * `height_i` is the height of the `i^th` building.



You may assume all buildings are perfect rectangles grounded on an absolutely flat surface at height `0`.

The **skyline** should be represented as a list of "key points" **sorted by their x-coordinate** in the form `[[x_1,y_1],[x_2,y_2],...]`. Each key point is the left endpoint of some horizontal segment in the skyline except the last point in the list, which always has a y-coordinate `0` and is used to mark the skyline's termination where the rightmost building ends. Any ground between the leftmost and rightmost buildings should be part of the skyline's contour.

**Note:** There must be no consecutive horizontal lines of equal height in the output skyline. For instance, `[...,[2 3],[4 5],[7 5],[11 5],[12 7],...]` is not acceptable; the three lines of height 5 should be merged into one in the final output as such: `[...,[2 3],[4 5],[12 7],...]`

**Example 1:**

![](../java/images/lc_0218_the_skyline_problem_img1.jpg)
    
    
    **Input:** buildings = [[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]
    **Output:** [[2,10],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]]
    **Explanation:**
    Figure A shows the buildings of the input.
    Figure B shows the skyline formed by those buildings. The red points in figure B represent the key points in the output list.
    

**Example 2:**
    
    
    **Input:** buildings = [[0,2,3],[2,5,3]]
    **Output:** [[0,3],[5,0]]
    

**Constraints:**

  * `1 <= buildings.length <= 10^4`
  * `0 <= left_i < right_i <= 2^31 - 1`
  * `1 <= height_i <= 2^31 - 1`
  * `buildings` is sorted by `left_i` in non-decreasing order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0218_TheSkylineProblem_test.py`](../../../../../../test/python/trees/lc_0218_the_skyline_problem/Solution0218_TheSkylineProblem_test.py)

### 🐍 Python 1: Best Visual Explanation — [`Solution0218_TheSkylineProblem.py`](./Solution0218_TheSkylineProblem.py)

#### 📝 Explanation

**1. The Goal**

We are given a list of buildings, represented as triplets `[Left, Right, Height]`. Our task is to output the **Skyline**.

**The Key Insight:**
If you look closely at the skyline, you'll notice it doesn't change randomly. It is composed of horizontal lines that only shift at specific -coordinates.
The skyline shape **only** changes at the exact edges of the buildings:

1. **Start Edge:** A building starts (The skyline might jump UP).
2. **End Edge:** A building ends (The skyline might drop DOWN).

**2. The Strategy**

Instead of trying to merge rectangles geometrically (which is messy and prone to edge-case bugs), imagine a vertical line sweeping across the city from Left  Right.

**The Core Logic:**
As our scanner moves, it encounters two types of "Events":

1. **Start Event:** A building enters the scanner. We add its height to our "active" list.
2. **End Event:** A building leaves the scanner. We remove its height from our "active" list.

**The Data Structure: Max Heap**
At any point , we might be standing inside 10 overlapping buildings. To draw the skyline, we only need the **tallest** one.

* **List:** Scanning a list to find the max takes . Too slow.
* **Max Heap:** Gives us the maximum value in . Perfect.

**3. The Three Critical Tricks**

The logic of the "Vertical Scanner" is simple, but the implementation is famous for being a bug factory. We avoid bugs by using three specific data transformations.

**Trick A: The "Event" Transformation**

Computers struggle to process overlapping rectangles simultaneously. They are much better at processing a single stream of points.

* **The Shift:** We do not iterate through "buildings." We iterate through **"Events."**
* Every building `[L, R, H]` is split into two separate entities:
1. **Enter Event:** At `x = L`, introduce height `H`.
2. **Leave Event:** At `x = R`, remove height `H`.

---

**Trick B: The "Negative Height" Sorting Hack**

This is the most clever part of the algorithm. We sort all events by `x`. But what if two events happen at the **exact same** `x`?

* *Example:* Building A ends at `x=5`, and Building B starts at `x=5`.
* If we process the **End** first: The skyline drops to 0, then jumps back up. **Result:** A gap in the roof (Bug).
* If we process the **Start** first: The height stays high. **Result:** A continuous roof (Correct).

**The Fix:** We encode the type of event directly into the height.

* **Start Event:** Store height as **negative** `(x, -H)`.
* **End Event:** Store height as **positive** `(x, H)`.

**Why this works:** Python sorts tuples element-by-element.

1. **Start vs. End:** `-10` comes before `10`. We always "build" before we "destroy." (Prevents gaps).
2. **Tall Start vs. Short Start:** `-10` comes before `-5`. We process the tallest building first. (Skyline jumps immediately to peak).

---

**Trick C: The "Lazy" Removal**

We need to remove a building when it ends. But standard Heaps (`heapq`) cannot remove an item from the middle efficiently (O(N)). If we use `heap.remove()`, we may get Time Limit Exceeded.

**The Strategy:**

1. **Don't search:** When a building ends, don't hunt for it in the heap.
2. **Mark it:** Just write its height in a "Delete Later" notebook (a Hash Map).
3. **Clean the Top:** Before checking the max height, look at the top of the heap. Is that building in our notebook?
* **Yes:** Pop it immediately. (It's dead garbage blocking our view).
* **No:** Stop. The top is valid.

**4. The Code**

The code structure directly mirrors the "Scanner" logic we just designed. We break it into three distinct phases to keep it readable.

_Explanation source: [original post](https://leetcode.com/problems/the-skyline-problem/solutions/7587032/)_

```python
import heapq

class Solution0218_TheSkylineProblem:
    def getSkyline(self, buildings: List[List[int]]) -> List[List[int]]:

        # --- PART 1: PRE-PROCESSING (The Event Transformation) ---
        # Turn rectangles into a sorted timeline of events.
        events = []
        for L, R, H in buildings:
            # Trick B: Use negative height for Starts to ensure they process first
            events.append((L, -H)) 
            events.append((R, H))  

        # Sort by x, then by height
        events.sort()

        # --- PART 2: THE SCANNER STATE ---
        result = []
        live_buildings = [0]       # Max-Heap (stores -height). Init with ground (0).
        past_buildings = {}        # Trick C: The "Lazy Removal" Notebook.
        prev_max = 0               # To track changes.

        # --- PART 3: THE SWEEP ---
        for x, h in events:

            # A. EVENT HANDLING
            if h < 0:
                # Start Event: Add building to the pile
                heapq.heappush(live_buildings, h)
            else:
                # End Event: Mark building for removal later
                # We can't remove from the middle of the heap, so we just log it.
                # Note: 'h' is positive here, but the heap stores negative '-h'.
                val_to_remove = -h
                past_buildings[val_to_remove] = past_buildings.get(val_to_remove, 0) + 1

            # B. CLEANUP (The "Lazy" Loop)
            # Remove "dead" buildings ONLY if they are blocking the top view.
            while live_buildings[0] in past_buildings:
                top = live_buildings[0]
                heapq.heappop(live_buildings) # Physical removal happens here

                past_buildings[top] -= 1
                if past_buildings[top] == 0:
                    del past_buildings[top]

            # C. RECORD SNAPSHOT
            # The skyline height is ALWAYS the top of the heap.
            curr_max = -live_buildings[0]

            if curr_max != prev_max:
                result.append([x, curr_max])
                prev_max = curr_max

        return result
```
