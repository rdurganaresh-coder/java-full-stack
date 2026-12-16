import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1948_delete_duplicate_folders_in_system/python'))

import pytest

from Solution1948_DeleteDuplicateFoldersInSystem_Approach3 import Solution1948_DeleteDuplicateFoldersInSystem_Approach3


def test_example1():
    assert sorted(map(repr, Solution1948_DeleteDuplicateFoldersInSystem_Approach3().deleteDuplicateFolder([['a'], ['c'], ['d'], ['a', 'b'], ['c', 'b'], ['d', 'a']]))) == sorted(map(repr, [['d'], ['d', 'a']]))


def test_example2():
    assert sorted(map(repr, Solution1948_DeleteDuplicateFoldersInSystem_Approach3().deleteDuplicateFolder([['a'], ['c'], ['a', 'b'], ['c', 'b'], ['a', 'b', 'x'], ['a', 'b', 'x', 'y'], ['w'], ['w', 'y']]))) == sorted(map(repr, [['c'], ['c', 'b'], ['a'], ['a', 'b']]))


def test_example3():
    assert sorted(map(repr, Solution1948_DeleteDuplicateFoldersInSystem_Approach3().deleteDuplicateFolder([['a', 'b'], ['c', 'd'], ['c'], ['a']]))) == sorted(map(repr, [['c'], ['c', 'd'], ['a'], ['a', 'b']]))
