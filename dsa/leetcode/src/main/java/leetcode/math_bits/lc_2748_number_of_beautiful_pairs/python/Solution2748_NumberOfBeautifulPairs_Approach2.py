# Problem: Number of Beautiful Pairs
# Approach: simple solution 
# Source: https://leetcode.com/problems/number-of-beautiful-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2748_NumberOfBeautifulPairs_Approach2(object):
    def pgcd_algorithme_euclide(self,a,b):
        while(b!=0):
         reste=a%b
         a=b
         b=reste
        return a
    def countBeautifulPairs(self, nums):
        cpt=0
        taille=len(nums)
        for  i in range(taille):
         for j in range(i+1,taille):
           if self.pgcd_algorithme_euclide(int(str(nums[i])[0]),nums[j]%10)==1:
             cpt+=1
        return cpt
