import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0781_rabbits_in_forest/python'))

import pytest

from Solution0781_RabbitsInForest_Approach3 import Solution0781_RabbitsInForest_Approach3


def test_example1():
    assert Solution0781_RabbitsInForest_Approach3().numRabbits([1, 1, 2]) == 5


def test_example2():
    assert Solution0781_RabbitsInForest_Approach3().numRabbits([10, 10, 10]) == 11
