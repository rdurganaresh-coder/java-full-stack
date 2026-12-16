# Problem: Take Gifts From the Richest Pile
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/take-gifts-from-the-richest-pile/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2558_TakeGiftsFromTheRichestPile_Approach3:
    def pickGifts(self, gifts: List[int], k: int) -> int:
        # Create a max-heap from the 'gifts' array (negating values to simulate max-heap)
        gifts_heap = [-gift for gift in gifts]
        heapq.heapify(gifts_heap)

        # Perform the operation 'k' times
        for _ in range(k):
            # Get the maximum element from the heap (top element)
            max_element = -heapq.heappop(gifts_heap)

            # Insert the floor of the square root of the maximum element back into the heap
            heapq.heappush(gifts_heap, -math.isqrt(max_element))

        # Accumulate the sum of the elements in the heap
        number_of_remaining_gifts = -sum(gifts_heap)

        return number_of_remaining_gifts
