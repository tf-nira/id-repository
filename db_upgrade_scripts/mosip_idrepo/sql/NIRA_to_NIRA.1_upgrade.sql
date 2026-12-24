ALTER TABLE idrepo.uin_draft
ADD COLUMN IF NOT EXISTS status_target_code character varying (32);
