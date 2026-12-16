import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0972_equal_rational_numbers/python'))

import pytest

from Solution0972_EqualRationalNumbers_Approach2 import Solution0972_EqualRationalNumbers_Approach2


def test_example1():
    assert Solution0972_EqualRationalNumbers_Approach2().isRationalEqual('0.(52)', '0.5(25)') == True


def test_example2():
    assert Solution0972_EqualRationalNumbers_Approach2().isRationalEqual('0.1666(6)', '0.166(66)') == True


def test_example3():
    assert Solution0972_EqualRationalNumbers_Approach2().isRationalEqual('0.9(9)', '1.') == True
