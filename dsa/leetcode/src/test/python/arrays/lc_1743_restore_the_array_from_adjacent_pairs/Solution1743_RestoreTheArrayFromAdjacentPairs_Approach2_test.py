import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1743_restore_the_array_from_adjacent_pairs/python'))

import pytest

from Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2 import Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2


def test_example1():
    assert sorted(map(repr, Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2().restoreArray([[2, 1], [3, 4], [3, 2]]))) == sorted(map(repr, [1, 2, 3, 4]))


def test_example2():
    assert sorted(map(repr, Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2().restoreArray([[4, -2], [1, 4], [-3, 1]]))) == sorted(map(repr, [-2, 4, 1, -3]))


def test_example3():
    assert sorted(map(repr, Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2().restoreArray([[100000, -100000]]))) == sorted(map(repr, [100000, -100000]))
