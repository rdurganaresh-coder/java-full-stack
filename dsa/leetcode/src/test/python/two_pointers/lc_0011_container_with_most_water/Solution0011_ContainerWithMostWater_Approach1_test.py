import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0011_container_with_most_water/python'))

import pytest

from Solution0011_ContainerWithMostWater_Approach1 import Solution0011_ContainerWithMostWater_Approach1


def test_example1():
    assert Solution0011_ContainerWithMostWater_Approach1().maxArea([1, 8, 6, 2, 5, 4, 8, 3, 7]) == 49


def test_example2():
    assert Solution0011_ContainerWithMostWater_Approach1().maxArea([1, 1]) == 1
