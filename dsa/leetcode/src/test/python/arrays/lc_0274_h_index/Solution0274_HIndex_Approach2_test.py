import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0274_h_index/python'))

import pytest

from Solution0274_HIndex_Approach2 import Solution0274_HIndex_Approach2


def test_example1():
    assert Solution0274_HIndex_Approach2().hIndex([3, 0, 6, 1, 5]) == 3


def test_example2():
    assert Solution0274_HIndex_Approach2().hIndex([1, 3, 1]) == 1
