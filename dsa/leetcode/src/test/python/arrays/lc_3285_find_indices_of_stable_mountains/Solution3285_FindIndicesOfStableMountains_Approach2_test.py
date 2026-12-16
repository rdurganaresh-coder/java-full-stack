import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3285_find_indices_of_stable_mountains/python'))

import pytest

from Solution3285_FindIndicesOfStableMountains_Approach2 import Solution3285_FindIndicesOfStableMountains_Approach2


def test_example1():
    assert sorted(map(repr, Solution3285_FindIndicesOfStableMountains_Approach2().stableMountains([1, 2, 3, 4, 5], 2))) == sorted(map(repr, [3, 4]))


def test_example2():
    assert sorted(map(repr, Solution3285_FindIndicesOfStableMountains_Approach2().stableMountains([10, 1, 10, 1, 10], 3))) == sorted(map(repr, [1, 3]))


def test_example3():
    assert sorted(map(repr, Solution3285_FindIndicesOfStableMountains_Approach2().stableMountains([10, 1, 10, 1, 10], 10))) == sorted(map(repr, []))
