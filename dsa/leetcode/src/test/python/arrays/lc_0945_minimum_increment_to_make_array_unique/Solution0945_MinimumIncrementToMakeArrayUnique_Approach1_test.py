import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0945_minimum_increment_to_make_array_unique/python'))

import pytest

from Solution0945_MinimumIncrementToMakeArrayUnique_Approach1 import Solution0945_MinimumIncrementToMakeArrayUnique_Approach1


def test_example1():
    assert Solution0945_MinimumIncrementToMakeArrayUnique_Approach1().minIncrementForUnique([1, 2, 2]) == 1


def test_example2():
    assert Solution0945_MinimumIncrementToMakeArrayUnique_Approach1().minIncrementForUnique([3, 2, 1, 2, 1, 7]) == 6
