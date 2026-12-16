import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0967_numbers_with_same_consecutive_differences/python'))

import pytest

from Solution0967_NumbersWithSameConsecutiveDifferences_Approach1 import Solution0967_NumbersWithSameConsecutiveDifferences_Approach1


def test_example1():
    assert sorted(map(repr, Solution0967_NumbersWithSameConsecutiveDifferences_Approach1().numsSameConsecDiff(3, 7))) == sorted(map(repr, [181, 292, 707, 818, 929]))


def test_example2():
    assert sorted(map(repr, Solution0967_NumbersWithSameConsecutiveDifferences_Approach1().numsSameConsecDiff(2, 1))) == sorted(map(repr, [10, 12, 21, 23, 32, 34, 43, 45, 54, 56, 65, 67, 76, 78, 87, 89, 98]))
