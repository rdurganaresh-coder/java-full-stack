# Problem: Number of Even and Odd Bits
# Approach: 2595. Number of Even and Odd Bits, Time complexity: O(N), Space complexity: O(N)
# Source: https://leetcode.com/problems/number-of-even-and-odd-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2595_NumberOfEvenAndOddBits_Approach1:
    def evenOddBit(self, num):
        binary_num = format(num, 'b')

        count_even_bits = len([i for i in range(0, len(binary_num)) if i % 2 == 0 and list(reversed(binary_num))[i] == '1'])
        count_odd_bits = len([i for i in range(0, len(binary_num)) if i % 2 != 0 and list(reversed(binary_num))[i] == '1'])

        return [count_even_bits, count_odd_bits]
