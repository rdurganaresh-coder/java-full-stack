# Problem: Booking Concert Tickets in Groups
# Approach: Python Hard
# Source: https://leetcode.com/problems/booking-concert-tickets-in-groups/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
