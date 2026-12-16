import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1504_count_submatrices_with_all_ones/python'))

import pytest

from Solution1504_CountSubmatricesWithAllOnes_Approach3 import Solution1504_CountSubmatricesWithAllOnes_Approach3


def test_example1():
    assert Solution1504_CountSubmatricesWithAllOnes_Approach3().numSubmat([[1, 0, 1], [1, 1, 0], [1, 1, 0]]) == 13


def test_example2():
    assert Solution1504_CountSubmatricesWithAllOnes_Approach3().numSubmat([[0, 1, 1, 0], [0, 1, 1, 1], [1, 1, 1, 0]]) == 24
