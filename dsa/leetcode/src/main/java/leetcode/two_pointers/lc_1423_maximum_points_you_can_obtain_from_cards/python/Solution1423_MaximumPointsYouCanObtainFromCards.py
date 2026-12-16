# Problem: Maximum Points You Can Obtain from Cards
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1423_MaximumPointsYouCanObtainFromCards:

    def maxScore(self, cardPoints: List[int], k: int) -> int:

        n = len(cardPoints)



        score = maxScore = sum(cardPoints[:k])



        for i in range(1, k + 1):

            score += cardPoints[-i] - cardPoints[k - i]

            maxScore = max(maxScore, score)



        return maxScore
