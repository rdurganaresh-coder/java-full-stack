import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3174_clear_digits/python'))

import pytest

from Solution3174_ClearDigits_Approach1 import Solution3174_ClearDigits_Approach1


def test_example1():
    assert Solution3174_ClearDigits_Approach1().clearDigits('abc') == 'abc'


def test_example2():
    assert Solution3174_ClearDigits_Approach1().clearDigits('cb34') == ''
