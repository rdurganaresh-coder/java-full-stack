# Problem: Rearrange K Substrings to Form Target String
# Approach: Hash Counting |Runtime: 166ms-Beats 86.67%|24.81 MB - Beats 73.33%
# Source: https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3365_RearrangeKSubstringsToFormTargetString_Approach2:
    def isPossibleToRearrange(self, s: str, t: str, k: int) -> bool:
        n = len(s)
        m = n // k
        cnt_s = Counter(s[i:i+m]for i in range(0,n,m))
        cnt_t = Counter(t[i:i+m]for i in range(0,n,m))
        return cnt_t == cnt_s
