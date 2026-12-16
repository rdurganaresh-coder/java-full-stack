import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0605_can_place_flowers/python'))

import pytest

from Solution0605_CanPlaceFlowers_Approach1 import Solution0605_CanPlaceFlowers_Approach1


def test_example1():
    assert Solution0605_CanPlaceFlowers_Approach1().canPlaceFlowers([1, 0, 0, 0, 1], 1) == True


def test_example2():
    assert Solution0605_CanPlaceFlowers_Approach1().canPlaceFlowers([1, 0, 0, 0, 1], 2) == False
