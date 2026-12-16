# Problem: Distribute Elements Into Two Arrays II
# Approach: [Py3] Segment tree approach with rank of numbers
# Source: https://leetcode.com/problems/distribute-elements-into-two-arrays-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
