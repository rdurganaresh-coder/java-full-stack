import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1208_get_equal_substrings_within_budget/python'))

import pytest

from Solution1208_GetEqualSubstringsWithinBudget import Solution1208_GetEqualSubstringsWithinBudget


def test_example1():
    assert Solution1208_GetEqualSubstringsWithinBudget().equalSubstring('abcd', 'bcdf', 3) == 3


def test_example2():
    assert Solution1208_GetEqualSubstringsWithinBudget().equalSubstring('abcd', 'cdef', 3) == 1


def test_example3():
    assert Solution1208_GetEqualSubstringsWithinBudget().equalSubstring('abcd', 'acde', 0) == 1
