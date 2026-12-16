# Problem: Number of Ways Where Square of Number Is Equal to Product of Two Numbers
# Approach: Two Pointers + Hash | O(n^2) Time 
# Source: https://leetcode.com/problems/number-of-ways-where-square-of-number-is-equal-to-product-of-two-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers:
    def numTriplets(self, nums1: List[int], nums2: List[int]) -> int:
        nums1.sort()
        nums2.sort()
        def countTriplets(numsA, numsB):
            cnt = Counter(numsB)
            count  = 0
            for i in range(len(numsA)):
                target = numsA[i] * numsA[i]
                j, k = 0, len(numsB) - 1
                while j < k:
                    if numsB[j] * numsB[k] > target:
                        k -= 1
                    elif numsB[j] * numsB[k] < target:
                        j += 1
                    else:
                        if numsB[j] == numsB[k]:
                            # compute combination: 
                            # C(cnt[j], 2) = cnt[j]! / (cnt[j] - 2)! * 2! = (cnt[j] * (cnt[j] - 1)) / 2
                            count += (cnt[numsB[j]] * (cnt[numsB[j]] - 1) // 2)
                            break
                        else:
                            count += cnt[numsB[j]] * cnt[numsB[k]]
                            val_j, val_k = numsB[j], numsB[k]
                        while j < k and numsB[j] == val_j:
                            j += 1
                        while j < k and numsB[k] == val_k:
                            k -= 1
            return count
        return countTriplets(nums1, nums2) + countTriplets(nums2, nums1)
