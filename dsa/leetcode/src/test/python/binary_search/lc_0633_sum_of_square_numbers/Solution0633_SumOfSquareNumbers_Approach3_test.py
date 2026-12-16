import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0633_sum_of_square_numbers/python'))

import pytest

from Solution0633_SumOfSquareNumbers_Approach3 import Solution0633_SumOfSquareNumbers_Approach3


def test_example1():
    assert Solution0633_SumOfSquareNumbers_Approach3().judgeSquareSum(5) == True


def test_example2():
    assert Solution0633_SumOfSquareNumbers_Approach3().judgeSquareSum(3) == False
