CREATE INDEX idx_billing_invoices_issued_paid_at
    ON billing_invoices (paid_at)
    WHERE status = 'ISSUED';
