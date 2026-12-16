# Problem: Separate Squares II
# Approach: Separate Squares II | 0ms
# Source: https://leetcode.com/problems/separate-squares-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3454_SeparateSquaresIi_Approach2(object):
    def separateSquares(self, squares):
        xs = []
        events = []

        for x, y, l in squares:
            xs.append(x)
            xs.append(x + l)
            events.append((y, x, x + l, 1))
            events.append((y + l, x, x + l, -1))

        xs = sorted(set(xs))
        index = {x: i for i, x in enumerate(xs)}
        n = len(xs) - 1

        if n == 0:
            return float(squares[0][1])

        events.sort()

        tree = [0] * (4 * n)
        length = [0] * (4 * n)

        def update(node, left, right, ql, qr, delta):
            if ql <= left and right <= qr:
                tree[node] += delta
            else:
                mid = (left + right) // 2

                if ql < mid:
                    update(node * 2, left, mid, ql, qr, delta)

                if qr > mid:
                    update(node * 2 + 1, mid, right, ql, qr, delta)

            if tree[node] > 0:
                length[node] = xs[right] - xs[left]
            elif right - left == 1:
                length[node] = 0
            else:
                length[node] = length[node * 2] + length[node * 2 + 1]

        area = 0
        prev_y = events[0][0]
        i = 0
        total_area = 0

        while i < len(events):
            y = events[i][0]
            total_area += length[1] * (y - prev_y)

            while i < len(events) and events[i][0] == y:
                _, x1, x2, delta = events[i]
                update(1, 0, n, index[x1], index[x2], delta)
                i += 1

            prev_y = y

        half = total_area / 2.0
        area = 0
        prev_y = events[0][0]
        i = 0

        tree = [0] * (4 * n)
        length = [0] * (4 * n)

        while i < len(events):
            y = events[i][0]
            width = length[1]
            strip_area = width * (y - prev_y)

            if area + strip_area >= half and width > 0:
                return prev_y + (half - area) / width

            area += strip_area

            while i < len(events) and events[i][0] == y:
                _, x1, x2, delta = events[i]
                update(1, 0, n, index[x1], index[x2], delta)
                i += 1

            prev_y = y

        return float(prev_y)
