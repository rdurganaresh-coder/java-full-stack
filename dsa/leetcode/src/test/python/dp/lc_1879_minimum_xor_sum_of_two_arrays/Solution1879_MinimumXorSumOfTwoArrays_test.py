import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1879_minimum_xor_sum_of_two_arrays/python'))

import pytest

from Solution1879_MinimumXorSumOfTwoArrays import Solution1879_MinimumXorSumOfTwoArrays


def test_example1():
    assert Solution1879_MinimumXorSumOfTwoArrays().minimumXORSum([1, 2], [2, 3]) == 2


def test_example2():
    assert Solution1879_MinimumXorSumOfTwoArrays().minimumXORSum([1, 0, 3], [5, 3, 4]) == 8
