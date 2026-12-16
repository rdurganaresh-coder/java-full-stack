import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2188_minimum_time_to_finish_the_race/python'))

import pytest

from Solution2188_MinimumTimeToFinishTheRace import Solution2188_MinimumTimeToFinishTheRace


def test_example1():
    assert Solution2188_MinimumTimeToFinishTheRace().minimumFinishTime([[2, 3], [3, 4]], 5, 4) == 21


def test_example2():
    assert Solution2188_MinimumTimeToFinishTheRace().minimumFinishTime([[1, 10], [2, 2], [3, 4]], 6, 5) == 25
