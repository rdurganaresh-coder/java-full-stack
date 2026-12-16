import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0739_daily_temperatures/python'))

import pytest

from Solution0739_DailyTemperatures import Solution0739_DailyTemperatures


def test_example1():
    assert Solution0739_DailyTemperatures().dailyTemperatures([73, 74, 75, 71, 69, 72, 76, 73]) == [1, 1, 4, 2, 1, 1, 0, 0]


def test_example2():
    assert Solution0739_DailyTemperatures().dailyTemperatures([30, 40, 50, 60]) == [1, 1, 1, 0]


def test_example3():
    assert Solution0739_DailyTemperatures().dailyTemperatures([30, 60, 90]) == [1, 1, 0]
