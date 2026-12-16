import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2171_removing_minimum_number_of_magic_beans/python'))

import pytest

from Solution2171_RemovingMinimumNumberOfMagicBeans import Solution2171_RemovingMinimumNumberOfMagicBeans


def test_example1():
    assert Solution2171_RemovingMinimumNumberOfMagicBeans().minimumRemoval([4, 1, 6, 5]) == 4


def test_example2():
    assert Solution2171_RemovingMinimumNumberOfMagicBeans().minimumRemoval([2, 10, 3, 2]) == 7
