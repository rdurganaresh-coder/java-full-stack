import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0077_combinations/python'))

import pytest

from Solution0077_Combinations_Approach2 import Solution0077_Combinations_Approach2


def test_example1():
    assert sorted(map(repr, Solution0077_Combinations_Approach2().combine(4, 2))) == sorted(map(repr, [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]))


def test_example2():
    assert sorted(map(repr, Solution0077_Combinations_Approach2().combine(1, 1))) == sorted(map(repr, [[1]]))
