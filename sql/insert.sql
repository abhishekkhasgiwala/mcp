INSERT INTO ACT_HI_PROCINST VALUES
('CASE-1001', 'ORDER-123', now() - interval '1 day', null, 'RUNNING'),
('CASE-1002', 'ORDER-456', now() - interval '2 days', now() - interval '1 day', 'FAILED');

INSERT INTO ACT_HI_TASKINST VALUES
('TASK-1', 'CASE-1001', 'Validate Order', now() - interval '23 hours', null, 'john'),
('TASK-2', 'CASE-1002', 'Process Payment', now() - interval '48 hours', now() - interval '47 hours', 'system');

INSERT INTO ACT_HI_VARINST VALUES
('VAR-1', 'CASE-1001', 'amount', '250'),
('VAR-2', 'CASE-1002', 'errorReason', 'Timeout calling payment service');
