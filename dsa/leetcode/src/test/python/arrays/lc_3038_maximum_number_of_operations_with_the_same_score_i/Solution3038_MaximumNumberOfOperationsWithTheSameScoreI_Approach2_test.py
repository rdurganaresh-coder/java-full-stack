import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3038_maximum_number_of_operations_with_the_same_score_i/python'))

import pytest

from Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2 import Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2


def test_example1():
    assert Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2().maxOperations([3, 2, 1, 4, 5]) == 2


def test_example2():
    assert Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2().maxOperations([1, 5, 3, 3, 4, 1, 3, 2, 2, 3]) == 2


def test_example3():
    assert Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2().maxOperations([5, 3]) == 1
