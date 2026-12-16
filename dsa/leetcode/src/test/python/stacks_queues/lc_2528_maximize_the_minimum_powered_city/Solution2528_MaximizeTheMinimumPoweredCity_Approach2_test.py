import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2528_maximize_the_minimum_powered_city/python'))

import pytest

from Solution2528_MaximizeTheMinimumPoweredCity_Approach2 import Solution2528_MaximizeTheMinimumPoweredCity_Approach2


def test_example1():
    assert Solution2528_MaximizeTheMinimumPoweredCity_Approach2().maxPower([1, 2, 4, 5, 0], 1, 2) == 5


def test_example2():
    assert Solution2528_MaximizeTheMinimumPoweredCity_Approach2().maxPower([4, 4, 4, 4], 0, 3) == 4
