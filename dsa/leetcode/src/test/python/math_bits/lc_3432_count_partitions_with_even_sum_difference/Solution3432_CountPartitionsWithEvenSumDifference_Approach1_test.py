import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3432_count_partitions_with_even_sum_difference/python'))

import pytest

from Solution3432_CountPartitionsWithEvenSumDifference_Approach1 import Solution3432_CountPartitionsWithEvenSumDifference_Approach1


def test_example1():
    assert Solution3432_CountPartitionsWithEvenSumDifference_Approach1().countPartitions([10, 10, 3, 7, 6]) == 4


def test_example2():
    assert Solution3432_CountPartitionsWithEvenSumDifference_Approach1().countPartitions([1, 2, 2]) == 0


def test_example3():
    assert Solution3432_CountPartitionsWithEvenSumDifference_Approach1().countPartitions([2, 4, 6, 8]) == 3
