import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2812_find_the_safest_path_in_a_grid/python'))

import pytest

from Solution2812_FindTheSafestPathInAGrid_Approach3 import Solution2812_FindTheSafestPathInAGrid_Approach3


def test_example1():
    assert Solution2812_FindTheSafestPathInAGrid_Approach3().maximumSafenessFactor([[1, 0, 0], [0, 0, 0], [0, 0, 1]]) == 0


def test_example2():
    assert Solution2812_FindTheSafestPathInAGrid_Approach3().maximumSafenessFactor([[0, 0, 1], [0, 0, 0], [0, 0, 0]]) == 2


def test_example3():
    assert Solution2812_FindTheSafestPathInAGrid_Approach3().maximumSafenessFactor([[0, 0, 0, 1], [0, 0, 0, 0], [0, 0, 0, 0], [1, 0, 0, 0]]) == 2
