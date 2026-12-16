# Problem: Check If Two String Arrays are Equivalent
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3:
    def arrayStringsAreEqual(self, word1: List[str], word2: List[str]) -> bool:
        string_index = 0
        character_index = 0
        word2_len = len(word2)
        words2_len_list = [len(s) for s in word2]

        for s in word1:
            for c in s:
                if string_index >= word2_len or c != word2[string_index][character_index]:
                    return False
                character_index += 1
                if character_index == words2_len_list[string_index]:
                    string_index += 1
                    character_index = 0

        return string_index == word2_len
