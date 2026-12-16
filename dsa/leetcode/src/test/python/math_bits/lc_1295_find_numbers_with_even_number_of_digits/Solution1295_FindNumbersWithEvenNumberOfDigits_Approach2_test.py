import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1295_find_numbers_with_even_number_of_digits/python'))

import pytest

from Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2 import Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2


def test_example1():
    assert Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2().findNumbers([12, 345, 2, 6, 7896]) == 2


def test_example2():
    assert Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2().findNumbers([555, 901, 482, 1771]) == 1
