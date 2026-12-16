import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1599_maximum_profit_of_operating_a_centennial_wheel/python'))

import pytest

from Solution1599_MaximumProfitOfOperatingACentennialWheel import Solution1599_MaximumProfitOfOperatingACentennialWheel


def test_example1():
    assert Solution1599_MaximumProfitOfOperatingACentennialWheel().minOperationsMaxProfit([8, 3], 5, 6) == 3


def test_example2():
    assert Solution1599_MaximumProfitOfOperatingACentennialWheel().minOperationsMaxProfit([10, 9, 6], 6, 4) == 7


def test_example3():
    assert Solution1599_MaximumProfitOfOperatingACentennialWheel().minOperationsMaxProfit([3, 4, 0, 5, 1], 1, 92) == -1
