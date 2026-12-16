import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2610_convert_an_array_into_a_2d_array_with_conditions/python'))

import pytest

from Solution2610_ConvertAnArrayIntoA2dArrayWithConditions import Solution2610_ConvertAnArrayIntoA2dArrayWithConditions


def test_example1():
    assert Solution2610_ConvertAnArrayIntoA2dArrayWithConditions().findMatrix([1, 3, 4, 1, 2, 3, 1]) == [[1, 3, 4, 2], [1, 3], [1]]


def test_example2():
    assert Solution2610_ConvertAnArrayIntoA2dArrayWithConditions().findMatrix([1, 2, 3, 4]) == [[4, 3, 2, 1]]
