import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0699_falling_squares/python'))

import pytest

from Solution0699_FallingSquares_Approach2 import Solution0699_FallingSquares_Approach2


def test_example1():
    assert Solution0699_FallingSquares_Approach2().fallingSquares([[1, 2], [2, 3], [6, 1]]) == [2, 5, 5]


def test_example2():
    assert Solution0699_FallingSquares_Approach2().fallingSquares([[100, 100], [200, 100]]) == [100, 100]
