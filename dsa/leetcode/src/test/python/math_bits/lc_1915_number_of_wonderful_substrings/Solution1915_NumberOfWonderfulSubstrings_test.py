import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1915_number_of_wonderful_substrings/python'))

import pytest

from Solution1915_NumberOfWonderfulSubstrings import Solution1915_NumberOfWonderfulSubstrings


def test_example1():
    assert Solution1915_NumberOfWonderfulSubstrings().wonderfulSubstrings('aba') == 4


def test_example2():
    assert Solution1915_NumberOfWonderfulSubstrings().wonderfulSubstrings('aabb') == 9


def test_example3():
    assert Solution1915_NumberOfWonderfulSubstrings().wonderfulSubstrings('he') == 2
