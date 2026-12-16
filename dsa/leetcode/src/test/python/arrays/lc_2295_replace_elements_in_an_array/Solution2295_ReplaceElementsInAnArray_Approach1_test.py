import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2295_replace_elements_in_an_array/python'))

import pytest

from Solution2295_ReplaceElementsInAnArray_Approach1 import Solution2295_ReplaceElementsInAnArray_Approach1


def test_example1():
    assert Solution2295_ReplaceElementsInAnArray_Approach1().arrayChange([1, 2, 4, 6], [[1, 3], [4, 7], [6, 1]]) == [3, 2, 7, 1]


def test_example2():
    assert Solution2295_ReplaceElementsInAnArray_Approach1().arrayChange([1, 2], [[1, 3], [2, 1], [3, 2]]) == [2, 1]
