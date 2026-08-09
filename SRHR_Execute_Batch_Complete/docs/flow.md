# SRHR Execute design

1. Reader selects SRHR rows by business date + eligible status.
2. Processor validates and prepares the recovery request.
3. Writer inserts an idempotent durable SOM-side request and marks SRHR pending.
4. Aadesh owns CBS posting. SOM does not access CBS directly.
5. Only an authoritative Aadesh/CBS SUCCESS may increment PART_RECOVERED.
6. FAILURE updates STATUS/ERR_CODE. ACCEPTED is not financial success and must remain pending until result/reconciliation.

Candidate recovery formula (must be confirmed): PEND_SI_AMT - PART_RECOVERED.
