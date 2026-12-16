import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2780_minimum_index_of_a_valid_split/python'))

import pytest

from Solution2780_MinimumIndexOfAValidSplit_Approach2 import Solution2780_MinimumIndexOfAValidSplit_Approach2


def test_example1():
    assert Solution2780_MinimumIndexOfAValidSplit_Approach2().minimumIndex([1, 2, 2, 2]) == 2


def test_example2():
    assert Solution2780_MinimumIndexOfAValidSplit_Approach2().minimumIndex([2, 1, 3, 1, 1, 1, 7, 1, 2, 1]) == 4


def test_example3():
    assert Solution2780_MinimumIndexOfAValidSplit_Approach2().minimumIndex([3, 3, 3, 3, 7, 2, 2]) == -1
