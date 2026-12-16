# Problem: Most Frequent Prime
# Approach: 🟡🟡🔴21Savage- a lot of things to learn, 🟡PrimeSieve,🟡 spiral matrix like Travel,🟡 Concatenation
# Source: https://leetcode.com/problems/most-frequent-prime/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3044_MostFrequentPrime_Approach2:
    def mostFrequentPrime(self, grid: List[List[int]]) -> int:
        n = len(grid)
        m = len(grid[0])

        #shit is simple first i should creat and fill the  [temp] array 

        #then in step 2 i will do the isprime and mostfrequet and biggest


        # direct = [(0,1), (1,0), (0,-1), (-1,0),  (1,1),(1,-1),(-1,1), (-1,-1) ]
        direct = [(i,j) for i in range(-1,2) for j in range(-1,2) if (i,j)!=(0,0) ]

        # direct = []
        # for i in range(-1,2):
        #     for j in range(-1,2):
        #         if (i,j)!=(0,0):
        #             direct.append((i,j))
    #---------------------------------------------------------------------
        res = []
        for r in range(n):
            for c in range(m):

                temp = [grid[r][c] ]

                for d in range(8): #cause only 8 direction possible
                    t = grid[r][c]
                    dx,dy = direct[d]

                    x,y = r,c

                    while True:
                        nx,ny = x+dx, y+dy
                        if (0<=nx<n and 0<=ny<m):
                            t = t*10 + grid[nx][ny]
                            temp.append(t)
                        else:
                            break

                        x,y = nx, ny


                res.extend(temp)     #DUBBLE MAG AK47 EXTEEEEEEEENDOOOOD GRIP

        # print(res)
#----------------------------------------------------------------------------

    #THIS TEMPLATE NOT NEEDED AS THIS WILL FILL UP A LOT OF TABLE SHIT
    #------------------------------------------
        # N = max(res)+1

        # isprime = [True]*N
        # isprime[0], isprime[1] = False, False

        # for p in range(2, int(N**0.5)+1):
        #     if isprime[p]:
        #         for i in range(p*p, N, p):
        #             isprime[i]= False
    #------------------------------------------
    #dp based template for prime sieve fastere
        @cache
        def isprime(x):
            if x < 2: return False

            d = 2
            while d*d <= x:
                if x%d==0: return False
                d += 1
            return True
    #------------------------------------------


    #------------------------------------------
        # primes = [x for x in res if (x>10 and isprime[x]==True)]
        primes = [x for x in res if (x>10 and isprime(x)==True)]

        if len(primes)==0: return -1
        # print(f"{primes=}")

        f = Counter(primes)
        maxv = max(f.values())

        ans = 0
        for k,v in f.items():
            if v==maxv:
                ans = max(ans,k)
        return ans
    #------------------------------------------
