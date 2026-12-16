import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1679_max_number_of_k_sum_pairs/python'))

import pytest

from Solution1679_MaxNumberOfKSumPairs_Approach2 import Solution1679_MaxNumberOfKSumPairs_Approach2


def test_example1():
    assert Solution1679_MaxNumberOfKSumPairs_Approach2().maxOperations([1, 2, 3, 4], 5) == 2


def test_example2():
    assert Solution1679_MaxNumberOfKSumPairs_Approach2().maxOperations([3, 1, 3, 4, 3], 6) == 1
