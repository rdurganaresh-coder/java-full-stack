import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0222_count_complete_tree_nodes/python'))

import pytest

from Solution0222_CountCompleteTreeNodes_Approach2 import Solution0222_CountCompleteTreeNodes_Approach2


def test_example1():
    assert Solution0222_CountCompleteTreeNodes_Approach2().countNodes([1, 2, 3, 4, 5, 6]) == 6


def test_example2():
    assert Solution0222_CountCompleteTreeNodes_Approach2().countNodes([]) == 0


def test_example3():
    assert Solution0222_CountCompleteTreeNodes_Approach2().countNodes([1]) == 1
