[← Back to Trees & Tries](../../README.md)

# 🧩 #732 — My Calendar III (Python)

## 📖 Problem Statement

A `k`-booking happens when `k` events have some non-empty intersection (i.e., there is some time that is common to all `k` events.)

You are given some events `[startTime, endTime)`, after each given event, return an integer `k` representing the maximum `k`-booking between all the previous events.

Implement the `MyCalendarThree` class:

  * `MyCalendarThree()` Initializes the object.
  * `int book(int startTime, int endTime)` Returns an integer `k` representing the largest integer such that there exists a `k`-booking in the calendar.



**Example 1:**
    
    
    **Input**
    ["MyCalendarThree", "book", "book", "book", "book", "book", "book"]
    [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]
    **Output**
    [null, 1, 1, 2, 3, 3, 3]
    
    **Explanation**
    MyCalendarThree myCalendarThree = new MyCalendarThree();
    myCalendarThree.book(10, 20); // return 1
    myCalendarThree.book(50, 60); // return 1
    myCalendarThree.book(10, 40); // return 2
    myCalendarThree.book(5, 15); // return 3
    myCalendarThree.book(5, 10); // return 3
    myCalendarThree.book(25, 55); // return 3
    
    

**Constraints:**

  * `0 <= startTime < endTime <= 10^9`
  * At most `400` calls will be made to `book`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0732_MyCalendarIii_Approach1_test.py`](../../../../../../test/python/trees/lc_0732_my_calendar_iii/Solution0732_MyCalendarIii_Approach1_test.py) · [`Solution0732_MyCalendarIii_Approach2_test.py`](../../../../../../test/python/trees/lc_0732_my_calendar_iii/Solution0732_MyCalendarIii_Approach2_test.py)

### 🐍 Python 1: Dynamic Segment Tree + Lazy Propagation | Beats 97% | Python — [`Solution0732_MyCalendarIii_Approach1.py`](./Solution0732_MyCalendarIii_Approach1.py)

#### 📝 Explanation

This builds directly on top of [my solution for LC#731: My Calendar II](https://leetcode.com/problems/my-calendar-ii/solutions/7591447/dynamic-segment-tree-lazy-propagation-py-dvn0/).

Data Structure + core implementation remains unchanged: **dynamic segment tree with lazy propagation** supporting:

- **Range increment updates** (+1 per booking)
- **Range maximum tracking**

**What changes from Part II?**

- In LC#731, we **rejected** a booking if overlap ≥ 2.
-  Here, we **never reject**.
- We simply return the maximum overlap after inserting the booking.
- Also, I have commented out `rangeQuery` method since it is not required for this part.

Since the root node represents the entire range:

$$
[0, 10^9)
$$

and each node stores the maximum overlap in its segment,

$$
\text{root.max\_val}
$$

always stores the global maximum number of concurrent bookings.

So for each booking op:

1. Perform range update on $$[startTime, endTime - 1]$$.
2. Return `root.max_val`.

No pre-query overlap checks are required (unlike parts 1 and 2).

**Complexity**

- **Time complexity:**

  $$ O(\log X) $$ per booking operation, where $$ X = 10^9 $$ (as per constraints).

  The implicit segment tree is built over the fixed coordinate domain:

  $$ [0, 10^9) $$

  Its height is bounded by:

  $$ \log_2(10^9) \approx 30 $$

  Hence, each booking performs at most ~30 recursive steps.

  So effectively:

  $$ O(\log(10^9)) \approx O(30) $$ per booking op.

- **Space complexity:**

  $$ O(N \log X) $$, where $$ N $$ is the number of booking operations.

  Each booking may create up to $$ O(\log X) $$ new nodes in the dynamic segment tree.

  Since $$ \log(10^9) \approx 30 $$, in practice:

  $$ \approx O(30N) $$

  However, the formal bound remains:

  $$ O(N \log X) $$

_Explanation source: [original post](https://leetcode.com/problems/my-calendar-iii/solutions/7593300/)_

```python
class Node:
    def __init__(self):
        self.left = None
        self.right = None
        self.max_val = 0
        self.lazy = 0

class SegmentTree:
    def __init__(self):
        self.low = 0
        self.high = 10 ** 9 - 1
        self.root = Node()

    def propagateDown(self, node):
        if node.lazy:
            if not node.left:
                node.left = Node()
            if not node.right:
                node.right = Node()

            node.left.max_val += node.lazy
            node.left.lazy += node.lazy

            node.right.max_val += node.lazy
            node.right.lazy += node.lazy

            node.lazy = 0

    def updateTree(self, node, l, r, start, end):
        if start > r or end < l:
            return

        if start <= l and r <= end:
            node.max_val += 1
            node.lazy += 1
            return

        self.propagateDown(node)

        mid = (l + r) // 2

        if not node.left:
            node.left = Node()
        if not node.right:
            node.right = Node()

        self.updateTree(node.left, l, mid, start, end)
        self.updateTree(node.right, mid + 1, r, start, end)

        node.max_val = max(node.left.max_val, node.right.max_val)

    # commented out the below method since it is unused for this part
    # def rangeQuery(self, node, l, r, start, end):
    #     if not node:
    #         return 0

    #     if start > r or end < l:
    #         return 0

    #     if start <= l and r <= end:
    #         return node.max_val

    #     self.propagateDown(node)

    #     mid = (l + r) // 2

    #     return max(self.rangeQuery(node.left, l, mid, start, end), self.rangeQuery(node.right, mid + 1, r, start, end))


class MyCalendarThree:

    def __init__(self):
        self.segmentTree = SegmentTree()

    def book(self, startTime: int, endTime: int) -> int:

        self.segmentTree.updateTree(self.segmentTree.root, self.segmentTree.low, self.segmentTree.high, startTime, endTime - 1)
        return self.segmentTree.root.max_val



# Your MyCalendarThree object will be instantiated and called as such:
# obj = MyCalendarThree()
# param_1 = obj.book(startTime,endTime)
```

### 🐍 Python 2: Infinite Concurrency: Solving My Calendar III via a Sparse Haar Wavelet Transform — [`Solution0732_MyCalendarIii_Approach2.py`](./Solution0732_MyCalendarIii_Approach2.py)

#### 📝 Explanation

**Intuition**

When extending calendar scheduling to an arbitrary $K$-booking limit, standard combinatorial interval checking suffers from a massive performance bottleneck. Scaling up to tracking quadruple, quintuple, or $N$-fold overlaps forces an explosion of conditional checking logic.

To bypass this entirely, we can look at the calendar timeline through the lens of digital signal processing (DSP). An event over the half-open interval $[start, end)$ can be modeled as a **rectangular pulse function** (a boxcar function) injected into a continuous timeline waveform $f(t)$

Finding the maximum concurrency $K$ across the timeline simplifies into finding the absolute global peak of this wave. By decomposing this signal using a **Dynamic Sparse Haar Wavelet Transform**, we can track this peak with 100% mathematical determinism.

**The Core Architecture: The Sparse Haar Wavelet Tree**

A standard Discrete Wavelet Transform (DWT) typically requires a fixed-size array across the entire time domain. Because our time coordinates scale up to $10^9$, a dense array would trigger an immediate Memory Limit Exceeded (MLE) failure.

To solve this, we implement a **Dynamic Dyadic Haar Matrix** (a Sparse Wavelet Tree). Each node in this system covers a specific dyadic time interval $[L, R]$ and tracks two exact parameters:

- **The Wavelet Approximation Vector** (`lazy`): Representing the smooth, low-frequency trend baseline uniform across the whole range.
- T**he Wavelet Detail Peak** (`max_k`): Capturing the high-frequency local peak energy amplitude achievable inside that specific spatial slice.

Nodes are generated dynamically on the fly only when a signal edge is detected, keeping the memory footprint strictly bounded by the number of active bookings.

**Complexity & Operational Performance**

- Time Complexity: $\mathcal{O}(\log(\text{DOMAIN\_MAX}))$ per query. Because the domain bounds are strictly fixed ($10^9$), $\log_2(10^9) \approx 30$. Every single event injection will execute at most $\approx 60$ structural node operations, guaranteeing a completely flat, predictable sub-millisecond execution pipeline.
- **Space Complexity**: $\mathcal{O}(N \log(\text{DOMAIN\_MAX}))$ where $N$ is the number of booked intervals. The tree grows linearly and compactly with the data stream, preventing memory spikes.
- **Complete Independence from $K$**: This framework completely flattens the dimension of concurrency. It does not matter if a section is double-booked, triple-booked, or 500-times booked—the math remains exactly the same, reading the peak amplitude of the wave directly from the root of the tree rather than managing complex intersection permutations.

_Explanation source: [original post](https://leetcode.com/problems/my-calendar-iii/solutions/8302997/)_

```python
class WaveletNode:
    def __init__(self):
        # The internal maximum signal amplitude (Detail Peak)
        self.max_k = 0
        # The uniform offset shift vector (Approximation Coefficient)
        self.lazy = 0
        # Multi-resolution child paths
        self.left = None
        self.right = None

class DynamicWaveletCalendar:
    def __init__(self):
        # Cover the entire possible timeline domain [0, 10^9] deterministically
        self.root = WaveletNode()
        self.DOMAIN_MAX = 10**9

    def update_signal(self, node: WaveletNode, start: int, end: int, l: int, r: int, val: int):
        """
        Injects a localized rectangular pulse into the wavelet domain.
        Coordinates are exact integers, ensuring absolute mathematical determinism.
        """
        # Case 1: The rectangular pulse completely covers this node's timeline slice
        if l <= start and end <= r:
            node.max_k += val
            node.lazy += val  # Accumulate into the low-frequency approximation coefficient
            return

        # Dynamically spawn sub-resolution detail channels on a dyadic split
        mid = (start + end) // 2
        if node.left is None:
            node.left = WaveletNode()
        if node.right is None:
            node.right = WaveletNode()

        # Deterministically push the low-frequency approximation down before processing details
        if node.lazy != 0:
            node.left.max_k += node.lazy
            node.left.lazy += node.lazy
            node.right.max_k += node.lazy
            node.right.lazy += node.lazy
            node.lazy = 0  # Consumed and localized

        # Route the pulse signal edges down the multi-resolution paths
        if l <= mid:
            self.update_signal(node.left, start, mid, l, min(mid, r), val)
        if r > mid:
            self.update_signal(node.right, mid + 1, end, max(mid + 1, l), r, val)

        # Synthesize the parent node state from the sub-resolution max peaks
        node.max_k = max(node.left.max_k, node.right.max_k)

class MultiGridSweepCalendar:
    def __init__(self, max_capacity: int = 400):
        # Scale block sizes appropriately based on maximum query parameters
        self.block_size = int(math.isqrt(max_capacity * 2)) + 1

        # Fine Layer: Each block holds a list of [timestamp, delta] pairs
        self.fine_blocks = [[]]

        # Coarse Layer: [block_total_delta, block_internal_max_k, block_max_time]
        self.coarse_summaries = [[0, 0, float('-inf')]]

    def _insert_point(self, time: int, delta: int):
        """Inserts a single coordinate point into the multi-grid and maintains sorting."""
        num_blocks = len(self.fine_blocks)
        target_block = -1

        # Find the appropriate spatial block based on timeline boundaries
        for b in range(num_blocks):
            if time <= self.coarse_summaries[b][2] or b == num_blocks - 1:
                target_block = b
                break

        block = self.fine_blocks[target_block]

        # Locate exact sorted insertion index inside the Fine block
        idx = bisect_left(block, [time, float('-inf')])

        # Coordinate Consolidation: If time already exists, combine the delta signals
        if idx < len(block) and block[idx][0] == time:
            block[idx][1] += delta
            if block[idx][1] == 0:
                block.pop(idx)  # Prune zero-energy coordinates to keep things sparse
        else:
            block.insert(idx, [time, delta])

        # If the block bursts past geometric limits, split it to maintain balance
        if len(block) > self.block_size * 2:
            mid = len(block) // 2
            left_half = block[:mid]
            right_half = block[mid:]

            self.fine_blocks[target_block] = left_half
            self.fine_blocks.insert(target_block + 1, right_half)

            # Allocate space for the new summary block
            self.coarse_summaries.insert(target_block + 1, [0, 0, float('-inf')])

            self._recompute_block_metadata(target_block)
            self._recompute_block_metadata(target_block + 1)
        else:
            self._recompute_block_metadata(target_block)

    def _recompute_block_metadata(self, b: int):
        """Local synchronization: Updates summary statistics for a single mutated block."""
        block = self.fine_blocks[b]
        if not block:
            self.coarse_summaries[b] = [0, 0, float('-inf')]
            return

        total_delta = 0
        internal_max_k = 0
        running = 0

        # Single flat sweep across the localized fine block chunk
        for time, delta in block:
            total_delta += delta
            running += delta
            if running > internal_max_k:
                internal_max_k = running

        self.coarse_summaries[b] = [total_delta, internal_max_k, block[-1][0]]

    def add_event_and_get_max_k(self, start: int, end: int) -> int:
        # Inject the +1 and -1 boundary signals into the multi-grid
        self._insert_point(start, 1)
        self._insert_point(end, -1)

        global_max_k = 0
        running_offset = 0

        # --- GLOBAL COARSE GRID SWEEP ---
        # Evaluate total structural energy peaks across all blocks in O(√N)
        for b in range(len(self.fine_blocks)):
            total_delta, internal_max_k, _ = self.coarse_summaries[b]

            # The peak inside this block is its internal peak riding on the historical offset
            peak_in_block = running_offset + internal_max_k
            if peak_in_block > global_max_k:
                global_max_k = peak_in_block

            # Accumulate the offset to pass down to the subsequent chronological block
            running_offset += total_delta

        return global_max_k

class MyCalendarThree:

    def __init__(self):
        # Maximum expected calls is 400
        self.wavelet_engine = DynamicWaveletCalendar()     

    def book(self, startTime: int, endTime: int) -> int:
        # Inject a localized step function (+1) into the timeline matrix.
        # The half-open interval [startTime, endTime) maps exactly to [startTime, endTime - 1]
        self.wavelet_engine.update_signal(
            self.wavelet_engine.root, 
            0, 
            self.wavelet_engine.DOMAIN_MAX, 
            startTime, 
            endTime - 1, 
            1
        )

        # The root node always holds the absolute global peak energy amplitude (K)
        return self.wavelet_engine.root.max_k       


# Your MyCalendarThree object will be instantiated and called as such:
# obj = MyCalendarThree()
# param_1 = obj.book(startTime,endTime)
```
