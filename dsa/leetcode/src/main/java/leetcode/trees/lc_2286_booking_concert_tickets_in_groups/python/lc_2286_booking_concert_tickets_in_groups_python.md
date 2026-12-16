[← Back to Trees & Tries](../../README.md)

# 🧩 #2286 — Booking Concert Tickets in Groups (Python)

## 📖 Problem Statement

A concert hall has `n` rows numbered from `0` to `n - 1`, each with `m` seats, numbered from `0` to `m - 1`. You need to design a ticketing system that can allocate seats in the following cases:

  * If a group of `k` spectators can sit **together** in a row.
  * If **every** member of a group of `k` spectators can get a seat. They may or **may not** sit together.



Note that the spectators are very picky. Hence:

  * They will book seats only if each member of their group can get a seat with row number **less than or equal** to `maxRow`. `maxRow` can **vary** from group to group.
  * In case there are multiple rows to choose from, the row with the **smallest** number is chosen. If there are multiple seats to choose in the same row, the seat with the **smallest** number is chosen.



Implement the `BookMyShow` class:

  * `BookMyShow(int n, int m)` Initializes the object with `n` as number of rows and `m` as number of seats per row.
  * `int[] gather(int k, int maxRow)` Returns an array of length `2` denoting the row and seat number (respectively) of the **first seat** being allocated to the `k` members of the group, who must sit **together**. In other words, it returns the smallest possible `r` and `c` such that all `[c, c + k - 1]` seats are valid and empty in row `r`, and `r <= maxRow`. Returns `[]` in case it is **not possible** to allocate seats to the group.
  * `boolean scatter(int k, int maxRow)` Returns `true` if all `k` members of the group can be allocated seats in rows `0` to `maxRow`, who may or **may not** sit together. If the seats can be allocated, it allocates `k` seats to the group with the **smallest** row numbers, and the smallest possible seat numbers in each row. Otherwise, returns `false`.



**Example 1:**
    
    
    **Input**
    ["BookMyShow", "gather", "gather", "scatter", "scatter"]
    [[2, 5], [4, 0], [2, 0], [5, 1], [5, 1]]
    **Output**
    [null, [0, 0], [], true, false]
    
    **Explanation**
    BookMyShow bms = new BookMyShow(2, 5); // There are 2 rows with 5 seats each 
    bms.gather(4, 0); // return [0, 0]
                      // The group books seats [0, 3] of row 0. 
    bms.gather(2, 0); // return []
                      // There is only 1 seat left in row 0,
                      // so it is not possible to book 2 consecutive seats. 
    bms.scatter(5, 1); // return True
                       // The group books seat 4 of row 0 and seats [0, 3] of row 1. 
    bms.scatter(5, 1); // return False
                       // There is only one seat left in the hall.
    

**Constraints:**

  * `1 <= n <= 5 * 10^4`
  * `1 <= m, k <= 10^9`
  * `0 <= maxRow <= n - 1`
  * At most `5 * 10^4` calls **in total** will be made to `gather` and `scatter`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2286_BookingConcertTicketsInGroups_Approach1_test.py`](../../../../../../test/python/trees/lc_2286_booking_concert_tickets_in_groups/Solution2286_BookingConcertTicketsInGroups_Approach1_test.py) · [`Solution2286_BookingConcertTicketsInGroups_Approach2_test.py`](../../../../../../test/python/trees/lc_2286_booking_concert_tickets_in_groups/Solution2286_BookingConcertTicketsInGroups_Approach2_test.py) · [`Solution2286_BookingConcertTicketsInGroups_Approach3_test.py`](../../../../../../test/python/trees/lc_2286_booking_concert_tickets_in_groups/Solution2286_BookingConcertTicketsInGroups_Approach3_test.py)

### 🐍 Python 1: Booking Concert Tickets in Groups — Segment Tree & Seat Allocation Optimization. — [`Solution2286_BookingConcertTicketsInGroups_Approach1.py`](./Solution2286_BookingConcertTicketsInGroups_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/booking-concert-tickets-in-groups/solutions/8175853/)_

```python
class TreeNode:
    def __init__(self, val=0, start=None, end=None, left=None, right=None):
        self.val = val
        self.start = start
        self.end = end
        self.left = left
        self.right = right

class SegmentTree:
    def __init__(self, start, end, vals, mode='sum'):
        def build(start, end, vals):
            if start == end:
                return TreeNode(vals[start], start, end)
            mid = (start + end) // 2
            l, r = build(start, mid, vals), build(mid+1, end, vals)
            return TreeNode(l.val+r.val, start, end, l, r) if mode == 'sum' else TreeNode(max(l.val, r.val), start, end, l, r)
        self.t = build(start, end, vals)
        self.mode = mode

    def update(self, root, index, value):
        if index == root.start == root.end:
            root.val = value
            return
        mid = (root.start + root.end) // 2
        if index <= mid:
            self.update(root.left, index, value)
        else:
            self.update(root.right, index, value)
        root.val = root.left.val + root.right.val if self.mode == 'sum' else max(root.left.val, root.right.val)

    def query(self, root, i, j):
        if root.start == i and root.end == j:
            return root.val
        mid = (root.start + root.end) // 2
        if j <= mid:
            return self.query(root.left, i, j)
        elif i > mid:
            return self.query(root.right, i, j)
        else:
            return self.query(root.left, i, mid) + self.query(root.right, mid+1, j) if self.mode == 'sum' else max(self.query(root.left, i, mid), self.query(root.right, mid+1, j))


class BookMyShow:

    def __init__(self, n: int, m: int):
        self.st_sum = SegmentTree(0, n - 1, [m] * n)
        self.st_max = SegmentTree(0, n - 1, [m] * n, mode='max')
        self.m, self.n = m, n
        self.low = 0 # this is the search lower bound (any row beyond this has no seat)

    def gather(self, k: int, maxRow: int) -> List[int]:
        st_max = self.st_max
        st_sum = self.st_sum
        low = self.low
        if low > maxRow or st_max.query(st_max.t, low, maxRow) < k: return []
        # find smallest row between search lower bound and maxRow with seat >= k
        l, h = low, maxRow
        while l < h:
            mid = l + (h - l) // 2
            if st_max.query(st_max.t, low, mid) >= k:
                h = mid
            else:
                l = mid + 1
        # update seat for both trees 
        rest = st_max.query(st_max.t, l, l)
        st_max.update(st_max.t, l, rest - k)
        st_sum.update(st_sum.t, l, rest - k)
        return [l, self.m - rest]


    def scatter(self, k: int, maxRow: int) -> bool:
        st_max = self.st_max
        st_sum = self.st_sum
        low = self.low

        if low > maxRow or st_sum.query(st_sum.t, low, maxRow) < k: return False
        # find smallest row between search lower bound and maxRow with sum seat >= k
        l, h = low, maxRow
        while l < h:
            mid = l + (h - l) // 2
            if st_sum.query(st_sum.t, low, mid) >= k:
                h = mid
            else:
                l = mid + 1

        tot = st_sum.query(st_sum.t, low, l)
        rest = tot - k
        if not rest:
            self.low = l + 1 # if no remaining seat, then current row has no seat and go to next row
        else:
            self.low = l # otherwise the current row still has seat and need to update the number
            st_sum.update(st_sum.t, l, rest)
            st_max.update(st_max.t, l, rest)

        return True
```

### 🐍 Python 2: Typed Python Solution with a standalone Segment Tree (and problem statement clarifications) — [`Solution2286_BookingConcertTicketsInGroups_Approach2.py`](./Solution2286_BookingConcertTicketsInGroups_Approach2.py)

#### 📝 Explanation

**Clarifying the problem statement**

The problem asks for something quite precise, but its phrasing makes the allocation rule harder to see than it should be.

Queries are processed **online**: each request is handled using the current state of the hall, and once we allocate seats, later requests cannot change that decision.

There are two kinds of groups:

* `gather`: everyone wants to sit together in one row.
* `scatter`: people are willing to sit in different rows.

For both kinds of groups, the objective is about **rows**: we want to give the group the best possible rows, meaning the smallest row numbers available subject to that group's seating constraint.

So:

* for `gather`, we want the earliest row in which the whole group fits;
* for `scatter`, we want to place as many people as possible in the earliest rows before moving farther back.

An important consequence is that **`maxRow` does not change the strategy for finding the best seating**.

We first consider the best possible allocation without using `maxRow` at all. `maxRow` only tells us whether the group would accept that best possible allocation:

* for `gather`, the group accepts it if the best row is at most `maxRow`;
* for `scatter`, the group accepts it if the worst row used by the best allocation is at most `maxRow`.

If even the best possible allocation reaches beyond `maxRow`, then the group rejects it and no acceptable allocation exists.

**Intuition**

After understanding the problem statement and the row allocation, we need to think about individual seats. Here there is a powerful simplification: **seat positions inside a row do not affect our choice of rows**.

Whenever we use a row, seats are assigned from left to right, starting with the smallest available seat number. Therefore every row always has the form

Occupied seats form a prefix and free seats form a suffix. So we do not need to represent individual seats at all: the complete state of a row is just **the number of free seats remaining**.

If row `r` has `free[r]` seats remaining, then its free seats are exactly the final `free[r]` seats of the row. In particular, the first free seat is

$$
m-\mathrm{free}[r].
$$

So the entire state of a row is just one integer.

The two booking operations ask different aggregate questions about these integers:

* `gather(k, maxRow)` needs the **smallest row** at most `maxRow` whose free-seat count is at least `k`.
* `scatter(k, maxRow)` first needs to know whether the **total** number of free seats in rows `0..maxRow` is at least `k`.

This suggests a segment tree where every node stores two values:

$$
\mathrm{max}=\max(\text{free seats in the interval})
$$

and

$$
\mathrm{sum}=\sum(\text{free seats in the interval}).
$$

For a leaf representing one row with `x` free seats:

For an internal node:

**Approach**

**`gather`**

To find the first row that can fit `k` consecutive spectators, descend the tree using `max`.

If a node has

$$
\mathrm{max}<k,
$$

then no row in that subtree can work, so the entire subtree can be ignored.

We always search the left child first. Therefore the first leaf we find is the smallest valid row.

Suppose that row has `free` seats remaining. Since occupied seats form a prefix, the first free seat is

$$
m-\mathrm{free}.
$$

After allocating `k` seats, the row has

$$
\mathrm{free}-k
$$

seats remaining, so we perform one point update.

**`scatter`**

First compute the number of free seats in the allowed prefix:

$$
\sum_{r=0}^{\mathrm{maxRow}}\mathrm{free}[r].
$$

If this is smaller than `k`, `scatter` must fail without changing anything.

Otherwise, seats must be consumed from the smallest row numbers first.

We keep

such that every row at or before this position is known to be completely full.

Starting at the next row, consume

seats and point-update that row.

There is a useful amortisation here. The full-prefix pointer moves only to the right. Once we discover that a row is full, that row is never examined by `scatter` again.

Notice that we deliberately keep the segment tree itself completely accurate. We could leave already-consumed prefixes stale and carry a logical lower bound instead, but then every tree query would have to account for that stale region. Here every node always describes the real state of its interval.

**Complexity**

Let `q` be the total number of calls to `gather` and `scatter`.

Building the segment tree takes

$$
O(n)
$$

time and space.

**`gather`**

Finding the first suitable row takes

$$
O(\log n),
$$

and the point update also takes

$$
O(\log n).
$$

Therefore:

$$
O(\log n).
$$

**`scatter`**

The initial prefix-sum check costs

$$
O(\log n).
$$

A single `scatter` can consume many rows, so its individual worst case is

$$
O(n\log n).
$$

However, every completely consumed row can be crossed only once during the lifetime of the object. In addition, each operation can perform at most one point update that leaves its final row partially occupied.

Across all calls, at most $n$ point updates can completely fill a row, because a row becomes full only once. Each call can additionally perform at most one point update that leaves its final row partially free. Therefore there are at most

$$
O(n+q)
$$

point updates in total, each costing (O(\log n)). The prefix pointer itself advances at most (n) times over the lifetime of the object.

Including the (O(\log n)) segment-tree query performed by each call, the total running time is

$$
\boxed{O((n+q)\log n)}.
$$

The segment tree stores (O(n)) nodes, so the space complexity is

$$
\boxed{O(n)}.
$$

_Explanation source: [original post](https://leetcode.com/problems/booking-concert-tickets-in-groups/solutions/8470846/)_

```python
from typing import NamedTuple, Optional, TypeAlias

STMaxVal: TypeAlias = int
STSum: TypeAlias = int
STPosition: TypeAlias = int


class STValue(NamedTuple):
    max: STMaxVal
    sum: STSum


class STInterval(NamedTuple):
    l: int
    r: int

    @property
    def is_leaf(self) -> bool:
        return self.l == self.r

    @property
    def m(self) -> int:
        return (self.l + self.r) // 2

    @property
    def lm(self) -> "STInterval":
        return STInterval(self.l, self.m)

    @property
    def mr(self) -> "STInterval":
        return STInterval(self.m + 1, self.r)


STMap: TypeAlias = dict[STInterval, STValue]


class SegTree:
    n: int
    m: int
    root: STInterval
    tree: STMap
    parent: dict[STInterval, STInterval]

    def __init__(self, n: int, m: int):
        self.n = n
        self.m = m

        self.root = STInterval(0, n - 1)
        self.tree = {}
        self.parent = {}

        def build(interval: STInterval) -> STValue:
            if interval.is_leaf:
                value = STValue(
                    max=self.m,
                    sum=self.m,
                )
                self.tree[interval] = value
                return value

            self.parent[interval.lm] = interval
            self.parent[interval.mr] = interval

            lm = build(interval.lm)
            mr = build(interval.mr)

            value = STValue(
                max=max(lm.max, mr.max),
                sum=lm.sum + mr.sum,
            )
            self.tree[interval] = value
            return value

        build(self.root)

    def find_smallest(
        self,
        needle: int,
        max_row: int,
        interval: Optional[STInterval] = None,
    ) -> Optional[tuple[STPosition, STMaxVal]]:
        if interval is None:
            interval = self.root

        if interval.l > max_row:
            return None

        value = self.tree[interval]

        if value.max < needle:
            return None

        if interval.is_leaf:
            return interval.l, value.max

        found = self.find_smallest(
            needle,
            max_row,
            interval.lm,
        )

        if found is not None:
            return found

        return self.find_smallest(
            needle,
            max_row,
            interval.mr,
        )

    def update(
        self,
        interval: STInterval,
        new_value: int,
    ) -> None:
        assert interval.is_leaf

        self.tree[interval] = STValue(
            max=new_value,
            sum=new_value,
        )

        curr = interval

        while curr != self.root:
            curr = self.parent[curr]

            lm = self.tree[curr.lm]
            mr = self.tree[curr.mr]

            self.tree[curr] = STValue(
                max=max(lm.max, mr.max),
                sum=lm.sum + mr.sum,
            )

    def sum_prefix(
        self,
        max_row: int,
        interval: Optional[STInterval] = None,
    ) -> int:
        if interval is None:
            interval = self.root

        if interval.l > max_row:
            return 0

        if interval.r <= max_row:
            return self.tree[interval].sum

        return (
            self.sum_prefix(max_row, interval.lm)
            + self.sum_prefix(max_row, interval.mr)
        )


class BookMyShow:
    def __init__(self, n: int, m: int):
        self.n = n
        self.m = m
        self.st = SegTree(n, m)
        self.known_full_prefix_right = -1

    def gather(self, k: int, maxRow: int) -> list[int]:
        found = self.st.find_smallest(k, maxRow)

        if found is None:
            return []

        row, free = found
        start_seat = self.m - free

        self.st.update(
            STInterval(row, row),
            free - k,
        )

        return [row, start_seat]

    def scatter(self, k: int, maxRow: int) -> bool:
        if self.st.sum_prefix(maxRow) < k:
            return False

        while k > 0:
            row = self.known_full_prefix_right + 1
            interval = STInterval(row, row)
            free = self.st.tree[interval].sum

            # gather may have filled this row before scatter reached it
            if free == 0:
                self.known_full_prefix_right += 1
                continue

            take = min(k, free)

            self.st.update(
                interval,
                free - take,
            )

            k -= take

        return True
```

### 🐍 Python 3: Python Hard — [`Solution2286_BookingConcertTicketsInGroups_Approach3.py`](./Solution2286_BookingConcertTicketsInGroups_Approach3.py)

```python
'''
number of seats mono availible mono decreases

sorted list of intervals

i guess its mono dec

O(n) might be too slow

the 

idea:

two segment trees + binary search

1 range segment tree

1 max segment Tree
'''
class SumSegmentTree:
    def __init__(self, arr):
        """
        Build a sum segment tree from the given array.
        arr: list of integers
        """
        self.n = len(arr)
        # Tree size: 4*n is a safe upper bound
        self.tree = [0] * (4 * self.n)
        if self.n > 0:
            self._build(1, 0, self.n - 1, arr)

    def _build(self, node, start, end, arr):
        """Recursively build the segment tree"""
        if start == end:
            self.tree[node] = arr[start]
            return

        mid = (start + end) // 2
        left = 2 * node
        right = 2 * node + 1

        self._build(left, start, mid, arr)
        self._build(right, mid + 1, end, arr)

        # Sum of left and right children
        self.tree[node] = self.tree[left] + self.tree[right]

    def update(self, index, val):
        """
        Update the value at index (0-based) to val.
        """
        if index < 0 or index >= self.n:
            raise IndexError("Index out of range")
        self._update(1, 0, self.n - 1, index, val)

    def _update(self, node, start, end, index, val):
        if start == end:
            self.tree[node] = val
            return

        mid = (start + end) // 2
        left = 2 * node
        right = 2 * node + 1

        if index <= mid:
            self._update(left, start, mid, index, val)
        else:
            self._update(right, mid + 1, end, index, val)

        # Recompute current node as sum of children
        self.tree[node] = self.tree[left] + self.tree[right]

    def query(self, right):
        """
        Return sum of elements from index 0 to right (inclusive).
        """
        if right < 0 or right >= self.n:
            raise IndexError("Right index out of range")
        return self._query(1, 0, self.n - 1, 0, right)

    def _query(self, node, start, end, l, r):
        # Total overlap: return entire node
        if l <= start and end <= r:
            return self.tree[node]

        # No overlap: return 0 (neutral for sum)
        if end < l or start > r:
            return 0

        # Partial overlap: recurse on both children
        mid = (start + end) // 2
        left_sum = self._query(2 * node, start, mid, l, r)
        right_sum = self._query(2 * node + 1, mid + 1, end, l, r)

        return left_sum + right_sum

class MaxSegmentTree:
    def __init__(self, arr):
        """
        Initialize segment tree with given array.
        arr: list of integers
        """
        self.n = len(arr)
        # Tree size: 4*n is safe upper bound
        self.tree = [0] * (4 * self.n)
        if self.n > 0:
            self._build(1, 0, self.n - 1, arr)

    def _build(self, node, start, end, arr):
        """Build the segment tree recursively"""
        if start == end:
            self.tree[node] = arr[start]
            return

        mid = (start + end) // 2
        left_child = 2 * node
        right_child = 2 * node + 1

        self._build(left_child, start, mid, arr)
        self._build(right_child, mid + 1, end, arr)

        # Max of left and right child
        self.tree[node] = max(self.tree[left_child], self.tree[right_child])

    def update(self, index, val):
        """
        Update value at index to val
        index: 0-based
        """
        if index < 0 or index >= self.n:
            raise IndexError("Index out of range")
        self._update(1, 0, self.n - 1, index, val)

    def _update(self, node, start, end, index, val):
        if start == end:
            self.tree[node] = val
            return

        mid = (start + end) // 2
        left_child = 2 * node
        right_child = 2 * node + 1

        if index <= mid:
            self._update(left_child, start, mid, index, val)
        else:
            self._update(right_child, mid + 1, end, index, val)

        # Update current node with max of children
        self.tree[node] = max(self.tree[left_child], self.tree[right_child])

    def query(self, right):
        """
        Return maximum in range [0, right] (inclusive)
        right: inclusive end index (0-based)
        """
        if right < 0 or right >= self.n:
            raise IndexError("Right index out of range")
        return self._query(1, 0, self.n - 1, 0, right)

    def _query(self, node, start, end, l, r):
        # Total overlap
        if l <= start and end <= r:
            return self.tree[node]

        # No overlap
        if end < l or start > r:
            return float('-inf')  # Neutral element for max

        # Partial overlap
        mid = (start + end) // 2
        left_max = self._query(2 * node, start, mid, l, r)
        right_max = self._query(2 * node + 1, mid + 1, end, l, r)

        return max(left_max, right_max)



class BookMyShow:

    def __init__(self, n: int, m: int):
        self.R = n
        self.C = m

        self.left = [m] * n

        self.ST = SumSegmentTree(self.left)
        self.MAX_ST = MaxSegmentTree(self.left)


    def gather(self, k: int, maxRow: int) -> List[int]:

        if self.MAX_ST.query(maxRow) < k:
            return []

        l, r = 0, maxRow
        best = maxRow

        while l<=r: 
            mid = (l+r)//2
            if self.MAX_ST.query(mid) < k:
                l=mid+1
            else:
                best = mid
                r = mid - 1


        index = best
        start = self.C-self.left[index]

        self.left[index] -= k

        self.MAX_ST.update(index, self.left[index])
        self.ST.update(index, self.left[index])



        return [index, start]



    def scatter(self, k: int, maxRow: int) -> bool:

        if self.ST.query(maxRow) < k:
            return False


        # get first nonzero using binary search
        l, r = 0, maxRow
        best = maxRow

        while l<=r: 
            mid = (l+r)//2
            if self.ST.query(mid) == 0:
                l=mid+1
            else:
                best = mid
                r = mid - 1


        for index in range(best, maxRow+1):
            x = self.left[index]

            if x > k:
                self.left[index] -= k
                k = 0
            else:
                k -= self.left[index]
                self.left[index] = 0

            self.ST.update(index, self.left[index])
            self.MAX_ST.update(index, self.left[index])

            if not k:
                return True

        return False







# Your BookMyShow object will be instantiated and called as such:
# obj = BookMyShow(n, m)
# param_1 = obj.gather(k,maxRow)
# param_2 = obj.scatter(k,maxRow)
```
