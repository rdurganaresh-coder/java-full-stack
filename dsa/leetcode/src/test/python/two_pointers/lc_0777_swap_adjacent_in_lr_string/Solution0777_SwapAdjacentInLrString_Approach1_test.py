import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0777_swap_adjacent_in_lr_string/python'))

import pytest

from Solution0777_SwapAdjacentInLrString_Approach1 import Solution0777_SwapAdjacentInLrString_Approach1


def test_example1():
    assert Solution0777_SwapAdjacentInLrString_Approach1().canTransform('RXXLRXRXL', 'XRLXXRRLX') == True


def test_example2():
    assert Solution0777_SwapAdjacentInLrString_Approach1().canTransform('X', 'L') == False
