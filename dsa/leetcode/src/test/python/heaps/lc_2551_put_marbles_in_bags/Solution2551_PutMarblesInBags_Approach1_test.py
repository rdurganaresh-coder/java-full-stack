import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2551_put_marbles_in_bags/python'))

import pytest

from Solution2551_PutMarblesInBags_Approach1 import Solution2551_PutMarblesInBags_Approach1


def test_example1():
    assert Solution2551_PutMarblesInBags_Approach1().putMarbles([1, 3, 5, 1], 2) == 4


def test_example2():
    assert Solution2551_PutMarblesInBags_Approach1().putMarbles([1, 3], 2) == 0
