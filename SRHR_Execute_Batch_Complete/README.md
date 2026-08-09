# SOM SRHR Execute Batch

Spring Boot + Spring Batch + Oracle JDBC project for the SOM-side SRHR Execute batch.

Flow:
SRHR -> Reader -> Processor -> Writer -> SOM/Aadesh durable hand-off -> Aadesh CBS batch -> result -> SOM reconciliation.

This project deliberately does NOT connect SOM directly to CBS and does not implement the Aadesh batch.

Main components:
- Job: SrhrBatchConfig.srhrExecuteJob
- Step: srhrPrepareStep
- Reader: JdbcPagingItemReader
- Processor: SrhrPrepareProcessor
- Writer: SrhrPrepareWriter
- Validation: SrhrValidationService
- Repository: SrhrRepository / ExecutionRequestRepository
- SRHR updates: SrhrExecutionService
- DB scripts: sql/

IMPORTANT: Search for TODO-BANKING. Status values, error codes, exact Aadesh interface, exact recovery rules and result/reconciliation contract were not provided, so they are explicitly configurable/comments rather than invented.

Build:
  mvn clean test

Run with a scheduler/job launcher using job parameter:
  holdApplyDate=YYYYMMDD

Never put database credentials in Git.
