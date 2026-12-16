import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2472_maximum_number_of_non_overlapping_palindrome_substrings/python'))

import pytest

from Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1 import Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1


def test_example1():
    assert Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1().maxPalindromes('abaccdbbd', 3) == 2


def test_example2():
    assert Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1().maxPalindromes('adbcda', 2) == 0
