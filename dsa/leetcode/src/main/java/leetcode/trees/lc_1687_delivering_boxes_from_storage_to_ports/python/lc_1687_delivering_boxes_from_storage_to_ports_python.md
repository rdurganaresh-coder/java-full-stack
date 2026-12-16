[← Back to Trees & Tries](../../README.md)

# 🧩 #1687 — Delivering Boxes from Storage to Ports (Python)

## 📖 Problem Statement

You have the task of delivering some boxes from storage to their ports using only one ship. However, this ship has a **limit** on the **number of boxes** and the **total weight** that it can carry.

You are given an array `boxes`, where `boxes[i] = [ports_​​i​, weight_i]`, and three integers `portsCount`, `maxBoxes`, and `maxWeight`.

  * `ports_​​i` is the port where you need to deliver the `i^th` box and `weights_i` is the weight of the `i^th` box.
  * `portsCount` is the number of ports.
  * `maxBoxes` and `maxWeight` are the respective box and weight limits of the ship.



The boxes need to be delivered **in the order they are given**. The ship will follow these steps:

  * The ship will take some number of boxes from the `boxes` queue, not violating the `maxBoxes` and `maxWeight` constraints.
  * For each loaded box **in order** , the ship will make a **trip** to the port the box needs to be delivered to and deliver it. If the ship is already at the correct port, no **trip** is needed, and the box can immediately be delivered.
  * The ship then makes a return **trip** to storage to take more boxes from the queue.



The ship must end at storage after all the boxes have been delivered.

Return _the**minimum** number of **trips** the ship needs to make to deliver all boxes to their respective ports._

**Example 1:**
    
    
    **Input:** boxes = [[1,1],[2,1],[1,1]], portsCount = 2, maxBoxes = 3, maxWeight = 3
    **Output:** 4
    **Explanation:** The optimal strategy is as follows: 
    - The ship takes all the boxes in the queue, goes to port 1, then port 2, then port 1 again, then returns to storage. 4 trips.
    So the total number of trips is 4.
    Note that the first and third boxes cannot be delivered together because the boxes need to be delivered in order (i.e. the second box needs to be delivered at port 2 before the third box).
    

**Example 2:**
    
    
    **Input:** boxes = [[1,2],[3,3],[3,1],[3,1],[2,4]], portsCount = 3, maxBoxes = 3, maxWeight = 6
    **Output:** 6
    **Explanation:** The optimal strategy is as follows: 
    - The ship takes the first box, goes to port 1, then returns to storage. 2 trips.
    - The ship takes the second, third and fourth boxes, goes to port 3, then returns to storage. 2 trips.
    - The ship takes the fifth box, goes to port 2, then returns to storage. 2 trips.
    So the total number of trips is 2 + 2 + 2 = 6.
    

**Example 3:**
    
    
    **Input:** boxes = [[1,4],[1,2],[2,1],[2,1],[3,2],[3,4]], portsCount = 3, maxBoxes = 6, maxWeight = 7
    **Output:** 6
    **Explanation:** The optimal strategy is as follows:
    - The ship takes the first and second boxes, goes to port 1, then returns to storage. 2 trips.
    - The ship takes the third and fourth boxes, goes to port 2, then returns to storage. 2 trips.
    - The ship takes the fifth and sixth boxes, goes to port 3, then returns to storage. 2 trips.
    So the total number of trips is 2 + 2 + 2 = 6.
    

**Constraints:**

  * `1 <= boxes.length <= 10^5`
  * `1 <= portsCount, maxBoxes, maxWeight <= 10^5`
  * `1 <= ports_​​i <= portsCount`
  * `1 <= weights_i <= maxWeight`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1687_DeliveringBoxesFromStorageToPorts_Approach1_test.py`](../../../../../../test/python/trees/lc_1687_delivering_boxes_from_storage_to_ports/Solution1687_DeliveringBoxesFromStorageToPorts_Approach1_test.py) · [`Solution1687_DeliveringBoxesFromStorageToPorts_Approach2_test.py`](../../../../../../test/python/trees/lc_1687_delivering_boxes_from_storage_to_ports/Solution1687_DeliveringBoxesFromStorageToPorts_Approach2_test.py)

### 🐍 Python 1: Delivering Boxes from Storage to Ports — DP & Sliding Window Optimization for Logistics Scheduling. — [`Solution1687_DeliveringBoxesFromStorageToPorts_Approach1.py`](./Solution1687_DeliveringBoxesFromStorageToPorts_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/solutions/8127913/)_

```python
from collections import deque

class Solution1687_DeliveringBoxesFromStorageToPorts_Approach1:
    def boxDelivering(self, boxes: list[list[int]], portsCount: int, maxBoxes: int, maxWeight: int) -> int:
        n = len(boxes)
        ports = [0]*(n+1)
        weights = [0]*(n+1)
        for i,(p,w) in enumerate(boxes,1):
            ports[i] = p
            weights[i] = w
        prefixWeights = [0]*(n+1)
        for i in range(1,n+1):
            prefixWeights[i] = prefixWeights[i-1] + weights[i]
        portsCnt = [0]*(n+2)
        for i in range(2,n+1):
            portsCnt[i] = portsCnt[i-1] + (ports[i]!=ports[i-1])
        portsCnt[n+1] = portsCnt[n]
        dp = [0]*(n+1)
        queue = deque([0])
        left = 0
        for i in range(1,n+1):
            while i - left > maxBoxes or prefixWeights[i] - prefixWeights[left] > maxWeight:
                if queue and queue[0] == left:
                    queue.popleft()
                left += 1
            dp[i] = 2 + portsCnt[i] + (dp[queue[0]]-portsCnt[queue[0]+1])
            idx = dp[i]-portsCnt[i+1]
            while queue and (dp[queue[-1]]-portsCnt[queue[-1]+1])>=idx:
                queue.pop()
            queue.append(i)
        return dp[n]
```

### 🐍 Python 2: [Python3] - O(N^2) -> O(N) Reduction — [`Solution1687_DeliveringBoxesFromStorageToPorts_Approach2.py`](./Solution1687_DeliveringBoxesFromStorageToPorts_Approach2.py)

#### 📝 Explanation

**Intuition**

Suppose we're already aware of the quadratic dynamic programming solution:

Define the following:
$min\_trips(i)$ = minimum trips needed when starting at storage, handling all boxes from index i and onwards, and returning back to storage.

$trips\_needed(i, j)$ = Suppose you're at storage and know you navigate to $port[i], port[i + 1], ..., port[j - 1], port[j]$
and back at storage. then how many trips are needed?

Then the following recurrence can be used to solve $min\_trips$:

$$$\begin{cases}
min\_trips(i) = 0 & i = N \\
min\_trips(i) = min(trips\_needed(i, j) + min\_trips(j + 1))& otherwise \\
\end{cases}$$$

Where the following must be true of $i \leq j \leq N - 1$:
$$$\begin{aligned}j - i + 1 & \leq maxBoxes \\\sum_{k=i}^{j}boxes[k][1] & \leq maxWeight \end{aligned}$$$

And the goal is to return $min\_trips(0)$.

**Optimization Ideas**

The main goal is to minimize the number of $j$'s that we have to search AND be able to support $trips\_needed(i, j)$ efficiently.

**Observation 1**

$trips\_needed(i, j) \leq trips\_needed(i, k)$ for any fixed $i$ and $j < k$.

This is somewhat clear if one implements $min\_trips$ in a brute force way:

Note the $+2$ is needed to account for leaving storage to $ports[i]$ and returning from $ports[j]$.

This can be used to justify the next observation.

**Observation 2**

Suppose we have:
$min\_trips(j) \leq min\_trips(k) $ where $j < k$.

Then for $i < j$ we can always prefer using $min\_trips(j)$ over $min\_trips(k)$, because the actual number of trips starting from $i$ is satisfies:
$trips\_needed(i, j - 1) + min\_trips(j) \leq trips\_needed(i, k - 1) + min\_trips(k)$.

This is crucial because it suggests we can independently store $min\_trips(j)$ without the $trips\_needed$ adjustment term and greedily store them in descending order in increasing $j$, as we iterate $i$ leftwards. This suggests the use of a monotonic deque.

Note that pushing new entries $i$ into the deque needs to satisfy the monotonic deque property (clear worser candidates from the left) while evicting the rightmost entry $j$ from the deque is done by comparing the number of boxes in the deque ($i$ to $j$ inclusive) and the total weight of boxes used in it ($\sum_{k = i}^{j}boxes[k][1]$).

**Observation 3**

Now that we can determine the optimal $j$ to be paired with each $i$ efficiently, we need to be able to query $trips\_needed(i, j)$ quickly.

This can be done by grouping consecutive ports into groups, and just identifying how many groups one must jump through from $ports[i]$ to $ports[j]$:

We can work with the toy example to determine an approach:

An efficient implementation for grouping can be done in linear time and the queries will be $O(1)$, as needed.

**Putting Together**

With the optimization ideas we can come up with a general outline.

1. Do some preprocessing so that `trips_needed` can be done efficiently along with weight lookup on the monotonic deque
2. Set up variables (`min_trips`, `avail_indices` for the deque, for example)
3. Iterate from right to left (use index `i`)
    - Remove invalid indices on the right of the deque due to `maxBoxes` or `maxWeight` constraint
    - push `i` into the deque on the left, ensuring the monotonic deque property
    - `min_trips[i]` can now be calculated efficiently by taking the rightmost index in the deque
4. Return `min_trips[0]`

_Explanation source: [original post](https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/solutions/7591433/)_

```python
from collections import deque
class Solution1687_DeliveringBoxesFromStorageToPorts_Approach2:
    def boxDelivering(self, boxes: List[List[int]], portsCount: int, maxBoxes: int, maxWeight: int) -> int:
        if not boxes:
            return 0

        self.setup(boxes)
        N = len(boxes)
        # min_trips[i] = suppose you must handle boxes[i:] and you're at storage. what's the minimum cost needed
        # to go from storage, handle the rest of the boxes, and navigate back?
        min_trips = [0] * (N + 1)
        # left->right: indices in increasing order (push new indices at left), evict oldest indices from right
        # and satisfy trips_needed(i, j) + min_trips[j+1] to be increasing (so that oldest is minimal)
        avail_indices = deque()
        for i in range(N - 1, -1, -1):
            while avail_indices:
                # j in avail_indices means "navigate to i_port, port at index j inclusive => j - i_port + 1 inclusive"
                j = avail_indices[-1]
                if (
                    self.get_weight(i, j) > maxWeight or # total weight in the window above threshold
                    (j - i + 1 > maxBoxes) # too many boxes in window
                ):
                    avail_indices.pop()
                else:
                    break

            # ensure monotonic stack property
            # baseline: storage -> deliver box[i] -> back -> handle box[i+1:]
            baseline_cost = 2 + min_trips[i + 1]
            while avail_indices:
                j = avail_indices[0]
                t_needed = self.get_trips_needed(i, j)
                curr_cost = t_needed + min_trips[j + 1]
                if baseline_cost <= curr_cost:
                    # t_needed + min_trips[j + 1] will only increase from now => evict
                    avail_indices.popleft()
                else:
                    # larger, so property is ensured
                    break

            avail_indices.appendleft(i)
            best_i = avail_indices[-1]
            min_trips[i] = self.get_trips_needed(i, best_i) + min_trips[best_i + 1]

        return min_trips[0]

    def get_trips_needed(self, i, j):
        '''
        Suppose you are at storage and know in a cycle you travel to:
        storage -> port[i] -> port[i + 1] -> ... -> port[j - 1] -> port[j] -> storage.

        What is the total number of trips needed? Must be answerable in better than linear time.
        '''
        # assume you're at port[i] and start counting, do adjustment at end
        grp_i, grp_j = self._port_to_group[i], self._port_to_group[j]
        # the math is that if you transition between groups, which is just a subtraction
        # e.g grp 3 -> grp 5 means: grp 3 -> grp 4 -> grp 5
        cnt = grp_j - grp_i
        # +2 for to port[i] and port[j] to storage
        return 2 + cnt


    def get_weight(self, i, j):
        '''
        What is the total weight of all boxes from indices i to j inclusive?

        Need to answer in better than linear time
        '''
        res = self._pre_weights[j]
        if i > 0:
            res -= self._pre_weights[i - 1]

        return res

    def setup(self, box_infos):
        '''
        Preprocessing on box_infos s.t get_trips_needed and get_weight meet runtime requirements.
        '''
        N = len(box_infos)
        # trip counter can be done by mapping consecutive ports into a single group,
        # and then doing group arithmetic.
        # e.g [0-4]: 0; [5-7]: 1; [8-20]: 2. So if you request port 2 to port 6, then you start at group 0, transition to group 1 for a single trip.
        port_to_group = [0] * N
        curr_max_group = 0
        prev_port_val = box_infos[0][0]        
        # weight helper can be performed with prefix sums
        pre_weights = [0] * N
        pre_weights[0] = box_infos[0][1]
        for i, (port, wt) in enumerate(box_infos[1:], start = 1):
            # handle ports
            if port == prev_port_val:
                port_to_group[i] = curr_max_group
            else:
                curr_max_group += 1
                port_to_group[i] = curr_max_group
                prev_port_val = port

            # handle weights
            pre_weights[i] = pre_weights[i - 1] + wt

        self._pre_weights = pre_weights
        self._port_to_group = port_to_group
        return
```
