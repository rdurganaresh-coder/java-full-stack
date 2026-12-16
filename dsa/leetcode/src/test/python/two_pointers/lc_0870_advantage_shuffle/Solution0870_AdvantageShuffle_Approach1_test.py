import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0870_advantage_shuffle/python'))

import pytest

from Solution0870_AdvantageShuffle_Approach1 import Solution0870_AdvantageShuffle_Approach1


def test_example1():
    assert Solution0870_AdvantageShuffle_Approach1().advantageCount([2, 7, 11, 15], [1, 10, 4, 11]) == [2, 11, 7, 15]


def test_example2():
    assert Solution0870_AdvantageShuffle_Approach1().advantageCount([12, 24, 8, 32], [13, 25, 32, 11]) == [24, 32, 8, 12]
