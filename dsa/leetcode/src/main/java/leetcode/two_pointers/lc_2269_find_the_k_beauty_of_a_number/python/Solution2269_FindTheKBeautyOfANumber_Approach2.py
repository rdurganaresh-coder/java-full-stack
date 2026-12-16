# Problem: Find the K-Beauty of a Number
# Approach: Find the K-Beauty of a Number Solution
# Source: https://leetcode.com/problems/find-the-k-beauty-of-a-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2269_FindTheKBeautyOfANumber_Approach2:
    def divisorSubstrings(self, num: int, k: int) -> int:
        count=0
        s=str(num)
        for i in range(len(s)-k+1):
            if int(s[i:i+k])!=0 and num%int(s[i:i+k])==0:
                count+=1
        return count
