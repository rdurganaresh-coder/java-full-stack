import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0169_majority_element/python'))

import pytest

from Solution0169_MajorityElement_Approach2 import Solution0169_MajorityElement_Approach2


def test_example1():
    assert Solution0169_MajorityElement_Approach2().majorityElement([3, 2, 3]) == 3


def test_example2():
    assert Solution0169_MajorityElement_Approach2().majorityElement([2, 2, 1, 1, 1, 2, 2]) == 2
