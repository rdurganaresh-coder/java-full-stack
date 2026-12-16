[← Back to Linked Lists](../../README.md)

# 🧩 #3510 — Minimum Pair Removal to Sort Array II (Python)

## 📖 Problem Statement

Given an array `nums`, you can perform the following operation any number of times:

  * Select the **adjacent** pair with the **minimum** sum in `nums`. If multiple such pairs exist, choose the leftmost one.
  * Replace the pair with their sum.



Return the **minimum number of operations** needed to make the array **non-decreasing**.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous element (if it exists).

**Example 1:**

**Input:** nums = [5,2,3,1]

**Output:** 2

**Explanation:**

  * The pair `(3,1)` has the minimum sum of 4. After replacement, `nums = [5,2,4]`.
  * The pair `(2,4)` has the minimum sum of 6. After replacement, `nums = [5,6]`.



The array `nums` became non-decreasing in two operations.

**Example 2:**

**Input:** nums = [1,2,2]

**Output:** 0

**Explanation:**

The array `nums` is already sorted.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach1_test.py`](../../../../../../test/python/linked_list/lc_3510_minimum_pair_removal_to_sort_array_ii/Solution3510_MinimumPairRemovalToSortArrayIi_Approach1_test.py) · [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach2_test.py`](../../../../../../test/python/linked_list/lc_3510_minimum_pair_removal_to_sort_array_ii/Solution3510_MinimumPairRemovalToSortArrayIi_Approach2_test.py) · [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach3_test.py`](../../../../../../test/python/linked_list/lc_3510_minimum_pair_removal_to_sort_array_ii/Solution3510_MinimumPairRemovalToSortArrayIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach1.py`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach1.py)

```python
class Node:
    def __init__(self, value, left):
        self.value = value
        self.left = left
        self.prev = None
        self.next = None


class Solution3510_MinimumPairRemovalToSortArrayIi_Approach1:
    def minimumPairRemoval(self, nums: List[int]) -> int:
        class PQItem:
            def __init__(self, first, second, cost):
                self.first = first
                self.second = second
                self.cost = cost

            def __lt__(self, other):
                if self.cost == other.cost:
                    return self.first.left < other.first.left
                return self.cost < other.cost

        pq = []
        head = Node(nums[0], 0)
        current = head
        merged = [False] * len(nums)
        decrease_count = 0
        count = 0

        for i in range(1, len(nums)):
            new_node = Node(nums[i], i)
            current.next = new_node
            new_node.prev = current
            heapq.heappush(
                pq, PQItem(current, new_node, current.value + new_node.value)
            )

            if nums[i - 1] > nums[i]:
                decrease_count += 1

            current = new_node

        while decrease_count > 0:
            item = heapq.heappop(pq)
            first, second, cost = item.first, item.second, item.cost

            if (
                merged[first.left]
                or merged[second.left]
                or first.value + second.value != cost
            ):
                continue
            count += 1

            if first.value > second.value:
                decrease_count -= 1

            prev_node = first.prev
            next_node = second.next
            first.next = next_node
            if next_node:
                next_node.prev = first

            if prev_node:
                if prev_node.value > first.value and prev_node.value <= cost:
                    decrease_count -= 1
                elif prev_node.value <= first.value and prev_node.value > cost:
                    decrease_count += 1

                heapq.heappush(
                    pq, PQItem(prev_node, first, prev_node.value + cost)
                )

            if next_node:
                if second.value > next_node.value and cost <= next_node.value:
                    decrease_count -= 1
                elif second.value <= next_node.value and cost > next_node.value:
                    decrease_count += 1
                heapq.heappush(
                    pq, PQItem(first, next_node, cost + next_node.value)
                )

            first.value = cost
            merged[second.left] = True

        return count
```

### 🐍 Python 2: make_heap + lazy deletion|C++ Py3 beats 100% — [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach2.py`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It's a hard question. Use heap + lazy deletion to solve.
C++ implemention uses `make_heap, pop_heap, push_heap` applying to a C-array which is much faster than using `priority_queue`.

Add a Python solution which also beats 100%
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare global variables as follows; it's to note that the max size of `heap` is much bigger than `N=1e5`; for the reason of lazy deletion; one iteration might have at most 2 insertions; 3 times of `N` is safe.

2. copy `vector<int> nums_` to the long long C-array `nums` which is allocated to a stack by using `alloca`; no need for free.
3. If `nums` is sorted return 0 for this special case
4. reset the bitset `rmv` which sets bits for the removed elements in `nums`
5.  Set `prv[i]=i-1 & nxt[i]=(i+1<n)? i+1 : -1` for i...(n-1)
6. Set `heap[i]={nums[i]+nums[i+1], i}` for i=0...(n-2)
7. the heap size `sz` is set to be `n-1`
8. Apply `make_heap` to `heap` according to `greater<>()`; this part takes $O(n)$ times
9. Count the bad one  by a loop:

10. Initialize `op=0`
11. Proceed the following loop:

12. Add a Python solution which uses `heapq.heapify, heapq.heappop, heapq.heappush` in the similar way as in C++.
13. Add a C++ variant which uses packed data instead of `pair<long long, int>`; this variant has a fasterspeed, say elapsed time 326ms.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(3n)$
**Code|C++ 373ms -> packed data 326ms**

**Python |1887ms beats 100%**

**Heap is quite frequently to solve Leetcode's question eg. [407. Trapping Rain Water II](https://leetcode.com/problems/trapping-rain-water-ii/solutions/6300513/bfs-over-min-heap11ms-beats-9890-by-anwe-qwz4/)**

[Please turn on the English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/solutions/7516553/)_

```python
class Solution3510_MinimumPairRemovalToSortArrayIi_Approach2:
    def minimumPairRemoval(self, nums: List[int]) -> int:
        n=len(nums)
        # check if sorted
        if all(x<=y for x, y in pairwise(nums)):
            return 0
        rmv=[False]*n
        prv=[i-1 for i in range(n)]
        nxt=[i+1 if i+1<n else -1 for i in range(n)]

        heap=[(nums[i]+nums[i+1], i) for i in range(n-1)]
        heapq.heapify(heap)

        bad=sum( nums[i]>nums[i+1] for i in range(n-1))
        op=0
        while bad>0:
            Sum, i=heapq.heappop(heap)

            if rmv[i] or nxt[i]==-1: continue
            j=nxt[i]
            if rmv[j] or nums[i]+nums[j]!=Sum: continue

            pi=prv[i]
            nj=nxt[j]

            # remove old violations
            if pi!=-1 and nums[pi]>nums[i]: bad-=1
            if nums[i]>nums[j]: bad-=1
            if nj!=-1 and nums[j]>nums[nj]: bad-=1

            # merge
            nums[i]=Sum
            rmv[j]=True

            nxt[i]=nj
            if nj!=-1: prv[nj]=i

            # add new violations
            if pi!=-1 and nums[pi]>nums[i]: bad+=1
            if nj!=-1 and nums[i]>nums[nj]: bad+=1

            # update heap
            if pi!= -1:
                heapq.heappush(heap, (nums[pi]+nums[i], pi))
            if nj!= -1:
                heapq.heappush(heap, (nums[i]+nums[nj], i))

            op+=1
        return op
```

### 🐍 Python 3: [Python] DLL + Sortedlist — [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach3.py`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach3.py)

#### 📝 Explanation

Think of the array values as nodes of a doubly linked list.  For node `i`, `L[i]` and `R[i]` will be the previous and next neighboring nodes.  We use a `SortedList` to keep track of the smallest sums, as well as `inversions`: the number of bad nodes `A[i] > A[R[i]+1]`.

To remove a node and maintain `inversions`, we do a standard subtract and add trick.

_Explanation source: [original post](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/solutions/6620544/)_

```python
class Solution3510_MinimumPairRemovalToSortArrayIi_Approach3:
    def minimumPairRemoval(self, A: List[int]) -> int:
        N = len(A)

        L = list(range(-1, N - 1))
        R = list(range(1, N + 1))

        self.inversions = sum(A[i] > A[i + 1] for i in range(N - 1))
        S = SortedList([A[i] + A[i + 1], i] for i in range(N - 1))

        def add(i):
            j = R[i]
            if 0 <= i < j < N:
                S.add([A[i] + A[j], i])
                self.inversions += A[i] > A[j]

        def remove(i):
            j = R[i]
            if 0 <= i < j < N:
                S.discard([A[i] + A[j], i])
                self.inversions -= A[i] > A[j]

        ans = 0
        while self.inversions:
            ans += 1
            s, i = S.pop(0)
            j = R[i]
            h, k = L[i], R[j]

            remove(h)
            remove(i)
            remove(j)

            A[i] += A[j]
            R[i] = k
            if k < N:
                L[k] = i

            add(h)
            add(i)

        return ans
```
