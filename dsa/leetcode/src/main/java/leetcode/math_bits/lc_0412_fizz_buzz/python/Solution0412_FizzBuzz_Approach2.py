# Problem: Fizz Buzz
# Approach: ✨ Clean & Simple Solution | 🧠 Easy Explanation | 🚀 Straightforward Approach | Beats 💯%
# Source: https://leetcode.com/problems/fizz-buzz/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0412_FizzBuzz_Approach2:
    def fizzBuzz(self, n: int) -> List[str]:
        result = []

        for i in range(1, n + 1):
            if i % 3 == 0 and i % 5 == 0:
                result.append("FizzBuzz")
            elif i % 3 == 0:
                result.append("Fizz")
            elif i % 5 == 0:
                result.append("Buzz")
            else:
                result.append(str(i))

        return result
