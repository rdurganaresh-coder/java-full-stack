import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2231_largest_number_after_digit_swaps_by_parity/python'))

import pytest

from Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1 import Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1


def test_example1():
    assert Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1().largestInteger(1234) == 3412


def test_example2():
    assert Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1().largestInteger(65875) == 87655
