import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1701_average_waiting_time/python'))

import pytest

from Solution1701_AverageWaitingTime import Solution1701_AverageWaitingTime


def test_example1():
    assert Solution1701_AverageWaitingTime().averageWaitingTime([[1, 2], [2, 5], [4, 3]]) == pytest.approx(5.0, abs=1e-5)


def test_example2():
    assert Solution1701_AverageWaitingTime().averageWaitingTime([[5, 2], [5, 4], [10, 3], [20, 1]]) == pytest.approx(3.25, abs=1e-5)
