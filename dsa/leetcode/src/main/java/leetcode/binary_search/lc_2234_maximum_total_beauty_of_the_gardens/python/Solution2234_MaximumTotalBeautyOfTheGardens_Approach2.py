# Problem: Maximum Total Beauty of the Gardens
# Approach: IMPLEMENTATION
# Source: https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List
class Solution2234_MaximumTotalBeautyOfTheGardens_Approach2:
    def maximumBeauty(self, flowers: List[int], free: int, target: int, full: int, partial: int) -> int: 
        # 排序贪心，先灌满容易满足的，再挨个反悔
        n = len(flowers); flowers = [0] + flowers; flowers.sort()
        L = len(flowers)
        while (L - 1 >= 1 and free - max(0, target - flowers[L - 1]) >= 0): # 把 Flower 变成 FULL
            free -= max(0, target - flowers[L - 1]) 
            L -= 1

        # 目前 [L, -1] 全 FULL， 挨个反悔。

        j = sum = ans = 0 # j: [1, j] 淹没/变一样     sum: Σf[:j] 

        # free: [L, -1] 全 FULL， 剩下的水   

        while 1: # 枚举 L

            # 双指针， 随着 L ↑, free ↑, j & sum ↑，  

            while (j + 1) < L and flowers[j + 1] * (j + 1) <= free + (sum + flowers[j + 1]): 
                sum += flowers[j + 1]; j += 1

            fir = ((free + sum) // j) if j else 0
            fir = min(fir, target - 1)

            ans = max(ans,  fir * partial + (n - L + 1) * full)  

            if L > n: break
            if (target - flowers[L] <= 0): break # 不合法反悔
            free += target - flowers[L]; L += 1
        return ans
