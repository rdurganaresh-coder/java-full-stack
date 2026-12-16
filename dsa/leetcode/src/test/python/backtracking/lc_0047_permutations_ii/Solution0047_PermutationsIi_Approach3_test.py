import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0047_permutations_ii/python'))

import pytest

from Solution0047_PermutationsIi_Approach3 import Solution0047_PermutationsIi_Approach3


def test_example1():
    assert sorted(map(repr, Solution0047_PermutationsIi_Approach3().permuteUnique([1, 2, 3]))) == sorted(map(repr, [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]))
