import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0959_regions_cut_by_slashes/python'))

import pytest

from Solution0959_RegionsCutBySlashes_Approach3 import Solution0959_RegionsCutBySlashes_Approach3


def test_example1():
    assert Solution0959_RegionsCutBySlashes_Approach3().regionsBySlashes([' /', '/ ']) == 2


def test_example2():
    assert Solution0959_RegionsCutBySlashes_Approach3().regionsBySlashes([' /', '  ']) == 1


def test_example3():
    assert Solution0959_RegionsCutBySlashes_Approach3().regionsBySlashes(['/\\', '\\/']) == 5
