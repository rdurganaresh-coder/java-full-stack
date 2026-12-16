# Problem: Minimum Operations to Make Array Equal
# Approach: 🎯Interview-Friendly Solution || O(1) TIME AND SPACE  ✅️ ||🧠Simple Math using AP Formula 
# Source: https://leetcode.com/problems/minimum-operations-to-make-array-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1551_MinimumOperationsToMakeArrayEqual:
    def minOperations(self, n: int) -> int:
        a=2 # First term
        mid=n//2 # Num_Of_Terms
        res=0 
        if n%2==0:
            mid-=1
            res+=n//2
        l=2*mid # Last term
        res+=mid*((a+l)//2) #sum of terms formula n/2*(a+l)
        return res
