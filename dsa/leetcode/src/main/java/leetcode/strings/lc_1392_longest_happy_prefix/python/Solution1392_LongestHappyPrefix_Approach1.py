# Problem: Longest Happy Prefix
# Approach: LONGEST HAPPY STRING SOLUTION WITH A COMPLETE LOGICAL AND UNDERSTANDABLE APPROACH
# Source: https://leetcode.com/problems/longest-happy-prefix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1392_LongestHappyPrefix_Approach1:
    def longestPrefix(self, s: str) -> str:
        b=int((len(s)+1)*-1)
        maxi=""
        for i in range(len(s)-1):
            for j in range(((i+1)*-1),b,-1):
                if((s[:i+1])==(s[j:])):
                    maxi=s[:i+1]
                break
        if(maxi==""):
            return ""
        return maxi
