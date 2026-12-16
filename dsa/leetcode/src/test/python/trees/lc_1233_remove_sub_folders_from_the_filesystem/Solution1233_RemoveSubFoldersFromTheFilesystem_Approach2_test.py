import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1233_remove_sub_folders_from_the_filesystem/python'))

import pytest

from Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2 import Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2


def test_example1():
    assert sorted(map(repr, Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2().removeSubfolders(['/a', '/a/b', '/c/d', '/c/d/e', '/c/f']))) == sorted(map(repr, ['/a', '/c/d', '/c/f']))


def test_example2():
    assert sorted(map(repr, Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2().removeSubfolders(['/a', '/a/b/c', '/a/b/d']))) == sorted(map(repr, ['/a']))


def test_example3():
    assert sorted(map(repr, Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2().removeSubfolders(['/a/b/c', '/a/b/ca', '/a/b/d']))) == sorted(map(repr, ['/a/b/c', '/a/b/ca', '/a/b/d']))
