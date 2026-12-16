import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0891_sum_of_subsequence_widths/python'))

import pytest

from Solution0891_SumOfSubsequenceWidths_Approach1 import Solution0891_SumOfSubsequenceWidths_Approach1


def test_example1():
    assert Solution0891_SumOfSubsequenceWidths_Approach1().sumSubseqWidths([2, 1, 3]) == 6


def test_example2():
    assert Solution0891_SumOfSubsequenceWidths_Approach1().sumSubseqWidths([2]) == 0
