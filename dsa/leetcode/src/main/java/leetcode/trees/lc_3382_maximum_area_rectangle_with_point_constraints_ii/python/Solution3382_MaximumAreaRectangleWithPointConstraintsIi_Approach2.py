# Problem: Maximum Area Rectangle With Point Constraints II
# Approach: Segment tree | Based on the hints | Python3
# Source: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class ST:
    def __init__(self,n):
        self.n=n
        self.st=[-inf]*(2*n)
    def query(self,l,r):
        l+=self.n
        r+=self.n+1
        res=-inf
        while l<r:
            if l&1:
                res=max(res,self.st[l])
                l+=1
            if r&1:
                r-=1
                res=max(res,self.st[r])
            l>>=1
            r>>=1
        return res
    def update(self,i,v):
        node=i+self.n
        self.st[node]=v
        while node>1:
            self.st[node>>1]=max(self.st[node],self.st[node^1])
            node>>=1
class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2:
    def maxRectangleArea(self, xCoord: List[int], yCoord: List[int]) -> int:
        Y=list(sorted(set(yCoord)))
        st=ST(len(Y))
        y2i={Y[i]:i for i in range(len(Y))}
        x2ys=defaultdict(list)
        for i in range(len(xCoord)): x2ys[xCoord[i]].append(yCoord[i])
        mxPrevX={y:-inf for y in Y}
        res=-1
        for x2 in sorted(x2ys.keys()):
            ys=list(sorted(x2ys[x2]))
            for i in range(len(ys)-1):
                y1=ys[i];y2=ys[i+1]
                x11=mxPrevX[y1];x12=mxPrevX[y2]
                if x11==x12 and x11!=-inf:
                    x1=x11
                    if st.query(y2i[y1]+1,y2i[y2]-1)<x1: res=max(res,(x2-x1)*(y2-y1))
            for y in ys:
                st.update(y2i[y],x2)
                mxPrevX[y]=max(mxPrevX[y],x2)
        return res
