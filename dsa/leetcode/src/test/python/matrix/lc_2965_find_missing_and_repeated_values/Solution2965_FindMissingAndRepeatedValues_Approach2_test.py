import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2965_find_missing_and_repeated_values/python'))

import pytest

from Solution2965_FindMissingAndRepeatedValues_Approach2 import Solution2965_FindMissingAndRepeatedValues_Approach2


def test_example1():
    assert Solution2965_FindMissingAndRepeatedValues_Approach2().findMissingAndRepeatedValues([[1, 3], [2, 2]]) == [2, 4]


def test_example2():
    assert Solution2965_FindMissingAndRepeatedValues_Approach2().findMissingAndRepeatedValues([[9, 1, 7], [8, 9, 2], [3, 4, 6]]) == [9, 5]
