# Problem: Check if Word Equals Summation of Two Words
# Approach: 1880. Check if Word Equals Summation of T... Time complexity: O(N), Space complexity: O(1)
# Source: https://leetcode.com/problems/check-if-word-equals-summation-of-two-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1880_CheckIfWordEqualsSummationOfTwoWords:
    def isSumEqual(self, first_word, second_word, target_word):
        def numerical_value(s):
            numerical_val_str = ''
            len_s = len(s)
            i = 0
            while (i < len_s):
                c = s[i]
                numerical_val_str += str(ord(c) - ord('a'))
                i += 1

            return int(numerical_val_str)

        numerical_val_1 = numerical_value(first_word)
        numerical_val_2 = numerical_value(second_word)
        numerical_val_target = numerical_value(target_word)

        return numerical_val_1 + numerical_val_2 == numerical_val_target
