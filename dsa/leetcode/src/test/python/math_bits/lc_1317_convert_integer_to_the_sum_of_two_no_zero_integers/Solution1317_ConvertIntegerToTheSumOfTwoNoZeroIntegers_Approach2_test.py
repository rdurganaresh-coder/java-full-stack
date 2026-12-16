import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers/python'))

import pytest

from Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2 import Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2


def test_example1():
    assert Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2().getNoZeroIntegers(2) == [1, 1]


def test_example2():
    assert Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2().getNoZeroIntegers(11) == [2, 9]
