import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition/python'))

import pytest

from Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2 import Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2


def test_example1():
    assert Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2().numSubseq([3, 5, 6, 7], 9) == 4


def test_example2():
    assert Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2().numSubseq([3, 3, 6, 8], 10) == 6


def test_example3():
    assert Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2().numSubseq([2, 3, 3, 4, 6, 7], 12) == 61
