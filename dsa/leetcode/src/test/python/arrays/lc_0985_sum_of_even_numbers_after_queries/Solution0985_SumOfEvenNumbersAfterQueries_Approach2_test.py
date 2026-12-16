import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0985_sum_of_even_numbers_after_queries/python'))

import pytest

from Solution0985_SumOfEvenNumbersAfterQueries_Approach2 import Solution0985_SumOfEvenNumbersAfterQueries_Approach2


def test_example1():
    assert Solution0985_SumOfEvenNumbersAfterQueries_Approach2().sumEvenAfterQueries([1, 2, 3, 4], [[1, 0], [-3, 1], [-4, 0], [2, 3]]) == [8, 6, 2, 4]


def test_example2():
    assert Solution0985_SumOfEvenNumbersAfterQueries_Approach2().sumEvenAfterQueries([1], [[4, 0]]) == [0]
