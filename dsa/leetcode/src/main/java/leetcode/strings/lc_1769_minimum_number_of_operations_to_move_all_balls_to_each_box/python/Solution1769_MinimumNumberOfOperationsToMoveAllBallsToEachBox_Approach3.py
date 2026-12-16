# Problem: Minimum Number of Operations to Move All Balls to Each Box
# Approach: Beats 100% Prefix | Suffix Array Detailed Explanation 
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3:
    def minOperations(self, boxes: str) -> List[int]:
        n = len(boxes)
        distances = [0] * n

        prefixCount = 0
        prefixSum = 0

        for i in range(n):
            distances[i] = prefixCount * i - prefixSum
            if boxes[i] == '1':
                prefixCount += 1
                prefixSum += i

        suffixCount = 0
        suffixSum = 0

        for i in range(n - 1, -1, -1):
            distances[i] += suffixSum - suffixCount * i
            if boxes[i] == '1':
                suffixCount += 1
                suffixSum += i

        return distances
