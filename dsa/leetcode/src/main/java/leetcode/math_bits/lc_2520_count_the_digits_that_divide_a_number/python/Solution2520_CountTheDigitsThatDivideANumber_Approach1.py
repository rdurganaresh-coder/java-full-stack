# Problem: Count the Digits That Divide a Number
# Approach: Clean ✅ | Only 8 Lines ✍️ | Beats 100% 🚀 | Easy Explanation 🧠 | Beginner-Friendly 👶
# Source: https://leetcode.com/problems/count-the-digits-that-divide-a-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2520_CountTheDigitsThatDivideANumber_Approach1:
    def countDigits(self, num):
        count = 0
        temp = num

        while temp > 0:
            digit = temp % 10
            if num % digit == 0:
                count += 1
            temp //= 10

        return count
