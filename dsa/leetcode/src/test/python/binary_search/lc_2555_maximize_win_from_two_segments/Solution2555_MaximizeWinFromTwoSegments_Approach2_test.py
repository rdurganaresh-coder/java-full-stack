import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2555_maximize_win_from_two_segments/python'))

import pytest

from Solution2555_MaximizeWinFromTwoSegments_Approach2 import Solution2555_MaximizeWinFromTwoSegments_Approach2


def test_example1():
    assert Solution2555_MaximizeWinFromTwoSegments_Approach2().maximizeWin([1, 1, 2, 2, 3, 3, 5], 2) == 7


def test_example2():
    assert Solution2555_MaximizeWinFromTwoSegments_Approach2().maximizeWin([1, 2, 3, 4], 0) == 2
