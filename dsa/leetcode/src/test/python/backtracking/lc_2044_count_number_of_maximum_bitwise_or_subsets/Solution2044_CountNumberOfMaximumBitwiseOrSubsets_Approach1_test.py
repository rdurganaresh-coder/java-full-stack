import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2044_count_number_of_maximum_bitwise_or_subsets/python'))

import pytest

from Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1 import Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1


def test_example1():
    assert Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1().countMaxOrSubsets([3, 1]) == 2


def test_example2():
    assert Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1().countMaxOrSubsets([2, 2, 2]) == 7


def test_example3():
    assert Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1().countMaxOrSubsets([3, 2, 1, 5]) == 6
