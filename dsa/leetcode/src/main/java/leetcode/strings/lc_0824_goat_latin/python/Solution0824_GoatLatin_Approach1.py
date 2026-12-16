# Problem: Goat Latin
# Approach: BRUTE FORCE APPROACH AND EASIEST TO UNDERSTAND FROM ALL THE SOLUTIONS
# Source: https://leetcode.com/problems/goat-latin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0824_GoatLatin_Approach1(object):
    def toGoatLatin(self, sentence):
        vowels='AEIOUaeiou'
        l=sentence.split()
        l2=[]
        for i in range(len(l)):
            if l[i][0] in vowels:
                a=l[i]+'ma'+('a'*(i+1))
                l2.append(a)
            else:
                x=l[i][:1]
                b=l[i][1:]+x+'ma'+('a'*(i+1))
                l2.append(b)
        return ' '.join(l2)
