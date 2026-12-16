import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0075_sort_colors/python'))

import pytest

from Solution0075_SortColors_Approach2 import Solution0075_SortColors_Approach2


def test_example1():
    assert Solution0075_SortColors_Approach2().sortColors([2, 0, 2, 1, 1, 0]) == [0, 0, 1, 1, 2, 2]


def test_example2():
    assert Solution0075_SortColors_Approach2().sortColors([2, 0, 1]) == [0, 1, 2]
