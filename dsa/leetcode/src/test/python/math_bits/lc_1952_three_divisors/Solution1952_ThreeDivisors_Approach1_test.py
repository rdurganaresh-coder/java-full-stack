import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1952_three_divisors/python'))

import pytest

from Solution1952_ThreeDivisors_Approach1 import Solution1952_ThreeDivisors_Approach1


def test_example1():
    assert Solution1952_ThreeDivisors_Approach1().isThree(2) == False


def test_example2():
    assert Solution1952_ThreeDivisors_Approach1().isThree(4) == True
