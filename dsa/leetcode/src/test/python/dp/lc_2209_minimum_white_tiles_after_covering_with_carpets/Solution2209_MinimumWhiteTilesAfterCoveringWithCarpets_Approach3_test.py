import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2209_minimum_white_tiles_after_covering_with_carpets/python'))

import pytest

from Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3 import Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3


def test_example1():
    assert Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3().minimumWhiteTiles('10110101', 2, 2) == 2


def test_example2():
    assert Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach3().minimumWhiteTiles('11111', 2, 3) == 0
