import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1884_egg_drop_with_2_eggs_and_n_floors/python'))

import pytest

from Solution1884_EggDropWith2EggsAndNFloors import Solution1884_EggDropWith2EggsAndNFloors


def test_example1():
    assert Solution1884_EggDropWith2EggsAndNFloors().twoEggDrop(2) == 2


def test_example2():
    assert Solution1884_EggDropWith2EggsAndNFloors().twoEggDrop(100) == 14
