# Problem: Top K Frequent Elements
# Approach: Best Solution for Arrays 🚀 in C++, Python and Java || 100% working
# Source: https://leetcode.com/problems/top-k-frequent-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0347_TopKFrequentElements_Approach3:
    def topKFrequent(self, nums, k):
        from collections import Counter
        count = Counter(nums)
        bucket = [[] for _ in range(len(nums) + 1)]
        for num, freq in count.items():
            bucket[freq].append(num)
        res = []
        for i in range(len(nums), 0, -1):
            for num in bucket[i]:
                res.append(num)
                if len(res) == k:
                    return res
