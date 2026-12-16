# Problem: Exam Room
# Approach: Python3 | Optimal Max-Heap approach🔥🔥🔥
# Source: https://leetcode.com/problems/exam-room/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq


class ExamRoom:

    def __init__(self, n: int):
        self.heap = []
        heapq.heappush(self.heap, (-(n-1), -1, n))
        self.n = n
        self.left_right = {-1: n}
        self.right_left = {n: -1}
        self.invalid = set()

    def distance(self, left, right):
        if left == -1:
            return right
        elif right == self.n:
            return self.n - 1 - left
        return (right - left) // 2

    def seat(self) -> int:
        d, left, right = heapq.heappop(self.heap)
        while (left, right) in self.invalid:
            self.invalid.remove((left, right))
            d, left, right = heapq.heappop(self.heap)

        self.left_right.pop(left, None)
        self.right_left.pop(right, None)

        if left == -1:
            s = 0
        elif right == self.n:
            s = self.n-1
        else:
            s = (left + right) // 2

        left_dist = self.distance(left, s)
        right_dist = self.distance(s, right)

        if s - left > 0:
            heapq.heappush(self.heap, (-left_dist, left, s))
        if right - s > 0:
            heapq.heappush(self.heap, (-right_dist, s, right))

        self.left_right[left] = s
        self.right_left[s] = left
        self.left_right[s] = right
        self.right_left[right] = s
        return s

    def leave(self, p: int) -> None:

        left = self.right_left[p]
        right = self.left_right[p]

        self.invalid.add((left, p))
        self.invalid.add((p, right))

        self.right_left[right] = left
        self.left_right[left] = right

        self.left_right.pop(p, None)
        self.right_left.pop(p, None)
        dist = self.distance(left, right)
        heapq.heappush(self.heap, (-dist, left, right))
