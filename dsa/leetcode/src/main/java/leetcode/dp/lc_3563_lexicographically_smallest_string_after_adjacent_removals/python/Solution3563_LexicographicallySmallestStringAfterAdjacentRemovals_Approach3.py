# Problem: Lexicographically Smallest String After Adjacent Removals
# Approach: Python | Easy Explanation | O(n^3)
# Source: https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3:
    def lexicographicallySmallestString(self, s: str) -> str:
        def adj(a,b):
            return abs(ord(a)-ord(b))==1 or abs(ord(a)-ord(b))==25

        n=len(s)
        deletable=[[0]*n for _ in range(n)]
        for i in range(n-1):
            if adj(s[i],s[i+1]):
                deletable[i][i+1]=1

        for length in range(3,n+1):
            for i in range(n-length+1):
                j=i+length-1
                if adj(s[i],s[j]) and deletable[i+1][j-1]:
                    deletable[i][j]=1
                    continue

                for k in range(i+1,j):
                    if deletable[i][k] and deletable[k+1][j]:
                        deletable[i][j]=1
                        break


        ans=[""]*(n+1)

        for i in range(n-1,-1,-1):
            best=s[i]+ans[i+1]
            for j in range(i+1,n):
                if deletable[i][j]:
                    best=min(best,ans[j+1])
            ans[i]=best

        return ans[0]
