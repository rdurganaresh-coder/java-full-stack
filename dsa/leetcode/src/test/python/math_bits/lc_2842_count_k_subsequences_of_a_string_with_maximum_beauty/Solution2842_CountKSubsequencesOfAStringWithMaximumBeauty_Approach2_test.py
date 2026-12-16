import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2842_count_k_subsequences_of_a_string_with_maximum_beauty/python'))

import pytest

from Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2 import Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2


def test_example1():
    assert Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2().countKSubsequencesWithMaxBeauty('bcca', 2) == 4


def test_example2():
    assert Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2().countKSubsequencesWithMaxBeauty('abbcd', 4) == 2
