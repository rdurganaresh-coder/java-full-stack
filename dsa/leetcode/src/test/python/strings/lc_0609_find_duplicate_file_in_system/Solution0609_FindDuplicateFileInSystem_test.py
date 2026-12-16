import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0609_find_duplicate_file_in_system/python'))

import pytest

from Solution0609_FindDuplicateFileInSystem import Solution0609_FindDuplicateFileInSystem


def test_example1():
    assert sorted(map(repr, Solution0609_FindDuplicateFileInSystem().findDuplicate(['root/a 1.txt(abcd) 2.txt(efgh)', 'root/c 3.txt(abcd)', 'root/c/d 4.txt(efgh)', 'root 4.txt(efgh)']))) == sorted(map(repr, [['root/a/2.txt', 'root/c/d/4.txt', 'root/4.txt'], ['root/a/1.txt', 'root/c/3.txt']]))


def test_example2():
    assert sorted(map(repr, Solution0609_FindDuplicateFileInSystem().findDuplicate(['root/a 1.txt(abcd) 2.txt(efgh)', 'root/c 3.txt(abcd)', 'root/c/d 4.txt(efgh)']))) == sorted(map(repr, [['root/a/2.txt', 'root/c/d/4.txt'], ['root/a/1.txt', 'root/c/3.txt']]))
