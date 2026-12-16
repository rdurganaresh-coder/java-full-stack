import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2538_difference_between_maximum_and_minimum_price_sum/python'))

import pytest

from Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum import Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum


def test_example1():
    assert Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum().maxOutput(6, [[0, 1], [1, 2], [1, 3], [3, 4], [3, 5]], [9, 8, 7, 6, 10, 5]) == 24


def test_example2():
    assert Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum().maxOutput(3, [[0, 1], [1, 2]], [1, 1, 1]) == 2
