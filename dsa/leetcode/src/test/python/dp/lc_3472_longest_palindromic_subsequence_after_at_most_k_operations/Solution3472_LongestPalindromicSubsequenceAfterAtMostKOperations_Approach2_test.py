import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3472_longest_palindromic_subsequence_after_at_most_k_operations/python'))

import pytest

from Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2 import Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2


def test_example1():
    assert Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2().longestPalindromicSubsequence('abced', 2) == 3


def test_example2():
    assert Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2().longestPalindromicSubsequence('aaazzz', 4) == 6
