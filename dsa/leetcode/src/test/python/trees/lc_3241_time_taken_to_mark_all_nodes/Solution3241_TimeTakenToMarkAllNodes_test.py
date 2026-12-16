import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3241_time_taken_to_mark_all_nodes/python'))

import pytest

from Solution3241_TimeTakenToMarkAllNodes import Solution3241_TimeTakenToMarkAllNodes


def test_example1():
    assert Solution3241_TimeTakenToMarkAllNodes().timeTaken([[0, 1], [0, 2]]) == [2, 4, 3]


def test_example2():
    assert Solution3241_TimeTakenToMarkAllNodes().timeTaken([[0, 1]]) == [1, 2]


def test_example3():
    assert Solution3241_TimeTakenToMarkAllNodes().timeTaken([[2, 4], [0, 1], [2, 3], [0, 2]]) == [4, 6, 3, 5, 5]
