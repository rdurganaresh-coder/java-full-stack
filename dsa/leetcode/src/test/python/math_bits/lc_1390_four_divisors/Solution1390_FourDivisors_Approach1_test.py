import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1390_four_divisors/python'))

import pytest

from Solution1390_FourDivisors_Approach1 import Solution1390_FourDivisors_Approach1


def test_example1():
    assert Solution1390_FourDivisors_Approach1().sumFourDivisors([21, 4, 7]) == 32


def test_example2():
    assert Solution1390_FourDivisors_Approach1().sumFourDivisors([21, 21]) == 64


def test_example3():
    assert Solution1390_FourDivisors_Approach1().sumFourDivisors([1, 2, 3, 4, 5]) == 0
