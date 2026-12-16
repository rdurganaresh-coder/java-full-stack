import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0312_burst_balloons/python'))

import pytest

from Solution0312_BurstBalloons import Solution0312_BurstBalloons


def test_example1():
    assert Solution0312_BurstBalloons().maxCoins([3, 1, 5, 8]) == 167


def test_example2():
    assert Solution0312_BurstBalloons().maxCoins([1, 5]) == 10
