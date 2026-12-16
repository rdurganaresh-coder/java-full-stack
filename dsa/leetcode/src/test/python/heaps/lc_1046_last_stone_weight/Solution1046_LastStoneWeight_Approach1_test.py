import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1046_last_stone_weight/python'))

import pytest

from Solution1046_LastStoneWeight_Approach1 import Solution1046_LastStoneWeight_Approach1


def test_example1():
    assert Solution1046_LastStoneWeight_Approach1().lastStoneWeight([2, 7, 4, 1, 8, 1]) == 1


def test_example2():
    assert Solution1046_LastStoneWeight_Approach1().lastStoneWeight([1]) == 1
