ALTER TABLE kids_birthday_leads
    ADD COLUMN lead_type VARCHAR(50) NOT NULL DEFAULT 'KIDS_BIRTHDAY';

CREATE INDEX idx_kids_birthday_leads_lead_type ON kids_birthday_leads (lead_type);
