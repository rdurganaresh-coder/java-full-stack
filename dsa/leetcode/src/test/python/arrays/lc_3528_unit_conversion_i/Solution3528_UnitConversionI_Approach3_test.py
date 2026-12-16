import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3528_unit_conversion_i/python'))

import pytest

from Solution3528_UnitConversionI_Approach3 import Solution3528_UnitConversionI_Approach3


def test_example1():
    assert Solution3528_UnitConversionI_Approach3().baseUnitConversions([[0, 1, 2], [1, 2, 3]]) == [1, 2, 6]


def test_example2():
    assert Solution3528_UnitConversionI_Approach3().baseUnitConversions([[0, 1, 2], [0, 2, 3], [1, 3, 4], [1, 4, 5], [2, 5, 2], [4, 6, 3], [5, 7, 4]]) == [1, 2, 3, 8, 10, 6, 30, 24]
