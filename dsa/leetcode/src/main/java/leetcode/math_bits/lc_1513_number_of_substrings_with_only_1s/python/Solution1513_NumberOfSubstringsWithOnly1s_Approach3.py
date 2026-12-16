# Problem: Number of Substrings With Only 1s
# Approach: ⚡️Solution of the Day || 🎯98.98% Beats || ✅ Step by Step Explanation
# Source: https://leetcode.com/problems/number-of-substrings-with-only-1s/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1513_NumberOfSubstringsWithOnly1s_Approach3(object):
    def numSub(self, s):
        lyst = s.split("0")
        cnt = 0
        for i in lyst:
            cnt += len(i)*(len(i)+1)//2
        return cnt %(10**9+7)
