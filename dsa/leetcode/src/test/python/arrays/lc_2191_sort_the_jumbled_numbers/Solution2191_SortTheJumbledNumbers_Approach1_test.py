import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2191_sort_the_jumbled_numbers/python'))

import pytest

from Solution2191_SortTheJumbledNumbers_Approach1 import Solution2191_SortTheJumbledNumbers_Approach1


def test_example1():
    assert Solution2191_SortTheJumbledNumbers_Approach1().sortJumbled([8, 9, 4, 0, 2, 1, 3, 5, 7, 6], [991, 338, 38]) == [338, 38, 991]


def test_example2():
    assert Solution2191_SortTheJumbledNumbers_Approach1().sortJumbled([0, 1, 2, 3, 4, 5, 6, 7, 8, 9], [789, 456, 123]) == [123, 456, 789]
