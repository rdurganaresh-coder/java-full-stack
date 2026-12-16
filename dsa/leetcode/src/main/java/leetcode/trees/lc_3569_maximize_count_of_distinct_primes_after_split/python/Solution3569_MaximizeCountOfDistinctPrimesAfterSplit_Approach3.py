# Problem: Maximize Count of Distinct Primes After Split
# Approach: Beats 85% | Segment Tree Lazy Propagation | Python
# Source: https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import sqrt
from sortedcontainers import SortedList
from collections import defaultdict

class SegmentTree:
    def __init__(self, n):
        self.n = n
        self.size = 1<<((n-1).bit_length())
        self.tree = [0]*(self.size*2)
        self.lazy = [0]*(self.size*2)

    def push(self, node):
        if self.lazy[node] == 0:
            return 

        val = self.lazy[node]
        self.tree[node<<1] += val 
        self.tree[node<<1|1] += val
        self.lazy[node<<1] += val
        self.lazy[node<<1|1]+= val
        self.lazy[node] = 0
        return

    def update(self, node, l, r, ql, qr, val):
        if qr < l or ql > r: return

        if ql <= l and qr >= r:
            self.tree[node] += val
            self.lazy[node] += val
            return

        self.push(node)
        mid = l + (r-l)//2
        self.update(node<<1, l, mid, ql, qr, val),
        self.update(node<<1|1, mid+1, r, ql, qr, val)

        self.tree[node] = max(self.tree[node<<1], self.tree[node<<1|1])
        return

    def query(self):
        return self.tree[1]

def sieve_of_eratosthenes(n):
    is_primes = [True]*(n+1)
    is_primes[0] = is_primes[1] = False

    for i in range(2, int(sqrt(n))+1):
        if is_primes[i]:
            for j in range(i*i, n+1, i):
                is_primes[j] = False
    return is_primes

class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3:
    def maximumCount(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        is_prime = sieve_of_eratosthenes(100400)

        st = SegmentTree(len(nums))

        # Dictionary to store position of prime numbers in sorted order
        pos = defaultdict(SortedList) 

        for i, e in enumerate(nums):
            if not is_prime[e]: continue
            pos[e].add(i)

        # Map to count the maximum overlapping range of unique primes
        for prime, val_pos in pos.items():
            if len(val_pos) > 1:
                st.update(1, 0, len(nums)-1, val_pos[0], val_pos[-1], 1)


        def update(idx, val):
            old = nums[idx]
            nums[idx] = val

            if is_prime[old]:
                pos[old].remove(idx)

                length = len(pos[old])
                if length > 0:
                    if idx < pos[old][0]:  
                        #Remove left overlap counts
                        other = pos[old][0] 
                        if length > 1: other -= 1 #pos[old][0] is now the corner 
                        st.update(1, 0, len(nums)-1, idx, other, -1)

                    elif idx > pos[old][-1]:
                        #Remove right overlap counts
                        other = pos[old][-1]
                        if length > 1: other += 1 #pos[old][-1] is now the corner
                        st.update(1, 0, len(nums)-1, other, idx, -1)
                else: 
                    del pos[old]

            if is_prime[val]:
                length = len(pos[val])
                if length > 0:
                    if idx < pos[val][0]:
                        #Add this left overlap
                        other = pos[val][0]
                        if length > 1: other -= 1 #Range already exists, do not add pos[val][0] twice
                        st.update(1, 0, len(nums)-1, idx, other, 1)
                    elif idx > pos[val][-1]:
                        #Add this right overlap
                        other = pos[val][-1]
                        if length > 1: other += 1 #Range already exists, do not add pos[val][-1] twice
                        st.update(1, 0, len(nums)-1, other, idx, 1)
                pos[val].add(idx)

        res = []
        for idx, val in queries:
            update(idx, val)
            res.append(len(pos.keys()) + st.query())
        return res
