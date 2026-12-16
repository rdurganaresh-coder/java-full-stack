import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1589_maximum_sum_obtained_of_any_permutation/python'))

import pytest

from Solution1589_MaximumSumObtainedOfAnyPermutation import Solution1589_MaximumSumObtainedOfAnyPermutation


def test_example1():
    assert Solution1589_MaximumSumObtainedOfAnyPermutation().maxSumRangeQuery([1, 2, 3, 4, 5], [[1, 3], [0, 1]]) == 19


def test_example2():
    assert Solution1589_MaximumSumObtainedOfAnyPermutation().maxSumRangeQuery([1, 2, 3, 4, 5, 6], [[0, 1]]) == 11


def test_example3():
    assert Solution1589_MaximumSumObtainedOfAnyPermutation().maxSumRangeQuery([1, 2, 3, 4, 5, 10], [[0, 2], [1, 3], [1, 1]]) == 47
