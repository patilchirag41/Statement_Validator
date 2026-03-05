System Name: Statement Validation Engine
Java Version: 21
Build Tool: Maven
Execution Mode: CLI (POC), CI-ready
Input: Statement file (CAMT XML or MT flat file) + ExpectedStatement JSON (derived from CJSON engine)
Output: JSON validation report + exit code

Core Architecture:

Parser Layer (CAMTParser, MTParser)

Canonical Model (Statement, Entry, Balance)

Rule Engine (executes YAML MIG rules)

Reconciliation Engine (compares expected vs actual)

Validation Report Aggregator

Design Principles:

No hardcoded bank logic

All MIG rules externalized in YAML

Fail-fast on schema validation, accumulate business errors

Canonical model abstraction between parsing and validation