-- Sample data, loaded every time the app starts.
-- The due dates are counted from today, so there are always overdue, due-today and upcoming bills.

INSERT INTO company (name, account_number) VALUES ('Hydro Ottawa', 'HO-448120');
INSERT INTO company (name, account_number) VALUES ('Enbridge Gas', 'EG-90231-7');
INSERT INTO company (name, account_number) VALUES ('Rogers', NULL);
INSERT INTO company (name, account_number) VALUES ('City of Ottawa Water', 'W-30018');

-- Hydro Ottawa (company 1)
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('September electricity', 91.40, DATEADD(DAY, -40, CURRENT_DATE), TRUE, 1);
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('October electricity', 84.12, DATEADD(DAY, -6, CURRENT_DATE), FALSE, 1);
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('November electricity', 102.55, DATEADD(DAY, 24, CURRENT_DATE), FALSE, 1);

-- Enbridge Gas (company 2)
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('October gas', 63.80, DATEADD(DAY, -2, CURRENT_DATE), TRUE, 2);
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('November gas', 118.27, DATEADD(DAY, 9, CURRENT_DATE), FALSE, 2);

-- Rogers (company 3)
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('Internet and phone', 145.00, CURRENT_DATE, FALSE, 3);
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('Equipment rental', 12.50, DATEADD(DAY, -15, CURRENT_DATE), FALSE, 3);

-- City of Ottawa Water (company 4)
INSERT INTO bill (description, amount, due_date, paid, company_id) VALUES ('Water and sewer, Q4', 176.33, DATEADD(DAY, 31, CURRENT_DATE), FALSE, 4);
