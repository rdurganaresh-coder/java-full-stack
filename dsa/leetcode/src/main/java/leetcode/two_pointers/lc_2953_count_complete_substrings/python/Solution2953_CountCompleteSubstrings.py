# Problem: Count Complete Substrings
# Approach: Count Complete Substrings
# Source: https://leetcode.com/problems/count-complete-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2953_CountCompleteSubstrings:
    def countCompleteSubstrings(self, word: str, k: int) -> int:
        n=len(word)
        last=0
        ans=0

        # aba 2

        def solve(start, end):
            unique_char=1
            result=0
            while unique_char <=26 and (unique_char*k)<=(end-start+1) :
                i=start
                d=[0]*26
                good = 0
                windowLength = unique_char*k
                for j in range(start, end+1):
                    ch =word[j]
                    d[ord(ch)-ord('a')]+=1

                    if d[ord(ch)-ord('a')]==k:
                        good+=1
                    elif d[ord(ch)-ord('a')]==k+1:
                        good-=1

                    if (j-i+1)>windowLength:
                        if d[ord(word[i])-ord('a')]==k:
                            good-=1
                        elif d[ord(word[i])-ord('a')]==k+1:
                            good+=1


                        d[ord(word[i])-ord('a')]-=1
                        i+=1

                    if good==unique_char:
                        result+=1


                unique_char+=1
            return result

        for i in range(1, n+1):
            if i==n or abs(ord(word[i])-ord(word[i-1]))>2:
                ans+=solve(last,i-1)
                last=i
        return ans
