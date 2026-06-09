-- Plans
INSERT INTO membership_plans (plan_type, price, duration_in_days) VALUES ('MONTHLY', 99.0, 30);
INSERT INTO membership_plans (plan_type, price, duration_in_days) VALUES ('QUARTERLY', 249.0, 90);
INSERT INTO membership_plans (plan_type, price, duration_in_days) VALUES ('YEARLY', 799.0, 365);

-- Tier config (criteria to reach each tier)
INSERT INTO tier_config (tier_type, min_orders, min_monthly_spend, cohort_name) VALUES ('SILVER', 1, 0.0, null);
INSERT INTO tier_config (tier_type, min_orders, min_monthly_spend, cohort_name) VALUES ('GOLD', 5, 1000.0, 'GOLD_COHORT');
INSERT INTO tier_config (tier_type, min_orders, min_monthly_spend, cohort_name) VALUES ('PLATINUM', 15, 5000.0, 'PREMIUM_COHORT');

-- Tier benefits (configurable perks per tier)
INSERT INTO tier_benefit_config (tier_type, free_delivery, discount_percent, exclusive_deals, priority_support) VALUES ('SILVER', false, 5.0, false, false);
INSERT INTO tier_benefit_config (tier_type, free_delivery, discount_percent, exclusive_deals, priority_support) VALUES ('GOLD', true, 10.0, true, false);
INSERT INTO tier_benefit_config (tier_type, free_delivery, discount_percent, exclusive_deals, priority_support) VALUES ('PLATINUM', true, 20.0, true, true);

-- Sample users
INSERT INTO users (name, email, cohort) VALUES ('Parth Shah', 'parth@firstclub.com', 'PREMIUM_COHORT');
INSERT INTO users (name, email, cohort) VALUES ('John Doe', 'john@firstclub.com', null);