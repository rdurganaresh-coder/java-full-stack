import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2271_maximum_white_tiles_covered_by_a_carpet/python'))

import pytest

from Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2 import Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2


def test_example1():
    assert Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2().maximumWhiteTiles([[1, 5], [10, 11], [12, 18], [20, 25], [30, 32]], 10) == 9


def test_example2():
    assert Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2().maximumWhiteTiles([[10, 11], [1, 1]], 2) == 2
