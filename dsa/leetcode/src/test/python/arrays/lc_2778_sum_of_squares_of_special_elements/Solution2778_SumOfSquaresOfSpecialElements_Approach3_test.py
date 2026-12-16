import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2778_sum_of_squares_of_special_elements/python'))

import pytest

from Solution2778_SumOfSquaresOfSpecialElements_Approach3 import Solution2778_SumOfSquaresOfSpecialElements_Approach3


def test_example1():
    assert Solution2778_SumOfSquaresOfSpecialElements_Approach3().sumOfSquares([1, 2, 3, 4]) == 21


def test_example2():
    assert Solution2778_SumOfSquaresOfSpecialElements_Approach3().sumOfSquares([2, 7, 1, 19, 18, 3]) == 63
