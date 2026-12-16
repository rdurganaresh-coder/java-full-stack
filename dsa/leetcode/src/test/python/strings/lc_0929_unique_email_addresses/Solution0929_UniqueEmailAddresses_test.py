import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0929_unique_email_addresses/python'))

import pytest

from Solution0929_UniqueEmailAddresses import Solution0929_UniqueEmailAddresses


def test_example1():
    assert Solution0929_UniqueEmailAddresses().numUniqueEmails(['test.email+alex@leetcode.com', 'test.e.mail+bob.cathy@leetcode.com', 'testemail+david@lee.tcode.com']) == 2


def test_example2():
    assert Solution0929_UniqueEmailAddresses().numUniqueEmails(['a@leetcode.com', 'b@leetcode.com', 'c@leetcode.com']) == 3
