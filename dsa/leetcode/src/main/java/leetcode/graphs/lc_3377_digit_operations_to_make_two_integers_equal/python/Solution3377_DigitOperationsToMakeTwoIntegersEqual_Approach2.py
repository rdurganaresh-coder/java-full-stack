# Problem: Digit Operations to Make Two Integers Equal
# Approach: IS THIS THE LONGEST MEDIUM ON LC? WTF
# Source: https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2:
    def minOperations(self, n: int, m: int) -> int:

        def prime(num):
            if num < 2:
                return False
            if num % 2 == 0:
                return num == 2
            if num % 3 == 0:
                return num == 3
            i = 5
            while i * i <= num:
                if num % i == 0 or num % (i + 2) == 0:
                    return False
                i += 6
            return True

        if prime(n) or prime(m):
            return -1

        if n == m:
            return n

        def digits(num):
            d = []
            while num:
                d.append(num % 10)
                num //= 10
            d = d[::-1]
            return d

        d_n = digits(n)
        d_m = digits(m)
        len_d = len(d_n)
        l = 10 ** (len_d - 1)
        r = (10 ** len_d) - 1
        adjl = {}

        def make_adjl( adjl , d_n , l , r ):
            num = int("".join( map( str , d_n ) ))
            if num in adjl:
                return
            adjl[num] = {}
            for i in range(len(d_n)):
                value = d_n[i]
                if value:
                    d_n[i] = value - 1
                    new_num = int("".join( map( str , d_n ) ))
                    if not prime(new_num):
                        if new_num >= l:
                            adjl[num][new_num] = new_num
                            make_adjl( adjl , d_n , l , r )
                d_n[i] = value
                if value != 9:
                    d_n[i] = value + 1
                    new_num = int("".join( map( str , d_n ) ))
                    if not prime(new_num):
                        if new_num <= r:
                            adjl[num][new_num] = new_num
                            make_adjl( adjl , d_n , l , r )
                d_n[i] = value

        make_adjl( adjl , d_n , l , r )

        heap = [ (n , n) ]
        visited = [ 0 ] * (r - l + 1)
        distance_nodes = { i : float('inf') for i in range(l , r + 1) }
        distance_nodes[n] = n

        while heap:
            weight , node = heapq.heappop( heap )

            if visited[node - l]:
                continue
            visited[node - l] = 1

            if node == m:
                return weight

            if node in adjl:
                for next_node , next_weight in adjl[node].items():
                    if not visited[next_node - l] and distance_nodes[node] + adjl[node][next_node] < distance_nodes[next_node]:
                        distance_nodes[next_node] = distance_nodes[node] + adjl[node][next_node]
                        heapq.heappush( heap , ( weight + next_weight , next_node ) )

        return -1
