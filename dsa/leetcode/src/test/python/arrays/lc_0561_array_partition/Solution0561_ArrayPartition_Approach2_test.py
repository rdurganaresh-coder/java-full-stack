import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0561_array_partition/python'))

import pytest

from Solution0561_ArrayPartition_Approach2 import Solution0561_ArrayPartition_Approach2


def test_example1():
    assert Solution0561_ArrayPartition_Approach2().arrayPairSum([1, 4, 3, 2]) == 4


def test_example2():
    assert Solution0561_ArrayPartition_Approach2().arrayPairSum([6, 2, 6, 5, 1, 2]) == 9
