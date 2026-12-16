import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_3348_smallest_divisible_digit_product_ii/python'))

import pytest

from Solution3348_SmallestDivisibleDigitProductIi_Approach2 import Solution3348_SmallestDivisibleDigitProductIi_Approach2


def test_example1():
    assert Solution3348_SmallestDivisibleDigitProductIi_Approach2().smallestNumber('1234', 256) == '1488'


def test_example2():
    assert Solution3348_SmallestDivisibleDigitProductIi_Approach2().smallestNumber('12355', 50) == '12355'


def test_example3():
    assert Solution3348_SmallestDivisibleDigitProductIi_Approach2().smallestNumber('11111', 26) == '-1'
