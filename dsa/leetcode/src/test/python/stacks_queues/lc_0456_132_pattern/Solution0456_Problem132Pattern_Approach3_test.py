import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0456_132_pattern/python'))

import pytest

from Solution0456_Problem132Pattern_Approach3 import Solution0456_Problem132Pattern_Approach3


def test_example1():
    assert Solution0456_Problem132Pattern_Approach3().find132pattern([1, 2, 3, 4]) == False


def test_example2():
    assert Solution0456_Problem132Pattern_Approach3().find132pattern([3, 1, 4, 2]) == True


def test_example3():
    assert Solution0456_Problem132Pattern_Approach3().find132pattern([-1, 3, 2, 0]) == True
