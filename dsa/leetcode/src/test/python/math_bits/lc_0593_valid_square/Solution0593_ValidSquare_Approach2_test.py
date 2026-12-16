import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0593_valid_square/python'))

import pytest

from Solution0593_ValidSquare_Approach2 import Solution0593_ValidSquare_Approach2


def test_example1():
    assert Solution0593_ValidSquare_Approach2().validSquare([0, 0], [1, 1], [1, 0], [0, 1]) == True


def test_example2():
    assert Solution0593_ValidSquare_Approach2().validSquare([0, 0], [1, 1], [1, 0], [0, 12]) == False


def test_example3():
    assert Solution0593_ValidSquare_Approach2().validSquare([1, 0], [-1, 0], [0, 1], [0, -1]) == True
