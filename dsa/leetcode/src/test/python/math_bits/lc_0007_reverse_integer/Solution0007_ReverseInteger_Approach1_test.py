import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0007_reverse_integer/python'))

import pytest

from Solution0007_ReverseInteger_Approach1 import Solution0007_ReverseInteger_Approach1


def test_example1():
    assert Solution0007_ReverseInteger_Approach1().reverse(123) == 321


def test_example2():
    assert Solution0007_ReverseInteger_Approach1().reverse(-123) == -321


def test_example3():
    assert Solution0007_ReverseInteger_Approach1().reverse(120) == 21
