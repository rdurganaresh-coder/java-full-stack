import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0437_path_sum_iii/python'))

import pytest

from Solution0437_PathSumIii_Approach2 import Solution0437_PathSumIii_Approach2


def test_example1():
    assert Solution0437_PathSumIii_Approach2().pathSum([10, 5, -3, 3, 2, None, 11, 3, -2, None, 1], 8) == 3


def test_example2():
    assert Solution0437_PathSumIii_Approach2().pathSum([5, 4, 8, 11, None, 13, 4, 7, 2, None, None, 5, 1], 22) == 3
