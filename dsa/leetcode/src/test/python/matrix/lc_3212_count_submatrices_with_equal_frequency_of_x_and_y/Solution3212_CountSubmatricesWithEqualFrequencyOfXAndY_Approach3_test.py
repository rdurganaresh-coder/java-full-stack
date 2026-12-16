import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y/python'))

import pytest

from Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3 import Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3


def test_example1():
    assert Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3().numberOfSubmatrices([['X', 'Y', '.'], ['Y', '.', '.']]) == 3


def test_example2():
    assert Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3().numberOfSubmatrices([['X', 'X'], ['X', 'Y']]) == 0


def test_example3():
    assert Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3().numberOfSubmatrices([['.', '.'], ['.', '.']]) == 0
