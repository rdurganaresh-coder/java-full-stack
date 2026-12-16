import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2274_maximum_consecutive_floors_without_special_floors/python'))

import pytest

from Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors import Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors


def test_example1():
    assert Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors().maxConsecutive(2, 9, [4, 6]) == 3


def test_example2():
    assert Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors().maxConsecutive(6, 8, [7, 6, 8]) == 0
