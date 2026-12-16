import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1720_decode_xored_array/python'))

import pytest

from Solution1720_DecodeXoredArray import Solution1720_DecodeXoredArray


def test_example1():
    assert Solution1720_DecodeXoredArray().decode([1, 2, 3], 1) == [1, 0, 2, 1]


def test_example2():
    assert Solution1720_DecodeXoredArray().decode([6, 2, 7, 3], 4) == [4, 2, 0, 7, 4]
