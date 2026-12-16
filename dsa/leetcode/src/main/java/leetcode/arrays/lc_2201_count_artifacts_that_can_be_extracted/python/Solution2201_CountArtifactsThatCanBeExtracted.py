# Problem: Count Artifacts That Can Be Extracted
# Approach:  fully excavated
# Source: https://leetcode.com/problems/count-artifacts-that-can-be-extracted/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution2201_CountArtifactsThatCanBeExtracted:
    def digArtifacts(self, n: int, artifacts: List[List[int]], dig: List[List[int]]) -> int:
        plot = [[0]*n for _ in range(n)]

        # Mark artifact cells
        for i1, j1, i2, j2 in artifacts:
            for i in range(i1, i2+1):
                for j in range(j1, j2+1):
                    plot[i][j] = 1

        # Mark dug cells
        for i, j in dig:
            plot[i][j] = 0

        result = 0

        # Check each artifact
        for i1, j1, i2, j2 in artifacts:
            flag = 0
            for i in range(i1, i2+1):
                for j in range(j1, j2+1):
                    if plot[i][j] == 1:
                        flag = 1
                        break
                if flag == 1:
                    break
            if flag == 0:
                result += 1

        return result
