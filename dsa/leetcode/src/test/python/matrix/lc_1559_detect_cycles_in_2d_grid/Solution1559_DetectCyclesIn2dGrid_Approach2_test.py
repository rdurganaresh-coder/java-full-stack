import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1559_detect_cycles_in_2d_grid/python'))

import pytest

from Solution1559_DetectCyclesIn2dGrid_Approach2 import Solution1559_DetectCyclesIn2dGrid_Approach2


def test_example1():
    assert Solution1559_DetectCyclesIn2dGrid_Approach2().containsCycle([['a', 'a', 'a', 'a'], ['a', 'b', 'b', 'a'], ['a', 'b', 'b', 'a'], ['a', 'a', 'a', 'a']]) == True


def test_example2():
    assert Solution1559_DetectCyclesIn2dGrid_Approach2().containsCycle([['c', 'c', 'c', 'a'], ['c', 'd', 'c', 'c'], ['c', 'c', 'e', 'c'], ['f', 'c', 'c', 'c']]) == True


def test_example3():
    assert Solution1559_DetectCyclesIn2dGrid_Approach2().containsCycle([['a', 'b', 'b'], ['b', 'z', 'b'], ['b', 'b', 'a']]) == False
