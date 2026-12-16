import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1982_find_array_given_subset_sums/python'))

import pytest

from Solution1982_FindArrayGivenSubsetSums_Approach1 import Solution1982_FindArrayGivenSubsetSums_Approach1


def test_example1():
    assert Solution1982_FindArrayGivenSubsetSums_Approach1().recoverArray(3, [-3, -2, -1, 0, 0, 1, 2, 3]) == [1, 2, -3]


def test_example2():
    assert Solution1982_FindArrayGivenSubsetSums_Approach1().recoverArray(2, [0, 0, 0, 0]) == [0, 0]


def test_example3():
    assert Solution1982_FindArrayGivenSubsetSums_Approach1().recoverArray(4, [0, 0, 5, 5, 4, -1, 4, 9, 9, -1, 4, 3, 4, 8, 3, 8]) == [0, -1, 4, 5]
