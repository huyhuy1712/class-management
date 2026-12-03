ALTER TABLE billing_invoices
    DROP CONSTRAINT IF EXISTS billing_invoices_teacher_id_fkey;
ALTER TABLE billing_invoices
    ADD CONSTRAINT billing_invoices_teacher_id_fkey
    FOREIGN KEY (teacher_id) REFERENCES users(id) ON DELETE CASCADE;

ALTER TABLE billing_invoices
    DROP CONSTRAINT IF EXISTS billing_invoices_billing_order_id_fkey;
ALTER TABLE billing_invoices
    ADD CONSTRAINT billing_invoices_billing_order_id_fkey
    FOREIGN KEY (billing_order_id) REFERENCES billing_orders(id) ON DELETE CASCADE;

ALTER TABLE teacher_vip_subscriptions
    DROP CONSTRAINT IF EXISTS teacher_vip_subscriptions_last_order_id_fkey;
ALTER TABLE teacher_vip_subscriptions
    ADD CONSTRAINT teacher_vip_subscriptions_last_order_id_fkey
    FOREIGN KEY (last_order_id) REFERENCES billing_orders(id) ON DELETE SET NULL;
