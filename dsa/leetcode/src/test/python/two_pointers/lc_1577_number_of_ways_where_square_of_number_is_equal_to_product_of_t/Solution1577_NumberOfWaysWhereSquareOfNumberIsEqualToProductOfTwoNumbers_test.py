import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1577_number_of_ways_where_square_of_number_is_equal_to_product_of_t/python'))

import pytest

from Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers import Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers


def test_example1():
    assert Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers().numTriplets([7, 4], [5, 2, 8, 9]) == 1


def test_example2():
    assert Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers().numTriplets([1, 1], [1, 1, 1]) == 9


def test_example3():
    assert Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers().numTriplets([7, 7, 8, 3], [1, 2, 9, 7]) == 2
