import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1822_sign_of_the_product_of_an_array/python'))

import pytest

from Solution1822_SignOfTheProductOfAnArray_Approach3 import Solution1822_SignOfTheProductOfAnArray_Approach3


def test_example1():
    assert Solution1822_SignOfTheProductOfAnArray_Approach3().arraySign([-1, -2, -3, -4, 3, 2, 1]) == 1


def test_example2():
    assert Solution1822_SignOfTheProductOfAnArray_Approach3().arraySign([1, 5, 0, 2, -3]) == 0


def test_example3():
    assert Solution1822_SignOfTheProductOfAnArray_Approach3().arraySign([-1, 1, -1, 1, -1]) == -1
