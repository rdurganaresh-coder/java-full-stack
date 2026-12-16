import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1734_decode_xored_permutation/python'))

import pytest

from Solution1734_DecodeXoredPermutation_Approach3 import Solution1734_DecodeXoredPermutation_Approach3


def test_example1():
    assert Solution1734_DecodeXoredPermutation_Approach3().decode([3, 1]) == [1, 2, 3]


def test_example2():
    assert Solution1734_DecodeXoredPermutation_Approach3().decode([6, 5, 4, 6]) == [2, 4, 1, 5, 3]
