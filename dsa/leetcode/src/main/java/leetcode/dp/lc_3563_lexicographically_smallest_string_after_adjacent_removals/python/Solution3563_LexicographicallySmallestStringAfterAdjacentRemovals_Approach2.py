# Problem: Lexicographically Smallest String After Adjacent Removals
# Approach: O(N^2) Modeling string as directed graph -> BFS on graph
# Source: https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


LOW = ord('a')
HIGH = ord('z')

class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2:
    def lexicographicallySmallestString(self, s: str) -> str:
        values = [0]
        values.extend(ord(char) for char in s)
        values.append(0)
        n = len(values)
        adj = [{idx+1} for idx in range(n)]
        adj[-1] = set()

        for idx in range(n-2,0,-1):
            prevSet = adj[idx-1]
            num1 = values[idx]
            for idx2 in adj[idx]:
                # consider all possibilities of idx -> idx2
                num2 = values[idx2]
                # check for consecutive chars
                # you can refactor as func to make it cleaner, but it's marginally slower
                # or you can have a single 300char wide line
                if abs(num1-num2)==1:
                    prevSet.update(adj[idx2])
                elif (num1==LOW and num2==HIGH) or (num1==HIGH and num2==LOW):
                    prevSet.update(adj[idx2])

        # BFS
        path = []
        prev = {0}
        end = n-1
        while True:
            curr = None
            currNum = HIGH+1
            for idx in prev:
                if end in adj[idx]:
                    return ''.join(path)
                for currIdx in adj[idx]:
                    val = values[currIdx]
                    if val<currNum:
                        currNum = val
                        curr = {currIdx}
                    elif val==currNum:
                        curr.add(currIdx)
            path.append(chr(currNum))
            prev = curr
