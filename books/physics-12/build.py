#!/usr/bin/env python3
# SPDX-License-Identifier: MIT
"""Builds dist/physics-12.qbook with the shared builder (tools/build_book.py); book-specific notes are in build.json.

  python3 build.py [--allow-missing-scenes] [--draft]
"""
import os
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, "..", "..", "tools"))
import build_book  # noqa: E402

if __name__ == "__main__":
    sys.exit(build_book.main([HERE] + sys.argv[1:]))
