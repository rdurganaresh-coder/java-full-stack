import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3333_find_the_original_typed_string_ii/python'))

import pytest

from Solution3333_FindTheOriginalTypedStringIi_Approach2 import Solution3333_FindTheOriginalTypedStringIi_Approach2


def test_example1():
    assert Solution3333_FindTheOriginalTypedStringIi_Approach2().possibleStringCount('aabbccdd', 7) == 5


def test_example2():
    assert Solution3333_FindTheOriginalTypedStringIi_Approach2().possibleStringCount('aabbccdd', 8) == 1


def test_example3():
    assert Solution3333_FindTheOriginalTypedStringIi_Approach2().possibleStringCount('aaabbb', 3) == 8
