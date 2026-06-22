ALTER TABLE user_profile
    ADD CONSTRAINT check_accept_status
        CHECK (accept_status IN ('ACCEPT', 'REJECTED'));