# Problem: Get the Maximum Score
# Approach: Beginner + Advanced Two Pointers Solutions!
# Source: https://leetcode.com/problems/get-the-maximum-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1537_GetTheMaximumScore_Approach3:
    def maxSum(self, nums1: List[int], nums2: List[int]) -> int:
        ans = i = j = 0
        curr1, curr2 = nums1[0], nums2[0]
        m, n = len(nums1), len(nums2)
        while i < m or j < n:
            if i == m:
                curr2 += sum(nums2[j+1:n])
                j = n
                break
            elif j == n:
                curr1 += sum(nums1[i+1:m])
                i = m
                break
            if nums1[i] == nums2[j]:
                ans += max(curr1, curr2)
                i += 1
                j += 1
                curr1 = nums1[i] if i != m else 0
                curr2 = nums2[j] if j != n else 0
            elif nums1[i] < nums2[j]:
                i += 1
                curr1 += nums1[i] if i != m else 0
            elif nums1[i] > nums2[j]:
                j += 1
                curr2 += nums2[j] if j != n else 0
        return (ans + max(curr1, curr2)) % (10**9 + 7)
