import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3003_maximize_the_number_of_partitions_after_operations/python'))

import pytest

from Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2 import Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2


def test_example1():
    assert Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2().maxPartitionsAfterOperations('accca', 2) == 3


def test_example2():
    assert Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2().maxPartitionsAfterOperations('aabaab', 3) == 1


def test_example3():
    assert Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2().maxPartitionsAfterOperations('xxyz', 1) == 4
