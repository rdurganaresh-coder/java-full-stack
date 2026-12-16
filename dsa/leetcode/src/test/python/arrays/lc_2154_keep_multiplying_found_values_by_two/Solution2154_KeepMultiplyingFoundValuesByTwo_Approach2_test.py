import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2154_keep_multiplying_found_values_by_two/python'))

import pytest

from Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2 import Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2


def test_example1():
    assert Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2().findFinalValue([5, 3, 6, 1, 12], 3) == 24


def test_example2():
    assert Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2().findFinalValue([2, 7, 9], 4) == 4
