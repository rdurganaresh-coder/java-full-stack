# Problem: Count the Number of Substrings With Dominant Ones
# Approach: ⚡️Solution of the Day || 🎯99.92% Beats ||💤All in One Solution
# Source: https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import bisect

class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3(object):
    def numberOfSubstrings(self, s):
        """
        :type s: str
        :rtype: int
        """

        n=len(s)

        c1=[0]*(n+1)

        for i in range(1,n+1):
            c1[i]=c1[i-1] + (1 if s[i-1]=='1' else 0)

        total_ones=c1[-1]

        next_zero=[0]*n

        curr_zero_pos=n

        for i in range(n-1,-1,-1):
            next_zero[i]=curr_zero_pos
            if s[i]=='0':
                curr_zero_pos=i

        total=0

        for i in range(n):
            curr_zero_count= (1 if s[i]=='0' else 0)
            curr_zero_pos=i
            next_zero_pos=next_zero[i]

            for cz in range(201):

                if (total_ones-c1[i])<curr_zero_count**2:
                    break

                curr_valid_one_pos=bisect.bisect_left(
                    c1,
                    c1[i]+curr_zero_count**2,
                    curr_zero_pos+1,
                    next_zero_pos+1
                )

                total+=next_zero_pos+1-curr_valid_one_pos

                if next_zero_pos==n:
                    break
                curr_zero_pos=next_zero_pos
                next_zero_pos=next_zero[curr_zero_pos]
                curr_zero_count+=1


        return total
