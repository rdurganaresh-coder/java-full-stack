# Problem: Maximum XOR With an Element From Array
# Approach: Offline Queries + Binary Trie for Maximum XOR
# Source: https://leetcode.com/problems/maximum-xor-with-an-element-from-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class TrieNode:
    def __init__(self):
        self.children = [None, None]


class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, num):
        node = self.root

        for i in range(30, -1, -1):
            b = (num >> i) & 1

            if node.children[b] is None:
                node.children[b] = TrieNode()

            node = node.children[b]

    def mXor(self, num):
        node = self.root
        op = 0

        for i in range(30, -1, -1):
            b = (num >> i) & 1
            o = 1 - b

            if node.children[o] is not None:
                op |= (1 << i)
                node = node.children[o]
            else:
                node = node.children[b]

        return op


class Solution1707_MaximumXorWithAnElementFromArray_Approach1:
    def maximizeXor(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        nums.sort()

        qs = []

        for i, (x, m) in enumerate(queries):
            qs.append((m, x, i))

        qs.sort()

        t = Trie()
        j = 0
        ans = [-1] * len(queries)

        for m, x, i in qs:
            while j < len(nums) and nums[j] <= m:
                t.insert(nums[j])
                j += 1

            if j == 0:
                ans[i] = -1
            else:
                ans[i] = t.mXor(x)

        return ans
