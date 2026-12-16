# Problem: Choose K Elements With Maximum Sum
# Approach: In-Depth Explanation 💯 Intuitive ✅
# Source: https://leetcode.com/problems/choose-k-elements-with-maximum-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3478_ChooseKElementsWithMaximumSum_Approach1:
    def findMaxSum(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:
        res = [0] * len(nums1)
        lasttotal = 0
        last = -1

        minHeap = [[num, i] for i, num in enumerate(nums1)]
        heapq.heapify(minHeap)

        heap2 = []
        curtotal = 0
        while minHeap:
            val, idx = heapq.heappop(minHeap)

            if val == last:
                res[idx] = lasttotal
                heapq.heappush(heap2, nums2[idx])
                curtotal += nums2[idx]
                last = val
            else:
                last = val
                while heap2 and len(heap2) > k:
                    v = heapq.heappop(heap2)
                    curtotal -= v

                res[idx] = curtotal
                lasttotal = curtotal
                curtotal += nums2[idx]
                heapq.heappush(heap2, nums2[idx])

        return res
