import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0046_permutations/python'))

import pytest

from Solution0046_Permutations_Approach1 import Solution0046_Permutations_Approach1


def test_example1():
    assert sorted(map(repr, Solution0046_Permutations_Approach1().permute([1, 2, 3]))) == sorted(map(repr, [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]))


def test_example2():
    assert sorted(map(repr, Solution0046_Permutations_Approach1().permute([0, 1]))) == sorted(map(repr, [[0, 1], [1, 0]]))


def test_example3():
    assert sorted(map(repr, Solution0046_Permutations_Approach1().permute([1]))) == sorted(map(repr, [[1]]))
