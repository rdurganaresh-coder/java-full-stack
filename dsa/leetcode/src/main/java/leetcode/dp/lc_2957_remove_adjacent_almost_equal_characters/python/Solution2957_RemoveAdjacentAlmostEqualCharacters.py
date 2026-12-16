# Problem: Remove Adjacent Almost-Equal Characters
# Approach: Easy python Solution || Beats 100% 🔥🔥🔥
# Source: https://leetcode.com/problems/remove-adjacent-almost-equal-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2957_RemoveAdjacentAlmostEqualCharacters:
    def removeAlmostEqualCharacters(self, word: str) -> int:
        no_of_ops=0
        i=1

        while(i<len(word)):            
            if abs(ord(word[i])-ord(word[i-1]))<=1 :
                i+=1
                no_of_ops+=1   
            i+=1
        return no_of_ops
