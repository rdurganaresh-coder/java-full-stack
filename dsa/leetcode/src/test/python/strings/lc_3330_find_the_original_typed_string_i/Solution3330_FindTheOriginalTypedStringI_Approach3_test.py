import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3330_find_the_original_typed_string_i/python'))

import pytest

from Solution3330_FindTheOriginalTypedStringI_Approach3 import Solution3330_FindTheOriginalTypedStringI_Approach3


def test_example1():
    assert Solution3330_FindTheOriginalTypedStringI_Approach3().possibleStringCount('abbcccc') == 5


def test_example2():
    assert Solution3330_FindTheOriginalTypedStringI_Approach3().possibleStringCount('abcd') == 1


def test_example3():
    assert Solution3330_FindTheOriginalTypedStringI_Approach3().possibleStringCount('aaaa') == 4
