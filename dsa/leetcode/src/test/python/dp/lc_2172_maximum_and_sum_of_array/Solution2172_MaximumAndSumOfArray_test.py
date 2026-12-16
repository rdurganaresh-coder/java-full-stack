import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2172_maximum_and_sum_of_array/python'))

import pytest

from Solution2172_MaximumAndSumOfArray import Solution2172_MaximumAndSumOfArray


def test_example1():
    assert Solution2172_MaximumAndSumOfArray().maximumANDSum([1, 2, 3, 4, 5, 6], 3) == 9


def test_example2():
    assert Solution2172_MaximumAndSumOfArray().maximumANDSum([1, 3, 10, 4, 7, 1], 9) == 24
