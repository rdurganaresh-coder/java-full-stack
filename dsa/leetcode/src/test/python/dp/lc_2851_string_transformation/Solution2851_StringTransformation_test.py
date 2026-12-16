import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2851_string_transformation/python'))

import pytest

from Solution2851_StringTransformation import Solution2851_StringTransformation


def test_example1():
    assert Solution2851_StringTransformation().numberOfWays('abcd', 'cdab', 2) == 2


def test_example2():
    assert Solution2851_StringTransformation().numberOfWays('ababab', 'ababab', 1) == 2
