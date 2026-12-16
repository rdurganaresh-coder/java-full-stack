import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1987_number_of_unique_good_subsequences/python'))

import pytest

from Solution1987_NumberOfUniqueGoodSubsequences_Approach2 import Solution1987_NumberOfUniqueGoodSubsequences_Approach2


def test_example1():
    assert Solution1987_NumberOfUniqueGoodSubsequences_Approach2().numberOfUniqueGoodSubsequences('001') == 2


def test_example2():
    assert Solution1987_NumberOfUniqueGoodSubsequences_Approach2().numberOfUniqueGoodSubsequences('11') == 2


def test_example3():
    assert Solution1987_NumberOfUniqueGoodSubsequences_Approach2().numberOfUniqueGoodSubsequences('101') == 5
