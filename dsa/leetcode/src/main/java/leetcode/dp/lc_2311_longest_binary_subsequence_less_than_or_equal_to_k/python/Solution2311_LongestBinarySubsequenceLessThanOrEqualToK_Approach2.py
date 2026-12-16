# Problem: Longest Binary Subsequence Less Than or Equal to K
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2:
    def longestSubsequence(self, s: str, k: int) -> int:
        return (i:=next((i for i in range(len(s)+1) if int(s[~i:],2)>k),len(s)))+s[:-i].count('0')
