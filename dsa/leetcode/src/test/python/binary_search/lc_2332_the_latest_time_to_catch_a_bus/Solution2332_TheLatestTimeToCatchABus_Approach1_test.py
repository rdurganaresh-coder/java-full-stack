import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2332_the_latest_time_to_catch_a_bus/python'))

import pytest

from Solution2332_TheLatestTimeToCatchABus_Approach1 import Solution2332_TheLatestTimeToCatchABus_Approach1


def test_example1():
    assert Solution2332_TheLatestTimeToCatchABus_Approach1().latestTimeCatchTheBus([10, 20], [2, 17, 18, 19], 2) == 16


def test_example2():
    assert Solution2332_TheLatestTimeToCatchABus_Approach1().latestTimeCatchTheBus([20, 30, 10], [19, 13, 26, 4, 25, 11, 21], 2) == 20
