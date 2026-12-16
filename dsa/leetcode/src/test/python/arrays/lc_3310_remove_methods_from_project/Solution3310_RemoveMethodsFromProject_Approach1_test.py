import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3310_remove_methods_from_project/python'))

import pytest

from Solution3310_RemoveMethodsFromProject_Approach1 import Solution3310_RemoveMethodsFromProject_Approach1


def test_example1():
    assert sorted(map(repr, Solution3310_RemoveMethodsFromProject_Approach1().remainingMethods(4, 1, [[1, 2], [0, 1], [3, 2]]))) == sorted(map(repr, [0, 1, 2, 3]))


def test_example2():
    assert sorted(map(repr, Solution3310_RemoveMethodsFromProject_Approach1().remainingMethods(5, 0, [[1, 2], [0, 2], [0, 1], [3, 4]]))) == sorted(map(repr, [3, 4]))


def test_example3():
    assert sorted(map(repr, Solution3310_RemoveMethodsFromProject_Approach1().remainingMethods(3, 2, [[1, 2], [0, 1], [2, 0]]))) == sorted(map(repr, []))
