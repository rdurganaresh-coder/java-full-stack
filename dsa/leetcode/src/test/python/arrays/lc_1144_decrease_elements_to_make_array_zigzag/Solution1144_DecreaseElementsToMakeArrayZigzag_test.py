import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1144_decrease_elements_to_make_array_zigzag/python'))

import pytest

from Solution1144_DecreaseElementsToMakeArrayZigzag import Solution1144_DecreaseElementsToMakeArrayZigzag


def test_example1():
    assert Solution1144_DecreaseElementsToMakeArrayZigzag().movesToMakeZigzag([1, 2, 3]) == 2


def test_example2():
    assert Solution1144_DecreaseElementsToMakeArrayZigzag().movesToMakeZigzag([9, 6, 1, 6, 2]) == 4
