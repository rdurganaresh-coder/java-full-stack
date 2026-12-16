# Problem: Construct the Lexicographically Largest Valid Sequence
# Approach: Backtracking+bitset||C++ beats 100% Py3
# Source: https://leetcode.com/problems/construct-the-lexicographically-largest-valid-sequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3:
    def constructDistancedSequence(self, n: int) -> List[int]:
        az=n*2-1
        ans=[0]*az
        def dfs(pos, viz=0):
            if pos==az:
                return viz.bit_count()==n
            if ans[pos]!=0:
                return dfs(pos+1, viz)
            for j in range(n, 0, -1):
                if (viz>>j)&1==1: 
                    continue
                next_pos=pos+j if j>1 else pos

                if next_pos>=az or ans[next_pos]!=0:
                    continue
                ans[pos]=ans[next_pos]=j
                viz|=(1<<j)

                if dfs(pos+1, viz):
                    return True
                ans[pos]=ans[next_pos]=0
                viz&=(~(1<<j))
            return False

        dfs(0)
        return ans
