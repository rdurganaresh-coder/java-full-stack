import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1299_replace_elements_with_greatest_element_on_right_side/python'))

import pytest

from Solution1299_ReplaceElementsWithGreatestElementOnRightSide import Solution1299_ReplaceElementsWithGreatestElementOnRightSide


def test_example1():
    assert Solution1299_ReplaceElementsWithGreatestElementOnRightSide().replaceElements([17, 18, 5, 4, 6, 1]) == [18, 6, 6, 6, 1, -1]


def test_example2():
    assert Solution1299_ReplaceElementsWithGreatestElementOnRightSide().replaceElements([400]) == [-1]
