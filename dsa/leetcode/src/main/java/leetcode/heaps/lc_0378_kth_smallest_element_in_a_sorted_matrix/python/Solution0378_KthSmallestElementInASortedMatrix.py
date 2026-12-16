# Problem: Kth Smallest Element in a Sorted Matrix
# Approach: Kth Smallest Element| Binary Search| 0ms Optimal Solution| C++| Java| Python
# Source: https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0378_KthSmallestElementInASortedMatrix:
    def countElements(self, matrix, target):
        n = len(matrix)
        count, row, col = 0, n - 1, 0

        while row >= 0 and col < n:
            if matrix[row][col] <= target:
                count += (row + 1)
                col += 1
            else:
                row -= 1
        return count

    def kthSmallest(self, matrix, k: int) -> int:
        n = len(matrix)
        low, high = matrix[0][0], matrix[-1][-1]
        ans = 0

        while low <= high:
            mid = (low + high) // 2
            count = self.countElements(matrix, mid)

            if count >= k:
                ans = mid
                high = mid - 1
            else:
                low = mid + 1

        return ans
