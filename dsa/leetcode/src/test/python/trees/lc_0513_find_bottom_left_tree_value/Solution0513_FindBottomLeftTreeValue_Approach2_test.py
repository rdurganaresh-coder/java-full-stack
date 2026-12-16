import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0513_find_bottom_left_tree_value/python'))

import pytest

from Solution0513_FindBottomLeftTreeValue_Approach2 import Solution0513_FindBottomLeftTreeValue_Approach2


def test_example1():
    assert Solution0513_FindBottomLeftTreeValue_Approach2().findBottomLeftValue([2, 1, 3]) == 1


def test_example2():
    assert Solution0513_FindBottomLeftTreeValue_Approach2().findBottomLeftValue([1, 2, 3, 4, None, 5, 6, None, None, 7]) == 7
