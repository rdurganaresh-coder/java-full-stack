import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1023_camelcase_matching/python'))

import pytest

from Solution1023_CamelcaseMatching import Solution1023_CamelcaseMatching


def test_example1():
    assert Solution1023_CamelcaseMatching().camelMatch(['FooBar', 'FooBarTest', 'FootBall', 'FrameBuffer', 'ForceFeedBack'], 'FB') == [True, False, True, True, False]


def test_example2():
    assert Solution1023_CamelcaseMatching().camelMatch(['FooBar', 'FooBarTest', 'FootBall', 'FrameBuffer', 'ForceFeedBack'], 'FoBa') == [True, False, True, False, False]


def test_example3():
    assert Solution1023_CamelcaseMatching().camelMatch(['FooBar', 'FooBarTest', 'FootBall', 'FrameBuffer', 'ForceFeedBack'], 'FoBaT') == [False, True, False, False, False]
