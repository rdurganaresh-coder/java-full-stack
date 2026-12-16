# Problem: Maximum Sum of Subsequence With Non-adjacent Elements
# Approach: Python3. Using Segment Tree. Kind of Clean solution. Build + Update in a single function. 
# Source: https://leetcode.com/problems/maximum-sum-of-subsequence-with-non-adjacent-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2:
    def maximumSumSubsequence(self, x: List[int], q: List[List[int]]) -> int:

        class tree_node:

            def __init__(self):
                self.l = None
                self.r = None

                self.res = [[0 for i in range(2)] for j in range(2)]

        n = len(x)
        def update(ii,jj, node, ind = -1, val = -1, mode = 1):

            if mode==0:
                if ind<ii or ind>jj:
                    return

            if ii==jj:
                if mode==0:
                    node.res[1][1] = val 
                else:
                    node.res[1][1] = x[ii] 

            else:

                m = (ii+jj)//2

                if node.l == None:
                    node.l = tree_node()
                if node.r == None:
                    node.r = tree_node()


                update(ii,m,node.l, ind,val, mode)
                update(m+1,jj,node.r, ind,val, mode)

                for i in range(2):
                    for j in range(2):
                        node.res[i][j] = max(0, 
                        node.l.res[i][0] + node.r.res[1][j], 
                        node.l.res[i][1] + node.r.res[0][j])


        root = tree_node()

        update(0,n-1,root)

        mo = (10**9) + 7
        res = 0

        for i,j in q:
            update(0,n-1,root,i,j, 0)
            res = (res + 
            max(max(l) for l in root.res) 
            )%mo

        return res
