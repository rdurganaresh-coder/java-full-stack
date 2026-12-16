import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2787_ways_to_express_an_integer_as_sum_of_powers/python'))

import pytest

from Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3 import Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3


def test_example1():
    assert Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3().numberOfWays(10, 2) == 1


def test_example2():
    assert Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3().numberOfWays(4, 1) == 2
