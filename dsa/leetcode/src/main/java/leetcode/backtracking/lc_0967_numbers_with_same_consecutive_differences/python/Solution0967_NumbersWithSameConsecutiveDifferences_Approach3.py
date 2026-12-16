# Problem: Numbers With Same Consecutive Differences
# Approach: Intuitive Backtracking Solution (Python) 
# Source: https://leetcode.com/problems/numbers-with-same-consecutive-differences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0967_NumbersWithSameConsecutiveDifferences_Approach3:
    def numsSameConsecDiff(self, n: int, k: int) -> List[int]:
        Final = []

        def f(ans):

            # IF WE REACHED THE LENGTH, IMPLIES WE GOT AN ANSWER
            if len(ans)==n:
                # APPEND TO FINAL ARRAY
                Final.append(int(''.join(ans)))
                return

            # WE WILL TRY NUMBERS FROM 1-9 AT FIRST DIGIT
            if len(ans)==0:
                for i in range(1,10):

                    ans.append(str(i))
                    f(ans)
                    ans.pop()

            # ELSE, 
            else:
                #  WE WILL CHECK IF LAST ENTERED NUMBER IN (ANS-K) IS >=0 , IF YES THEN APPEND AND MOVE TO NEXT INDEX
                num = int(ans[-1])-k
                if num>=0:
                    ans.append(str(num))
                    f(ans)
                    ans.pop()

                #  WE WILL CHECK IF LAST ENTERED NUMBER IN (ANS+K) IS LESS THAN 10 , IF YES THEN APPEND AND MOVE TO NEXT INDEX
                num = num+(k<<1)
                if num<10:
                    ans.append(str(num))
                    f(ans)
                    ans.pop()

        f([])

        # RETURN THE LIST AFTER CONVERTING IT TO SET TO REMOVE DUPLICATES, I KNOW THIS CAN BE PRUNED BUT I CANT 
        return list(set(Final))
