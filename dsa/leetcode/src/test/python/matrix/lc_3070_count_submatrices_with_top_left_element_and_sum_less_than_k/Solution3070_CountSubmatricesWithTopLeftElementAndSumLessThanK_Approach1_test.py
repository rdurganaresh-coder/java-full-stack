import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k/python'))

import pytest

from Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1 import Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1


def test_example1():
    assert Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1().countSubmatrices([[7, 6, 3], [6, 6, 1]], 18) == 4


def test_example2():
    assert Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1().countSubmatrices([[7, 2, 9], [1, 5, 0], [2, 6, 6]], 20) == 6
