import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0698_partition_to_k_equal_sum_subsets/python'))

import pytest

from Solution0698_PartitionToKEqualSumSubsets_Approach1 import Solution0698_PartitionToKEqualSumSubsets_Approach1


def test_example1():
    assert Solution0698_PartitionToKEqualSumSubsets_Approach1().canPartitionKSubsets([4, 3, 2, 3, 5, 2, 1], 4) == True


def test_example2():
    assert Solution0698_PartitionToKEqualSumSubsets_Approach1().canPartitionKSubsets([1, 2, 3, 4], 3) == False
