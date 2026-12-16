import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1250_check_if_it_is_a_good_array/python'))

import pytest

from Solution1250_CheckIfItIsAGoodArray_Approach3 import Solution1250_CheckIfItIsAGoodArray_Approach3


def test_example1():
    assert Solution1250_CheckIfItIsAGoodArray_Approach3().isGoodArray([12, 5, 7, 23]) == True


def test_example2():
    assert Solution1250_CheckIfItIsAGoodArray_Approach3().isGoodArray([29, 6, 10]) == True


def test_example3():
    assert Solution1250_CheckIfItIsAGoodArray_Approach3().isGoodArray([3, 6]) == False
