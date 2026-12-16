# Problem: Maximum Product of First and Last Elements of a Subsequence
# Approach: 💀 Heap + Two Pointers
# Source: https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1:
    def maximumProduct(self, nums: List[int], m: int) -> int:
        # Set up heaps of (rightVal, rightIdx)
        negMaxHeap, posMaxHeap, negMinHeap, posMinHeap = [], [], [], []
        for idx, val in enumerate(nums):
            if val < 0:
                heapq.heappush(negMaxHeap, (val, idx)) # Highest negative numbers first
                heapq.heappush(negMinHeap, (-val, idx)) # Lowest negative numbers first
            else:
                heapq.heappush(posMaxHeap, (-val, idx)) # Highest positive numbers first
                heapq.heappush(posMinHeap, (val, idx)) # Lowest positive numbers first

        # Highest positive/negative, lowest positive/negative and their repsective indices
        highPos, highPosIdx = -inf, -1
        highNeg, highNegIdx = inf, -1
        lowPos, lowPosIdx = inf, -1
        lowNeg, lowNegIdx = -inf, -1

        maxProduct = -inf
        for leftIdx, leftVal in enumerate(nums):
            # Update highest positive
            if (highPos != None) and highPosIdx < leftIdx + m - 1:
                # Gap is less than m, need to find another highest positive
                while posMaxHeap and posMaxHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(posMaxHeap)

                if posMaxHeap:
                    # This one should work
                    highPos, highPosIdx = heapq.heappop(posMaxHeap)
                    highPos *= -1
                else:
                    highPos, highPosIdx = None, None

            # Update highest negative
            if (highNeg != None) and highNegIdx < leftIdx + m - 1:
                while negMaxHeap and negMaxHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(negMaxHeap)

                if negMaxHeap:
                    highNeg, highNegIdx = heapq.heappop(negMaxHeap)
                else:
                    highNeg, highNegIdx = None, None

            # Update lowest positive
            if (lowPos != None) and lowPosIdx < leftIdx + m - 1:
                while posMinHeap and posMinHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(posMinHeap)

                if posMinHeap:
                    lowPos, lowPosIdx = heapq.heappop(posMinHeap)
                else:
                    lowPos, lowPosIdx = None, None

            # Update lowest negative
            if (lowNeg != None) and lowNegIdx < leftIdx + m - 1:
                while negMinHeap and negMinHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(negMinHeap)

                if negMinHeap:
                    lowNeg, lowNegIdx = heapq.heappop(negMinHeap)
                    lowNeg *= -1
                else:
                    lowNeg, lowNegIdx = None, None

            # Get the max product for this leftVal
            product = -inf
            if leftVal < 0:
                if highNeg != None:
                    product = leftVal * highNeg
                else:
                    # Ran out of negatives, use lowest positive to minimize negative product
                    if lowPos != None:
                        product = leftVal * lowPos
            else: # leftVal >= 0
                if highPos != None:
                    product = leftVal * highPos
                else:
                    # Ran out of positives, use lowest negative to minimize negative product
                    if lowNeg != None:
                        product = leftVal * lowNeg
            maxProduct = max(maxProduct, product)

        return maxProduct
