# Problem: Check if Any Element Has Prime Frequency
# Approach: Easy code 😁 in python 💯% beats  very easy to understand ---->beginner friendly  
# Source: https://leetcode.com/problems/check-if-any-element-has-prime-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1:
    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        d=Counter(nums) # counting elements using Counter
        for i in d.values():
            if i==1: # if one count pass because it is not prime
                pass
            elif i==2: # if two count return True because it is prime
                return True
            else: # check prime or not from 3 counts 
                for j in range(2,i):
                    if i%j==0:
                        break
                else: # if no breaks it is prime so returned True
                    return True
# if no returns of true then only case to return False😁
        return False
