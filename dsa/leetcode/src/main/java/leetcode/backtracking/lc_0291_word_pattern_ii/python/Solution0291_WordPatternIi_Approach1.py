# Problem: Word Pattern II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/word-pattern-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0291_WordPatternIi_Approach1:
    def wordPatternMatch(self, pattern: str, s: str) -> bool:
        symbol_map = {}
        word_set = set()

        def is_match(p_index, s_index):
            # Base case: reached end of pattern
            if p_index == len(pattern):
                return s_index == len(s)  # True iff also reached end of s

            # Get current pattern character
            symbol = pattern[p_index]

            # This symbol already has an associated word
            if symbol in symbol_map:
                word = symbol_map[symbol]
                # Check if we can use it to match s[sIndex...sIndex + word.length()]
                if s[s_index : s_index + len(word)] != word:
                    return False
                # If it matches continue to match the rest
                return is_match(p_index + 1, s_index + len(word))

            # This symbol does not exist in the map
            for k in range(s_index + 1, len(s) + 1):
                new_word = s[s_index:k]
                if new_word in word_set:
                    continue
                # Create or update it
                symbol_map[symbol] = new_word
                word_set.add(new_word)
                # Continue to match the rest
                if is_match(p_index + 1, s_index + len(new_word)):
                    return True
                # Backtracking
                del symbol_map[symbol]
                word_set.remove(new_word)
            return False

        return is_match(0, 0)
