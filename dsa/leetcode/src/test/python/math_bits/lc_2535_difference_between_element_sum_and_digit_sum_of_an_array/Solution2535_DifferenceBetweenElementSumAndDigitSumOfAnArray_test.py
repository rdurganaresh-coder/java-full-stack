import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2535_difference_between_element_sum_and_digit_sum_of_an_array/python'))

import pytest

from Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray import Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray


def test_example1():
    assert Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray().differenceOfSum([1, 15, 6, 3]) == 9


def test_example2():
    assert Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray().differenceOfSum([1, 2, 3, 4]) == 0
