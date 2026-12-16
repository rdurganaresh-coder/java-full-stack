import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0763_partition_labels/python'))

import pytest

from Solution0763_PartitionLabels_Approach2 import Solution0763_PartitionLabels_Approach2


def test_example1():
    assert Solution0763_PartitionLabels_Approach2().partitionLabels('ababcbacadefegdehijhklij') == [9, 7, 8]


def test_example2():
    assert Solution0763_PartitionLabels_Approach2().partitionLabels('eccbbbbdec') == [10]
