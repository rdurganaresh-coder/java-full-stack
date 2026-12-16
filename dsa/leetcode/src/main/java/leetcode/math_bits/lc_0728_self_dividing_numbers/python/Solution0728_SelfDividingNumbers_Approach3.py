# Problem: Self Dividing Numbers
# Approach: ✅Simple Iterative Solution | Java & Python | Clean & Easy to Understand | C++, Java, Python
# Source: https://leetcode.com/problems/self-dividing-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0728_SelfDividingNumbers_Approach3:
    def selfDividingNumbers(self, left: int, right: int) -> list[int]:
        ans = []
        for i in range(left, right + 1):
            n = i
            flag = True
            while n > 0:
                rem = n % 10
                if rem == 0 or i % rem != 0:
                    flag = False
                    break
                n //= 10
            if flag:
                ans.append(i)
        return ans
