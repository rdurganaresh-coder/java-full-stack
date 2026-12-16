import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2430_maximum_deletions_on_a_string/python'))

import pytest

from Solution2430_MaximumDeletionsOnAString_Approach1 import Solution2430_MaximumDeletionsOnAString_Approach1


def test_example1():
    assert Solution2430_MaximumDeletionsOnAString_Approach1().deleteString('abcabcdabc') == 2


def test_example2():
    assert Solution2430_MaximumDeletionsOnAString_Approach1().deleteString('aaabaab') == 4


def test_example3():
    assert Solution2430_MaximumDeletionsOnAString_Approach1().deleteString('aaaaa') == 5
