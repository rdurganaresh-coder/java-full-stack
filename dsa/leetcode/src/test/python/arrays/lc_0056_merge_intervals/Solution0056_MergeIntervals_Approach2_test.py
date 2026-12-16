import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0056_merge_intervals/python'))

import pytest

from Solution0056_MergeIntervals_Approach2 import Solution0056_MergeIntervals_Approach2


def test_example1():
    assert Solution0056_MergeIntervals_Approach2().merge([[1, 3], [2, 6], [8, 10], [15, 18]]) == [[1, 6], [8, 10], [15, 18]]


def test_example2():
    assert Solution0056_MergeIntervals_Approach2().merge([[1, 4], [4, 5]]) == [[1, 5]]


def test_example3():
    assert Solution0056_MergeIntervals_Approach2().merge([[4, 7], [1, 4]]) == [[1, 7]]
