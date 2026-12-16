# Problem: Choose K Elements With Maximum Sum
# Approach: Python Solution Using Sorting and Min-Heap w/ Comments 🚀
# Source: https://leetcode.com/problems/choose-k-elements-with-maximum-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3478_ChooseKElementsWithMaximumSum_Approach3:
    def findMaxSum(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:
        n = len(nums1)
        pairs = sorted(zip(nums1, nums2))  # Sort pairs based on nums1

        num_to_max = {}  # Stores max sum before each nums1 value
        heap = []  # Min-heap to maintain k largest n2 values
        total = 0  # Running sum of the k largest values

        for n1, n2 in pairs:
            if n1 not in num_to_max:  
                num_to_max[n1] = total  # Store the max sum before this n1

            total += n2
            heapq.heappush(heap, n2) 

            if len(heap) > k:  
                total -= heapq.heappop(heap)

        return [num_to_max[num] for num in nums1]  # Retrieve results in original order
