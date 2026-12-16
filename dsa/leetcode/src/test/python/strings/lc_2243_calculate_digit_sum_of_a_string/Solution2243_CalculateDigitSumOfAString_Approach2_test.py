import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2243_calculate_digit_sum_of_a_string/python'))

import pytest

from Solution2243_CalculateDigitSumOfAString_Approach2 import Solution2243_CalculateDigitSumOfAString_Approach2


def test_example1():
    assert Solution2243_CalculateDigitSumOfAString_Approach2().digitSum('11111222223', 3) == '135'


def test_example2():
    assert Solution2243_CalculateDigitSumOfAString_Approach2().digitSum('00000000', 3) == '000'
