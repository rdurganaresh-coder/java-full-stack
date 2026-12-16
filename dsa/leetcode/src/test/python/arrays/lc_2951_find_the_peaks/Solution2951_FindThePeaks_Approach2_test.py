import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2951_find_the_peaks/python'))

import pytest

from Solution2951_FindThePeaks_Approach2 import Solution2951_FindThePeaks_Approach2


def test_example1():
    assert sorted(map(repr, Solution2951_FindThePeaks_Approach2().findPeaks([2, 4, 4]))) == sorted(map(repr, []))


def test_example2():
    assert sorted(map(repr, Solution2951_FindThePeaks_Approach2().findPeaks([1, 4, 3, 8, 5]))) == sorted(map(repr, [1, 3]))
