import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2245_maximum_trailing_zeros_in_a_cornered_path/python'))

import pytest

from Solution2245_MaximumTrailingZerosInACorneredPath import Solution2245_MaximumTrailingZerosInACorneredPath


def test_example1():
    assert Solution2245_MaximumTrailingZerosInACorneredPath().maxTrailingZeros([[23, 17, 15, 3, 20], [8, 1, 20, 27, 11], [9, 4, 6, 2, 21], [40, 9, 1, 10, 6], [22, 7, 4, 5, 3]]) == 3


def test_example2():
    assert Solution2245_MaximumTrailingZerosInACorneredPath().maxTrailingZeros([[4, 3, 2], [7, 6, 1], [8, 8, 8]]) == 0
