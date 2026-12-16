# Problem: Count Prime-Gap Balanced Subarrays
# Approach: Simple Python Solution | Heap and Sliding Window | No OrderedSet
# Source: https://leetcode.com/problems/count-prime-gap-balanced-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3589_CountPrimeGapBalancedSubarrays_Approach3:
    def primeSubarray(self, nums: List[int], k: int) -> int:
        # Calculate primes
        ma = max(nums)
        sieve = [True] * (ma + 1)
        sieve[0], sieve[1] = False, False 
        for i in range(2, int(math.sqrt(ma)) + 1):
            if sieve[i]:
                for j in range(i * i, ma + 1, i):
                    sieve[j] = False 

        # Use sliding window to calculate number of prime-gap subarrays
        count = 0
        max_heap = []
        min_heap = []
        remove_max = defaultdict(int)
        remove_min = defaultdict(int)
        start = 0
        l1 = l2 = -1 # last and second-to-last prime indices

        for i in range(len(nums)):
            # Add nums[i] to sliding window
            if sieve[nums[i]]:
                l1, l2 = i, l1
                heappush(max_heap, -nums[i])
                heappush(min_heap, nums[i])
            # Shrink left bound until min and max primes are gap balanced
            while max_heap and -max_heap[0] - min_heap[0] > k:
                if sieve[nums[start]]:
                    remove_max[nums[start]] += 1
                    remove_min[nums[start]] += 1
                    while remove_max[-max_heap[0]] > 0:
                        remove_max[-max_heap[0]] -= 1
                        heappop(max_heap)
                    while remove_min[min_heap[0]] > 0:
                        remove_min[min_heap[0]] -= 1
                        heappop(min_heap)
                start += 1
            # Number of indices between start and the second to last prime
            count += l2 - start + 1 if start <= l2 else 0

        return count
