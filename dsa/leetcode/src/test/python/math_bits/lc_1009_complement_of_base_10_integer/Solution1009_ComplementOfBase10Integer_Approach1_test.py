import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1009_complement_of_base_10_integer/python'))

import pytest

from Solution1009_ComplementOfBase10Integer_Approach1 import Solution1009_ComplementOfBase10Integer_Approach1


def test_example1():
    assert Solution1009_ComplementOfBase10Integer_Approach1().bitwiseComplement(5) == 2


def test_example2():
    assert Solution1009_ComplementOfBase10Integer_Approach1().bitwiseComplement(7) == 0


def test_example3():
    assert Solution1009_ComplementOfBase10Integer_Approach1().bitwiseComplement(10) == 5
