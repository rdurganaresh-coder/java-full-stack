import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3345_smallest_divisible_digit_product_i/python'))

import pytest

from Solution3345_SmallestDivisibleDigitProductI_Approach2 import Solution3345_SmallestDivisibleDigitProductI_Approach2


def test_example1():
    assert Solution3345_SmallestDivisibleDigitProductI_Approach2().smallestNumber(10, 2) == 10


def test_example2():
    assert Solution3345_SmallestDivisibleDigitProductI_Approach2().smallestNumber(15, 3) == 16
