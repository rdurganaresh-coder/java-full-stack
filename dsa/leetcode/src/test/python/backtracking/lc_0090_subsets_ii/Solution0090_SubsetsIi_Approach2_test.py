import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0090_subsets_ii/python'))

import pytest

from Solution0090_SubsetsIi_Approach2 import Solution0090_SubsetsIi_Approach2


def test_example1():
    assert sorted(map(repr, Solution0090_SubsetsIi_Approach2().subsetsWithDup([1, 2, 2]))) == sorted(map(repr, [[], [1], [1, 2], [1, 2, 2], [2], [2, 2]]))


def test_example2():
    assert sorted(map(repr, Solution0090_SubsetsIi_Approach2().subsetsWithDup([0]))) == sorted(map(repr, [[], [0]]))
