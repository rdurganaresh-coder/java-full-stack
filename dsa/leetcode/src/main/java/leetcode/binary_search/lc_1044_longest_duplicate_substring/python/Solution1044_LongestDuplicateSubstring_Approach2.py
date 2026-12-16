# Problem: Longest Duplicate Substring
# Approach:  O(n) time and space - Suffix Automation - Beats 100%
# Source: https://leetcode.com/problems/longest-duplicate-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1044_LongestDuplicateSubstring_Approach2:
    def longestDupSubstring(self, s: str) -> str:
        nxt = [{}]
        link = [-1]
        length = [0]
        occ = [0]
        end = [-1]

        last = 0

        for i, ch in enumerate(s):
            cur = len(nxt)

            nxt.append({})
            length.append(length[last] + 1)
            link.append(0)
            occ.append(1)
            end.append(i)

            p = last

            while p != -1 and ch not in nxt[p]:
                nxt[p][ch] = cur
                p = link[p]

            if p == -1:
                link[cur] = 0
            else:
                q = nxt[p][ch]

                if length[p] + 1 == length[q]:
                    link[cur] = q
                else:
                    clone = len(nxt)

                    nxt.append(nxt[q].copy())
                    length.append(length[p] + 1)
                    link.append(link[q])
                    occ.append(0)
                    end.append(end[q])

                    while p != -1 and nxt[p].get(ch) == q:
                        nxt[p][ch] = clone
                        p = link[p]

                    link[q] = link[cur] = clone

            last = cur

        # states ordered by length
        order = sorted(range(len(nxt)), key=lambda x: length[x], reverse=True)

        # propagate occurrence counts
        for state in order:
            if link[state] != -1:
                occ[link[state]] += occ[state]

        best = 0

        for state in range(1, len(nxt)):
            if occ[state] >= 2 and length[state] > length[best]:
                best = state

        L = length[best]

        if L == 0:
            return ""

        r = end[best]
        return s[r - L + 1:r + 1]
