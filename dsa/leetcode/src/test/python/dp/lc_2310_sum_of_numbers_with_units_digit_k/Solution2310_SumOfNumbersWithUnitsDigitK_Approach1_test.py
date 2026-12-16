import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2310_sum_of_numbers_with_units_digit_k/python'))

import pytest

from Solution2310_SumOfNumbersWithUnitsDigitK_Approach1 import Solution2310_SumOfNumbersWithUnitsDigitK_Approach1


def test_example1():
    assert Solution2310_SumOfNumbersWithUnitsDigitK_Approach1().minimumNumbers(58, 9) == 2


def test_example2():
    assert Solution2310_SumOfNumbersWithUnitsDigitK_Approach1().minimumNumbers(37, 2) == -1


def test_example3():
    assert Solution2310_SumOfNumbersWithUnitsDigitK_Approach1().minimumNumbers(0, 7) == 0
