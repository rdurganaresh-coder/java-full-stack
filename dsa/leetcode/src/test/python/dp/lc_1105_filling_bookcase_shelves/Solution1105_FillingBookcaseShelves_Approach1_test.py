import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1105_filling_bookcase_shelves/python'))

import pytest

from Solution1105_FillingBookcaseShelves_Approach1 import Solution1105_FillingBookcaseShelves_Approach1


def test_example1():
    assert Solution1105_FillingBookcaseShelves_Approach1().minHeightShelves([[1, 1], [2, 3], [2, 3], [1, 1], [1, 1], [1, 1], [1, 2]], 4) == 6


def test_example2():
    assert Solution1105_FillingBookcaseShelves_Approach1().minHeightShelves([[1, 3], [2, 4], [3, 2]], 6) == 4
