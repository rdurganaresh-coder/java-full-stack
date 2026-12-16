import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2258_escape_the_spreading_fire/python'))

import pytest

from Solution2258_EscapeTheSpreadingFire_Approach2 import Solution2258_EscapeTheSpreadingFire_Approach2


def test_example1():
    assert Solution2258_EscapeTheSpreadingFire_Approach2().maximumMinutes([[0, 2, 0, 0, 0, 0, 0], [0, 0, 0, 2, 2, 1, 0], [0, 2, 0, 0, 1, 2, 0], [0, 0, 2, 2, 2, 0, 2], [0, 0, 0, 0, 0, 0, 0]]) == 3


def test_example2():
    assert Solution2258_EscapeTheSpreadingFire_Approach2().maximumMinutes([[0, 0, 0, 0], [0, 1, 2, 0], [0, 2, 0, 0]]) == -1


def test_example3():
    assert Solution2258_EscapeTheSpreadingFire_Approach2().maximumMinutes([[0, 0, 0], [2, 2, 0], [1, 2, 0]]) == 1000000000
