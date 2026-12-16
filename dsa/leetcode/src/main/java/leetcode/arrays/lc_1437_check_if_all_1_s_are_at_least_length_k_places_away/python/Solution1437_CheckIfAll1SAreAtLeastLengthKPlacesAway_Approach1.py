# Problem: Check If All 1's Are at Least Length K Places Away
# Approach: ⚡️Solution of the Day || 🎯99.99% Beats || ✅ Step by Step Explanation
# Source: https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1(object):
    def kLengthApart(self, nums, k):

        distance = 0
        found = False

        for num in nums:
            if num == 1:

                if distance <= k and found:
                    return False 

                found = True

                distance = 0

            distance += 1

        return True
