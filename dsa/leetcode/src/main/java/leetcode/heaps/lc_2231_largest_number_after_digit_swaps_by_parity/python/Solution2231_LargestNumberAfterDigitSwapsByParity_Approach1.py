# Problem: Largest Number After Digit Swaps by Parity
# Approach: Choose Between Hashmap & List
# Source: https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1:
    def largestInteger(self, num: int) -> int:
        # digits = list(str(num))
        # odd = {}
        # even = {}
        # for i,d in enumerate(digits):
        #     d = int(d)
        #     if d % 2 == 1:
        #         odd[i] = d
        #     else:
        #         even[i] = d

        # odd_values = sorted(odd.values(), reverse = True)
        # even_values = sorted(even.values(), reverse = True)
        # ans = [0] * len(digits)

        # for i, index in enumerate(odd):
        #     ans[index] = odd_values[i]

        # for i, index in enumerate(even):
        #     ans[index] = even_values[i]

        # return int("".join(map(str, ans)))

        odd = []
        even = []
        digits = list(str(num))
        for d in digits:
            d = int(d)
            if d % 2 == 1:
                odd.append(d)
            else:
                even.append(d)
        even.sort(reverse = True)
        odd.sort(reverse = True)
        odd_pointer, even_pointer = 0, 0
        ans = ""
        for d in digits:
            if int(d) % 2 == 1:
                ans += str(odd[odd_pointer])
                odd_pointer += 1
            else:
                ans += str(even[even_pointer])
                even_pointer += 1
        return int(ans)
