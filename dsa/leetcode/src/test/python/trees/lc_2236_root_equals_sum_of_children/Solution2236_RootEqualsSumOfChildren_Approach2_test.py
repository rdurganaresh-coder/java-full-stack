import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2236_root_equals_sum_of_children/python'))

import pytest

from Solution2236_RootEqualsSumOfChildren_Approach2 import Solution2236_RootEqualsSumOfChildren_Approach2


def test_example1():
    assert Solution2236_RootEqualsSumOfChildren_Approach2().checkTree([10, 4, 6]) == True


def test_example2():
    assert Solution2236_RootEqualsSumOfChildren_Approach2().checkTree([5, 3, 1]) == False
