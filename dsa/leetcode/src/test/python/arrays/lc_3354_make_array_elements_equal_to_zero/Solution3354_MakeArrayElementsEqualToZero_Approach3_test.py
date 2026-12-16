import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3354_make_array_elements_equal_to_zero/python'))

import pytest

from Solution3354_MakeArrayElementsEqualToZero_Approach3 import Solution3354_MakeArrayElementsEqualToZero_Approach3


def test_example1():
    assert Solution3354_MakeArrayElementsEqualToZero_Approach3().countValidSelections([1, 0, 2, 0, 3]) == 2


def test_example2():
    assert Solution3354_MakeArrayElementsEqualToZero_Approach3().countValidSelections([2, 3, 4, 0, 4, 1, 0]) == 0
