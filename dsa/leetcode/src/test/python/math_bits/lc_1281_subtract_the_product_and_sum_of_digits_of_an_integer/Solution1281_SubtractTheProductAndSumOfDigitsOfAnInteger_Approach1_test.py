import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1281_subtract_the_product_and_sum_of_digits_of_an_integer/python'))

import pytest

from Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1 import Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1


def test_example1():
    assert Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1().subtractProductAndSum(234) == 15


def test_example2():
    assert Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1().subtractProductAndSum(4421) == 21
