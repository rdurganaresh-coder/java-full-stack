import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1562_find_latest_group_of_size_m/python'))

import pytest

from Solution1562_FindLatestGroupOfSizeM import Solution1562_FindLatestGroupOfSizeM


def test_example1():
    assert Solution1562_FindLatestGroupOfSizeM().findLatestStep([3, 5, 1, 2, 4], 1) == 4


def test_example2():
    assert Solution1562_FindLatestGroupOfSizeM().findLatestStep([3, 1, 5, 4, 2], 2) == -1
