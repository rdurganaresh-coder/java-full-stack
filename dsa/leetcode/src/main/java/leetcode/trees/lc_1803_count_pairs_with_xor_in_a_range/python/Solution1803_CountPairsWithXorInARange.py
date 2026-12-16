# Problem: Count Pairs With XOR in a Range
# Approach: Binary Trie for Counting XOR Pairs
# Source: https://leetcode.com/problems/count-pairs-with-xor-in-a-range/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Node:
    def __init__(self):
        self.children = [None, None]
        self.c = 0


class Trie:
    def __init__(self):
        self.root = Node()

    def insert(self, num):
        node = self.root

        for i in range(15, -1, -1):
            b = (num >> i) & 1

            if node.children[b] is None:
                node.children[b] = Node()

            node = node.children[b]
            node.c += 1

    def cle(self, num, lim):
        node = self.root
        op = 0

        for i in range(15, -1, -1):
            if node is None:
                break

            b = (num >> i) & 1
            lb = (lim >> i) & 1

            if lb == 1:
                if node.children[b] is not None:
                    op += node.children[b].c

                node = node.children[1 - b]

            else:
                node = node.children[b]

        if node is not None:
            op += node.c

        return op


class Solution1803_CountPairsWithXorInARange:
    def countPairs(self, nums: List[int], low: int, high: int) -> int:

        def count(lim):
            if lim < 0:
                return 0

            t = Trie()
            op = 0

            for i in nums:
                op += t.cle(i, lim)
                t.insert(i)

            return op

        return count(high) - count(low - 1)
