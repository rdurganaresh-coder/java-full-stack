import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1749_maximum_absolute_sum_of_any_subarray/python'))

import pytest

from Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3 import Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3


def test_example1():
    assert Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3().maxAbsoluteSum([1, -3, 2, 3, -4]) == 5


def test_example2():
    assert Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3().maxAbsoluteSum([2, -5, 1, -4, 3, -2]) == 8
