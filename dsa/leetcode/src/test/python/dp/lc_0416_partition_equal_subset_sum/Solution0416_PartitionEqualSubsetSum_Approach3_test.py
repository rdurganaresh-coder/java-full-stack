import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0416_partition_equal_subset_sum/python'))

import pytest

from Solution0416_PartitionEqualSubsetSum_Approach3 import Solution0416_PartitionEqualSubsetSum_Approach3


def test_example1():
    assert Solution0416_PartitionEqualSubsetSum_Approach3().canPartition([1, 5, 11, 5]) == True


def test_example2():
    assert Solution0416_PartitionEqualSubsetSum_Approach3().canPartition([1, 2, 3, 5]) == False
