import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0279_perfect_squares/python'))

import pytest

from Solution0279_PerfectSquares_Approach2 import Solution0279_PerfectSquares_Approach2


def test_example1():
    assert Solution0279_PerfectSquares_Approach2().numSquares(12) == 3


def test_example2():
    assert Solution0279_PerfectSquares_Approach2().numSquares(13) == 2
