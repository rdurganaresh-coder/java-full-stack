# Problem: Sum of Distances
# Approach: From O(n²) to O(n) — Easiest Prefix Sum Trick Explained | C++ | Java | Python
# Source: https://leetcode.com/problems/sum-of-distances/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution2615_SumOfDistances_Approach3:
    def distance(self, nums):
        n = len(nums)
        res = [0] * n

        mp = defaultdict(list)

        for i in range(n):
            mp[nums[i]].append(i)

        for arr in mp.values():
            siz = len(arr)

            pref = [0] * siz
            pref[0] = arr[0]

            for i in range(1, siz):
                pref[i] = pref[i - 1] + arr[i]

            for i in range(siz):
                left = 0
                right = 0

                if i > 0:
                    left = i * arr[i] - pref[i - 1]

                if i < siz - 1:
                    right = (pref[siz - 1] - pref[i]) - (siz - i - 1) * arr[i]

                res[arr[i]] = left + right

        return res
