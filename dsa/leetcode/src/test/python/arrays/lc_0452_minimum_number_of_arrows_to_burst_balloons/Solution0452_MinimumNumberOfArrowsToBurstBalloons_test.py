import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0452_minimum_number_of_arrows_to_burst_balloons/python'))

import pytest

from Solution0452_MinimumNumberOfArrowsToBurstBalloons import Solution0452_MinimumNumberOfArrowsToBurstBalloons


def test_example1():
    assert Solution0452_MinimumNumberOfArrowsToBurstBalloons().findMinArrowShots([[10, 16], [2, 8], [1, 6], [7, 12]]) == 2


def test_example2():
    assert Solution0452_MinimumNumberOfArrowsToBurstBalloons().findMinArrowShots([[1, 2], [3, 4], [5, 6], [7, 8]]) == 4


def test_example3():
    assert Solution0452_MinimumNumberOfArrowsToBurstBalloons().findMinArrowShots([[1, 2], [2, 3], [3, 4], [4, 5]]) == 2
