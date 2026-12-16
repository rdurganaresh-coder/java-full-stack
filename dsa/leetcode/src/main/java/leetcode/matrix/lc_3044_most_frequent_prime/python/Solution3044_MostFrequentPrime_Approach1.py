# Problem: Most Frequent Prime
# Approach: Easiest Explanation || Simple  Math  
# Source: https://leetcode.com/problems/most-frequent-prime/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3044_MostFrequentPrime_Approach1:
    def isPrime(self, n):
        if n <= 1:
            return False
        i = 2
        while i * i <= n:
            if n % i == 0:
                return False
            i += 1
        return True

    def mostFrequentPrime(self, mat):
        n, m = len(mat), len(mat[0])
        ans = []

        directions = [(-1,0),(1,0),(0,-1),(0,1),(-1,-1),(-1,1),(1,-1),(1,1)]

        for i in range(n):
            for j in range(m):
                for dx, dy in directions:
                    num, x, y = 0, i, j
                    while 0 <= x < n and 0 <= y < m:
                        num = num*10 + mat[x][y]
                        if num > 10:
                            ans.append(num)
                        x += dx
                        y += dy

        freq = {}
        ele, maxFreq = -1, -1
        for num in ans:
            if self.isPrime(num):
                freq[num] = freq.get(num, 0) + 1
                if freq[num] > maxFreq or (freq[num] == maxFreq and num > ele):
                    ele, maxFreq = num, freq[num]
        return ele
