import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3007_maximum_number_that_sum_of_the_prices_is_less_than_or_equal_to/python'))

import pytest

from Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK import Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK


def test_example1():
    assert Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK().findMaximumNumber(9, 1) == 6


def test_example2():
    assert Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK().findMaximumNumber(7, 2) == 9
