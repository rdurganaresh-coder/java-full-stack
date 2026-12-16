import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0191_number_of_1_bits/python'))

import pytest

from Solution0191_NumberOf1Bits_Approach1 import Solution0191_NumberOf1Bits_Approach1


def test_example1():
    assert Solution0191_NumberOf1Bits_Approach1().hammingWeight(11) == 3


def test_example2():
    assert Solution0191_NumberOf1Bits_Approach1().hammingWeight(128) == 1


def test_example3():
    assert Solution0191_NumberOf1Bits_Approach1().hammingWeight(2147483645) == 30
