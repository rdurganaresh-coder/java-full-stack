# Problem: Using a Robot to Print the Lexicographically Smallest String
# Approach: CPP / JAVA / PYTHON ||🫅Greedy ||👍100% beats ||😊easy to understand
# Source: https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach2(object):
    def robotWithString(self, s):
        """
        :type s: str
        :rtype: str
        """
        from collections import Counter

        freq = Counter(s)
        st = []
        res = []

        def min_char(freq):
            for i in range(26):
                ch = chr(ord('a') + i)
                if freq[ch] > 0:
                    return ch
            return 'a'

        for ch in s:
            st.append(ch)
            freq[ch] -= 1
            while st and st[-1] <= min_char(freq):
                res.append(st.pop())

        while st:
            res.append(st.pop())

        return ''.join(res)
