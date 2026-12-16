# Problem: Check If All 1's Are at Least Length K Places Away
# Approach: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
# Source: https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3:
    def kLengthApart(self, nums, k):
        last_occurred = -1
        for i, num in enumerate(nums):
            if num == 1:
                if last_occurred != -1 and i - last_occurred - 1 < k:
                    return False
                last_occurred = i
        return True
