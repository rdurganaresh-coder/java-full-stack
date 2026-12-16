[← Back to Trees & Tries](../../README.md)

# 🧩 #2276 — Count Integers in Intervals (Python)

## 📖 Problem Statement

Given an **empty** set of intervals, implement a data structure that can:

  * **Add** an interval to the set of intervals.
  * **Count** the number of integers that are present in **at least one** interval.



Implement the `CountIntervals` class:

  * `CountIntervals()` Initializes the object with an empty set of intervals.
  * `void add(int left, int right)` Adds the interval `[left, right]` to the set of intervals.
  * `int count()` Returns the number of integers that are present in **at least one** interval.



**Note** that an interval `[left, right]` denotes all the integers `x` where `left <= x <= right`.

**Example 1:**
    
    
    **Input**
    ["CountIntervals", "add", "add", "count", "add", "count"]
    [[], [2, 3], [7, 10], [], [5, 8], []]
    **Output**
    [null, null, null, 6, null, 8]
    
    **Explanation**
    CountIntervals countIntervals = new CountIntervals(); // initialize the object with an empty set of intervals. 
    countIntervals.add(2, 3);  // add [2, 3] to the set of intervals.
    countIntervals.add(7, 10); // add [7, 10] to the set of intervals.
    countIntervals.count();    // return 6
                               // the integers 2 and 3 are present in the interval [2, 3].
                               // the integers 7, 8, 9, and 10 are present in the interval [7, 10].
    countIntervals.add(5, 8);  // add [5, 8] to the set of intervals.
    countIntervals.count();    // return 8
                               // the integers 2 and 3 are present in the interval [2, 3].
                               // the integers 5 and 6 are present in the interval [5, 8].
                               // the integers 7 and 8 are present in the intervals [5, 8] and [7, 10].
                               // the integers 9 and 10 are present in the interval [7, 10].
    

**Constraints:**

  * `1 <= left <= right <= 10^9`
  * At most `10^5` calls **in total** will be made to `add` and `count`.
  * At least **one** call will be made to `count`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2276_CountIntegersInIntervals_test.py`](../../../../../../test/python/trees/lc_2276_count_integers_in_intervals/Solution2276_CountIntegersInIntervals_test.py)

### 🐍 Python 1: Spatial Volume Aggregation: Solving Count Integers in Intervals via Sparse Haar Wavelets — [`Solution2276_CountIntegersInIntervals.py`](./Solution2276_CountIntegersInIntervals.py)

#### 📝 Explanation

**Intuition**

When managing dynamic interval sets, the standard approach relies on isolating boundaries, merging overlapping line segments, or maintaining sorted maps of disjoint intervals. While functional, managing segment deletions, extensions, and splits on the fly requires complex edge-case logic.

By shifting our perspective to digital signal processing, we can model the entire $10^9$ timeline as a discrete spatial domain. Adding an interval [`left, right`] is equivalent to injecting a rectangular indicator pulse into the system, forcing the signal amplitude to $1$ across that exact coordinate window.

Instead of tracking intervals manually, we can decompose this spatial domain using a **Dynamic Sparse Haar Wavelet Transform**. This allows us to calculate the exact, non-overlapping spatial volume (the total number of covered integers) using direct, multi-resolution upward synthesis—completely bypassing segment-merging logic.

**The Multi-Resolution Architecture**

A standard discrete wavelet transform requires a static array covering the entire domain. Because our coordinates scale up to $10^9$, a flat array is completely impossible due to hardware memory bounds.

Instead, we structure our spatial index as a **Dynamic Dyadic Haar Matrix** (a Sparse Wavelet Tree). Each node represents a specific dyadic integer interval [start, end] across multiple resolution scales, tracking two fundamental properties:

- `total_covered` **(The Synthesized Volume)**: The exact count of integers within this node’s specific sub-resolution footprint that have been set to $1$.
- `lazy` **(The Low-Frequency Approximation)**: A boolean flag indicating that this entire dyadic chunk has reached full saturation ($100\%$ covered).

When a new interval arrives, we push it down the tree. If the interval completely swallows a node's dyadic range, we execute a macro-level short-circuit: we set `lazy = True` and instantly update `total_covered = end - start + 1`. The tree prunes the entire sub-resolution branch below it, refusing to waste CPU cycles traversing areas that are already fully saturated.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Complexity & Design Takeaways**

- **$O(1)$ Instantaneous Volume Querying**: Because the global coverage is continuously aggregated during the upward synthesis step (`node.total_covered = left + right`), calling .count() requires zero calculation. It instantly reads the root node's precomputed attribute in $\mathcal{O}(1)$ time.
- **Logarithmic Write Horizon**: The tree depth is strictly capped at $\log_2(10^9) \approx 30$ layers. Every addition takes at most $\mathcal{O}(\log(\text{DOMAIN\_MAX}))$ steps, providing stable, deterministic execution times regardless of how many overlapping segments are added.
- **Pure Forward Synthesis (No Conditioning Faults)**: Unlike Krylov subspace methods or iterative optimization frameworks that depend heavily on matrix conditioning or eigenvalue distributions to guarantee convergence, this structure performs direct forward projection. Because it operates strictly on exact integer dimensions and closed integer additions, it is completely immune to floating-point drift, rounding errors, or numerical divergence.

_Explanation source: [original post](https://leetcode.com/problems/count-integers-in-intervals/solutions/8303133/)_

```python
class WaveletNode:
    __slots__ = ['total_covered', 'lazy', 'left', 'right']
    def __init__(self):
        # Total integers covered in this node's spatial footprint
        self.total_covered = 0
        # Low-frequency approximation vector flag (True if 100% covered)
        self.lazy = False
        # Multi-resolution sub-channels
        self.left = None
        self.right = None

class SparseWaveletVolumeTracker:
    def __init__(self):
        # Constraints specify coordinates up to 10^9
        self.root = WaveletNode()
        self.DOMAIN_MIN = 1
        self.DOMAIN_MAX = 10**9

    def add_volume(self, node: WaveletNode, start: int, end: int, l: int, r: int):
        """
        Injects a rectangular pulse over [l, r] into the wavelet domain.
        Maintains 100% exact integer determinism.
        """
        # If this entire dyadic domain is already fully saturated, skip processing
        if node.lazy:
            return

        # Case 1: The input interval completely swallows this node's spatial block
        if l <= start and end <= r:
            node.total_covered = end - start + 1
            node.lazy = True
            return

        # Dynamically spawn sub-resolution detail channels on a dyadic split
        mid = (start + end) // 2
        if node.left is None:
            node.left = WaveletNode()
        if node.right is None:
            node.right = WaveletNode()

        # Deterministically push the low-frequency approximation down before processing details
        # (Though for a pure addition/coverage model, if parent is lazy it would have short-circuited)

        # Route the boundaries down the multi-resolution paths
        if l <= mid:
            self.add_volume(node.left, start, mid, l, min(mid, r))
        if r > mid:
            self.add_volume(node.right, mid + 1, end, max(mid + 1, l), r)

        # Reconstruct parent state via synthesis of sub-resolution components
        node.total_covered = node.left.total_covered + node.right.total_covered

        # If both sub-channels become 100% saturated, pull the approximation flag up
        if node.total_covered == (end - start + 1):
            node.lazy = True

class CountIntervals:

    def __init__(self):
        self.wavelet_engine = SparseWaveletVolumeTracker()        

    def add(self, left: int, right: int) -> None:
        # Inject the interval into our sparse wavelet matrix
        self.wavelet_engine.add_volume(
            self.wavelet_engine.root,
            self.wavelet_engine.DOMAIN_MIN,
            self.wavelet_engine.DOMAIN_MAX,
            left,
            right
        )        

    def count(self) -> int:
        # The root node always maintains the globally synthesized non-overlapping volume
        return self.wavelet_engine.root.total_covered        


# Your CountIntervals object will be instantiated and called as such:
# obj = CountIntervals()
# obj.add(left,right)
# param_2 = obj.count()
```
