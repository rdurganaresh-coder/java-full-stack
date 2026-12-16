[← Back to Trees & Tries](../../README.md)

# 🧩 #3072 — Distribute Elements Into Two Arrays II (Python)

## 📖 Problem Statement

You are given a **1-indexed** array of integers `nums` of length `n`.

We define a function `greaterCount` such that `greaterCount(arr, val)` returns the number of elements in `arr` that are **strictly greater** than `val`.

You need to distribute all the elements of `nums` between two arrays `arr1` and `arr2` using `n` operations. In the first operation, append `nums[1]` to `arr1`. In the second operation, append `nums[2]` to `arr2`. Afterwards, in the `i^th` operation:

  * If `greaterCount(arr1, nums[i]) > greaterCount(arr2, nums[i])`, append `nums[i]` to `arr1`.
  * If `greaterCount(arr1, nums[i]) < greaterCount(arr2, nums[i])`, append `nums[i]` to `arr2`.
  * If `greaterCount(arr1, nums[i]) == greaterCount(arr2, nums[i])`, append `nums[i]` to the array with a **lesser** number of elements.
  * If there is still a tie, append `nums[i]` to `arr1`.



The array `result` is formed by concatenating the arrays `arr1` and `arr2`. For example, if `arr1 == [1,2,3]` and `arr2 == [4,5,6]`, then `result = [1,2,3,4,5,6]`.

Return _the integer array_ `result`.

**Example 1:**
    
    
    **Input:** nums = [2,1,3,3]
    **Output:** [2,3,1,3]
    **Explanation:** After the first 2 operations, arr1 = [2] and arr2 = [1].
    In the 3^rd operation, the number of elements greater than 3 is zero in both arrays. Also, the lengths are equal, hence, append nums[3] to arr1.
    In the 4^th operation, the number of elements greater than 3 is zero in both arrays. As the length of arr2 is lesser, hence, append nums[4] to arr2.
    After 4 operations, arr1 = [2,3] and arr2 = [1,3].
    Hence, the array result formed by concatenation is [2,3,1,3].
    

**Example 2:**
    
    
    **Input:** nums = [5,14,3,1,2]
    **Output:** [5,3,1,2,14]
    **Explanation:** After the first 2 operations, arr1 = [5] and arr2 = [14].
    In the 3^rd operation, the number of elements greater than 3 is one in both arrays. Also, the lengths are equal, hence, append nums[3] to arr1.
    In the 4^th operation, the number of elements greater than 1 is greater in arr1 than arr2 (2 > 1). Hence, append nums[4] to arr1.
    In the 5^th operation, the number of elements greater than 2 is greater in arr1 than arr2 (2 > 1). Hence, append nums[5] to arr1.
    After 5 operations, arr1 = [5,3,1,2] and arr2 = [14].
    Hence, the array result formed by concatenation is [5,3,1,2,14].
    

**Example 3:**
    
    
    **Input:** nums = [3,3,3,3]
    **Output:** [3,3,3,3]
    **Explanation:** At the end of 4 operations, arr1 = [3,3] and arr2 = [3,3].
    Hence, the array result formed by concatenation is [3,3,3,3].
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3072_DistributeElementsIntoTwoArraysIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3072_distribute_elements_into_two_arrays_ii/Solution3072_DistributeElementsIntoTwoArraysIi_Approach1_test.py) · [`Solution3072_DistributeElementsIntoTwoArraysIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3072_distribute_elements_into_two_arrays_ii/Solution3072_DistributeElementsIntoTwoArraysIi_Approach2_test.py)

### 🐍 Python 1: 👉 Construct the Result Array | Animation + Visualization | Binary Search | Sorting — [`Solution3072_DistributeElementsIntoTwoArraysIi_Approach1.py`](./Solution3072_DistributeElementsIntoTwoArraysIi_Approach1.py)

#### 📝 Explanation

---

**Steps**

1. Create two arrays `arr1` and `arr2`.
2. Put `nums[0]` into `arr1` and `nums[1]` into `arr2`.
3. Create `sorted1` and `sorted2` to keep sorted versions of both arrays.
4. For every element from index `2`:
   - Find how many elements in `sorted1` are greater than `nums[i]`.
   - Find how many elements in `sorted2` are greater than `nums[i]`.
5. Use **Upper Bound Binary Search** to find the first element greater than `nums[i]`.
6. If `greater1 > greater2`, add the element to `arr1`.
7. If `greater2 > greater1`, add the element to `arr2`.
8. If both counts are equal:
   - Add the element to the array with smaller size.
   - If both sizes are equal, add it to `arr1`.
9. Insert the element into the corresponding sorted array.
10. Finally, copy all elements of `arr1` followed by all elements of `arr2` into the result.

**Complexity**

- Time complexity: **O(n²)** because inserting into an `ArrayList` can take O(n).
- Space complexity: **O(n)**

_Explanation source: [original post](https://leetcode.com/problems/distribute-elements-into-two-arrays-ii/solutions/8471650/)_

```python
from bisect import bisect_right

class Solution3072_DistributeElementsIntoTwoArraysIi_Approach1:

    def resultArray(self, nums):

        arr1 = [nums[0]]
        arr2 = [nums[1]]

        sorted1 = [nums[0]]
        sorted2 = [nums[1]]

        for i in range(2, len(nums)):

            greater1 = len(sorted1) - bisect_right(sorted1, nums[i])
            greater2 = len(sorted2) - bisect_right(sorted2, nums[i])

            if greater1 > greater2:

                arr1.append(nums[i])

                pos = bisect_right(sorted1, nums[i])
                sorted1.insert(pos, nums[i])

            elif greater2 > greater1:

                arr2.append(nums[i])

                pos = bisect_right(sorted2, nums[i])
                sorted2.insert(pos, nums[i])

            elif len(arr1) <= len(arr2):

                arr1.append(nums[i])

                pos = bisect_right(sorted1, nums[i])
                sorted1.insert(pos, nums[i])

            else:

                arr2.append(nums[i])

                pos = bisect_right(sorted2, nums[i])
                sorted2.insert(pos, nums[i])

        return arr1 + arr2
```

### 🐍 Python 2: [Py3] Segment tree approach with rank of numbers — [`Solution3072_DistributeElementsIntoTwoArraysIi_Approach2.py`](./Solution3072_DistributeElementsIntoTwoArraysIi_Approach2.py)

#### 📝 Explanation

**Intuition**

So, for every new number x, we need to basically deicde whether it should go into arr1 or arr2.
The decision depends on this logic of greaterCount(), Meaning, how many existing elements are strictly greater than x?

Brute force way ig we all could understand already...right? just scanning both arrays everytime. which gives us TLE.

So the thing is, how about we instead of storing teh actual arrays values for counting, we only could track the question "how many times each value has appeared?", Meaning, greaterCount(arr, x) => count of all values > x seen so far(range)...

Getting something in the lines of "range querying"? segment tree?

**Approach**

Phase 1:

Now the values are as large as $10^9$, and we cant build a segmentTree of that size, because we'll get MLE...Which is why, we go for "rank" of numbers, meaning, We only care about the relative order. Whether we are comparing [10, 9999999, 50] or just [1, 3, 2], the answer to "is this greater than that?" remains exactly the same.

We take all unique numbers from nums, sort them, and map them to a dense rank from 1 to M (where M is at most N)

Phase 2:

Now, when a new number with rank "r" comes, we need the sum of frequencies from "r + 1" to "M"....If we just loop through a flat array to find that sum thats also a challenge now...this is where we use STrees.

Think of this analogy of classic manager hierarchy...We group our slots into a hierarchy. We pair up adjacent slots and give them a "manager" node that holds their sum. And we pair those managers up until we reach one "top boss" at the root. Because we are tracking two separate arrays (arr1 and arr2), we build two separate trees (seg1 and seg2) of size M.

Phase 3:

We kick things off by putting the very first number into arr1 and the second into arr2. We instantly hand a clipboard to both top bosses to record these arrivals...
seg1.update(1, 1, m, rank[nums[0]], 1)
seg2.update(1, 1, m, rank[nums[1]], 1)

For every remaining number x(from i=2 onwards), we find its rank "r". Before placing it, we ask both trees our question...
greater1 = seg1.query(1, 1, m, r + 1, m)
greater2 = seg2.query(1, 1, m, r + 1, m)

If greater1 > greater2, number goes to arr1
If greater1 < greater2, number goes to arr2
If they tie, look at the lengths and shorter array wins
If both the counts and the lengths are perfectly tied, arr1 wins by default

The moment the number is placed in its winning array, we immediately tell that specific tree's Top Boss to update the board...
seg1.update(1, 1, m, r, 1)

At last return arr1 + arrr2

**Complexity**

- Time complexity: $O(N \log N)$ -> as sorting the unique values to build our ranks takes $O(N \log N)$ and
our tree is built on $M$ unique ranks and $M \le N$ so max is $O(N \log N)$

- Space complexity: $O(N)$ -> for rank dictionary, unique vals list, and our arr1 and arr2 lists, s.trees need array size of 4 * M. So its strictly upto $O(N)$

_Explanation source: [original post](https://leetcode.com/problems/distribute-elements-into-two-arrays-ii/solutions/8472277/)_

```python
class SegmentTree:
    def __init__(self, n):
        self.n = n
        self.tree = [0] * (4 * n)

    def update(self, node, start, end, index, val):
        if start == end:
            self.tree[node] += val
            return

        mid = (start + end) // 2

        if index <= mid:
            self.update(2 * node, start, mid, index, val)
        else:
            self.update(2 * node + 1, mid + 1, end, index, val)

        self.tree[node] = (
            self.tree[2 * node] + self.tree[2 * node + 1]
        )

    def query(self, node, start, end, left, right):
        if right < start or left > end:
            return 0

        if left <= start and right >= end:
            return self.tree[node]

        mid = (start + end) // 2

        return (
            self.query(2 * node, start, mid, left, right) + self.query(2 * node + 1, mid + 1, end, left, right)
        )

class Solution3072_DistributeElementsIntoTwoArraysIi_Approach2:
    def resultArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        vals = sorted(set(nums))
        rank = {}

        for i, num in enumerate(vals):
            rank[num] = i + 1

        m = len(vals)

        seg1 = SegmentTree(m)
        seg2 = SegmentTree(m)

        arr1 = [nums[0]]
        arr2 = [nums[1]]

        seg1.update(1, 1, m, rank[nums[0]], 1)
        seg2.update(1, 1, m, rank[nums[1]], 1)

        for i in range(2, n):
            x = nums[i]
            r = rank[x]

            greater1 = seg1.query(1, 1, m, r + 1, m)
            greater2 = seg2.query(1, 1, m, r + 1, m)

            if greater1 > greater2:
                arr1.append(x)
                seg1.update(1, 1, m, r, 1)

            elif greater1 < greater2:
                arr2.append(x)
                seg2.update(1, 1, m, r, 1)

            else:
                if len(arr1) < len(arr2):
                    arr1.append(x)
                    seg1.update(1, 1, m, r, 1)

                elif len(arr1) > len(arr2):
                    arr2.append(x)
                    seg2.update(1, 1, m, r, 1)

                else:
                    arr1.append(x)
                    seg1.update(1, 1, m, r, 1)

        return arr1 + arr2
```
