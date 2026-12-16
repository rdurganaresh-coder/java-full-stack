import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1969_minimum_non_zero_product_of_the_array_elements/python'))

import pytest

from Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2 import Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2


def test_example1():
    assert Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2().minNonZeroProduct(1) == 1


def test_example2():
    assert Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2().minNonZeroProduct(2) == 6


def test_example3():
    assert Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2().minNonZeroProduct(3) == 1512
