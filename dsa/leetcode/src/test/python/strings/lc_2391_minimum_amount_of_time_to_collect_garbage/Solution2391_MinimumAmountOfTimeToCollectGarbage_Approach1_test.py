import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2391_minimum_amount_of_time_to_collect_garbage/python'))

import pytest

from Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1 import Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1


def test_example1():
    assert Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1().garbageCollection(['G', 'P', 'GP', 'GG'], [2, 4, 3]) == 21


def test_example2():
    assert Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1().garbageCollection(['MMM', 'PGM', 'GP'], [3, 10]) == 37
