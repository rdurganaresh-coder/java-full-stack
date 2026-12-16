# Problem: Happy Number
# Approach: ✅Beats 100% ✅ EASIER THAN YOU THINK😎
# Source: https://leetcode.com/problems/happy-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0202_HappyNumber_Approach2:
    def isHappy(self, n: int) -> bool:
        if(n==1 or n==7):
            return True
        elif(n<10):
            return False
        else:
            sum =0
            while(n>0):
                temp = n%10
                sum += temp*temp
                n= n//10
            return self.isHappy(sum)
