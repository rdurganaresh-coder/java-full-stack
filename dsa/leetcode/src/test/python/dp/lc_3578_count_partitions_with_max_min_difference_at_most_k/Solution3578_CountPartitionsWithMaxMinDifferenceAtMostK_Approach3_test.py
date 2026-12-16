import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3578_count_partitions_with_max_min_difference_at_most_k/python'))

import pytest

from Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3 import Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3


def test_example1():
    assert Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3().countPartitions([9, 4, 1, 3, 7], 4) == 6


def test_example2():
    assert Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3().countPartitions([3, 3, 4], 0) == 2
