# Problem: Check if One String Swap Can Make Strings Equal
# Approach: Beats 100% | Solution for LeetCode#1790
# Source: https://leetcode.com/problems/check-if-one-string-swap-can-make-strings-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3(object):
    def areAlmostEqual(self, s1, s2):
        """
        :type s1: str
        :type s2: str
        :rtype: bool
        """
        i=-1
        j=-1
        cnt=0
        for k in range(0, len(s1)):
            if s1[k]!=s2[k]:
                cnt+=1
                if i==-1: i=k
                elif j==-1: j=k

        if cnt==0: return True
        elif cnt==2 and s1[i]==s2[j] and s1[j]==s2[i]: return True

        return False
