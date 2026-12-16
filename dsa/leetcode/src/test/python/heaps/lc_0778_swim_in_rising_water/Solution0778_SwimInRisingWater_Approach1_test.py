import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0778_swim_in_rising_water/python'))

import pytest

from Solution0778_SwimInRisingWater_Approach1 import Solution0778_SwimInRisingWater_Approach1


def test_example1():
    assert Solution0778_SwimInRisingWater_Approach1().swimInWater([[0, 2], [1, 3]]) == 3


def test_example2():
    assert Solution0778_SwimInRisingWater_Approach1().swimInWater([[0, 1, 2, 3, 4], [24, 23, 22, 21, 5], [12, 13, 14, 15, 16], [11, 17, 18, 19, 20], [10, 9, 8, 7, 6]]) == 16
