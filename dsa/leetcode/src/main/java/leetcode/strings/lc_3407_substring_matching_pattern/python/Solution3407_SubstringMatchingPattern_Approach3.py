# Problem: Substring Matching Pattern
# Approach: Simple and Easy Python 3 Approach with Detailed Line-by-Line Explanation
# Source: https://leetcode.com/problems/substring-matching-pattern/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3407_SubstringMatchingPattern_Approach3:
    def hasMatch(self, s: str, p: str) -> bool:

        # Length of the input string
        n = len(s)

        # Split the pattern into prefix and suffix based on the '*' wildcard
        parts = p.split("*")
        prefix, suffix = parts[0], parts[1]

        # Calculate the lengths of the prefix and suffix
        p_len, s_len = len(prefix), len(suffix)

        # Initialize flags to track whether prefix and suffix are found
        # If the prefix is empty, it's considered already matched
        prefix_found = True if len(prefix) == 0 else False
        # If the suffix is empty, it's considered already matched
        suffix_found = True if len(suffix) == 0 else False

        # Use a pointer `i` to iterate through the string `s`
        i = 0
        while i < n - s_len + 1:  # Ensure we leave enough room for the suffix to match
            # Check if the prefix matches at the current position
            if not prefix_found and s[i:i + p_len] == prefix:
                prefix_found = True  # Mark prefix as found
                i += p_len  # Skip the prefix length to avoid redundant checks
                continue  # Continue to the next iteration

            # Check if the suffix matches after the prefix is found
            elif prefix_found and s[i:i + s_len] == suffix:
                suffix_found = True  # Mark suffix as found
                break  # Exit the loop early as we have a match

            # Increment the pointer to check the next position
            i += 1

        # Return True only if both prefix and suffix are found
        return prefix_found and suffix_found
