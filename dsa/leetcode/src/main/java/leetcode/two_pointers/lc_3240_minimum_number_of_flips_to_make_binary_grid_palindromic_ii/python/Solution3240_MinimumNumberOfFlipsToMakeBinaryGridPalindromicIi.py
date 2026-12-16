# Problem: Minimum Number of Flips to Make Binary Grid Palindromic II
# Approach: O(m*n) Time O(1) Space || In-Depth Explanation
# Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi:
    def minFlips(self, grid: List[List[int]]) -> int:
        m = len(grid)
        n = len(grid[0])
        ans = 0

        #1. Dealing with quadrants
        for i in range(m//2):
            for j in range(n//2):
                ones = grid[i][j] + grid[m-1-i][j] + grid[i][n-1-j] + grid[m-1-i][n-1-j]

                if ones==2 or ones==3:
                    ans+=(4-ones)
                elif ones==1:
                    ans+=1

        if (m%2)==0 and (n%2)==0:
            return ans


        #2. Dealing with middle row if there are odd # rows / middle column if there are odd # columns
        palinOnes = 0
        onechange = 0
        if m%2==1:
            for j in range(n//2):
                if grid[m//2][j]==1 and grid[m//2][n-1-j]==1:
                    palinOnes+=2
                elif grid[m//2][j] != grid[m//2][n-1-j]:
                    onechange += 1
                    ans+=1

        if n%2==1:
            for i in range(m//2):
                if grid[i][n//2]==1 and grid[m-1-i][n//2]==1:
                    palinOnes+=2
                elif grid[i][n//2] != grid[m-1-i][n//2]:
                    onechange += 1
                    ans+=1
        if palinOnes % 4 == 2 and onechange==0:
            ans+=2


        #3. Dealing with middle square if there are odd # rows and odd # columns
        if n%2==1 and m%2==1:
            if grid[m//2][n//2] == 1:
                ans+=1

        return ans
