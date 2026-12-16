import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0137_single_number_ii/python'))

import pytest

from Solution0137_SingleNumberIi import Solution0137_SingleNumberIi


def test_example1():
    assert Solution0137_SingleNumberIi().singleNumber([2, 2, 3, 2]) == 3


def test_example2():
    assert Solution0137_SingleNumberIi().singleNumber([0, 1, 0, 1, 0, 1, 99]) == 99
