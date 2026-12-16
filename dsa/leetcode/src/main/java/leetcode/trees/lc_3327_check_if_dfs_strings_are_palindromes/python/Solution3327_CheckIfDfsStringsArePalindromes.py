# Problem: Check if DFS Strings Are Palindromes
# Approach: 🚀 [Java/C++/Python] O(N) Euler Tour Flattening + Manacher's Algorithm | Zero Hash Collisions 🌳
# Source: https://leetcode.com/problems/check-if-dfs-strings-are-palindromes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3327_CheckIfDfsStringsArePalindromes:
    def findAnswer(self, parent: List[int], s: str) -> List[bool]:
        n = len(parent)
        head = [-1] * n
        nxt = [-1] * n
        for i in range(n - 1, 0, -1):
            p = parent[i]
            nxt[i] = head[p]
            head[p] = i

        in_time = [0] * n
        out_time = [0] * n
        post_str = [''] * n
        cur_edge = head[:]
        stack = [0]
        timer = 0

        while stack:
            u = stack[-1]
            v = cur_edge[u]
            if v != -1:
                cur_edge[u] = nxt[v]
                in_time[v] = timer
                stack.append(v)
            else:
                post_str[timer] = s[u]
                out_time[u] = timer
                timer += 1
                stack.pop()

        t = '#' + '#'.join(post_str) + '#'
        m = len(t)
        p = [0] * m
        c = r = 0
        for i in range(m):
            if i < r:
                p[i] = min(r - i, p[2 * c - i])
            while i + 1 + p[i] < m and i - 1 - p[i] >= 0 and t[i + 1 + p[i]] == t[i - 1 - p[i]]:
                p[i] += 1
            if i + p[i] > r:
                c, r = i, i + p[i]

        return [p[in_time[i] + out_time[i] + 1] >= out_time[i] - in_time[i] + 1 for i in range(n)]
