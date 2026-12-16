# Problem: Minimum Possible Integer After at Most K Adjacent Swaps On Digits
# Approach: python 3 - Segment tree
# Source: https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Node:
    def __init__(self) -> None:
        self.digit = float('inf')
        self.left = None
        self.right = None

class ST:
    def __init__(self) -> None:
        self.root = Node()

    def push(self, node) -> None:
        if node.left == None:
            node.left = Node()
        if node.right == None:
            node.right = Node()

    def query(self, tleft: int, tright: int, node: Node, ql: int, qr: int) -> int or float: # return smallest digit
        # propagate
        self.push(node)

        # no overlap
        if qr < tleft or tright < ql:
            return float('inf')
        # complete overlap
        if ql <= tleft and tright <= qr:
            return node.digit

        # partial overlap
        mid = (tleft + tright) // 2
        res1 = self.query(tleft, mid, node.left, ql, qr)
        res2 = self.query(mid + 1, tright, node.right, ql, qr)
        return min(res1, res2)

    def update(self, tleft: int, tright: int, node: Node, updatei: int, update_digit: int or float) -> None:
        # propagate
        self.push(node)

        # no overlap
        if not (tleft <= updatei <= tright):
            return
        # 1 point
        if tleft == tright:
            node.digit = update_digit
            return

        # cut half
        mid = (tleft + tright) // 2
        self.update(tleft, mid, node.left, updatei, update_digit)
        self.update(mid + 1, tright, node.right, updatei, update_digit)
        node.digit = min(node.left.digit, node.right.digit)

class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach3:
    def minInteger(self, num: str, k: int) -> str:

        num = list(num)
        digit2i = defaultdict(deque)
        tleft, tright = 0, len(num) - 1
        st = ST()

        for i, d in enumerate(num):
            d_int = int(d)
            st.update(tleft, tright, st.root, i, d_int)
            digit2i[d_int].append(i)
            num[i] = d_int

        active_i = sortedcontainers.SortedList(i for i in range(len(num)))
        ans = []

        while k > 0 and len(ans) != len(num):
            qr = len(num) - 1 if k >= len(active_i) else active_i[k]
            min_digit = st.query(tleft, tright, st.root, 0, qr)

            min_i = digit2i[min_digit].popleft()

            cuti = active_i.bisect_left(min_i)
            k -= cuti

            active_i.remove(min_i)
            ans.append(str(min_digit))

            st.update(tleft, tright, st.root, min_i, float('inf'))
            num[min_i] = float('inf')

        for digit in num:
            if digit != float('inf'):
                ans.append(str(digit))
        return ''.join(ans)
