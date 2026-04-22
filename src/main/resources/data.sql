INSERT INTO patient (name, email, birth_date, gender, blood_group)
VALUES
('Rahul Sharma', 'rahul@gmail.com', '1998-05-12', 'Male', 'A_POSITIVE'),

('Priya Verma', 'priya@gmail.com', '2000-08-25', 'Female', 'B_POSITIVE'),

('Amit Patel', 'amit@gmail.com', '1995-02-18', 'Male', 'O_POSITIVE'),

('Sneha Joshi', 'sneha@gmail.com', '1999-11-30', 'Female', 'AB_POSITIVE'),

('Vikas Singh', 'vikas@gmail.com', '1997-07-14', 'Male', 'A_NEGATIVE'),

('Neha Gupta', 'neha@gmail.com', '2001-03-22', 'Female', 'B_NEGATIVE'),

('Rohit Meena', 'rohit@gmail.com', '1996-09-10', 'Male', 'O_NEGATIVE'),

('Pooja Yadav', 'pooja@gmail.com', '2002-12-05', 'Female', 'AB_NEGATIVE');

INSERT INTO doctor (name, specialization, email) VALUES
('Dr. Amit Sharma', 'Cardiologist', 'amit.sharma@gmail.com'),
('Dr. Priya Verma', 'Dermatologist', 'priya.verma@gmail.com'),
('Dr. Rajesh Gupta', 'Orthopedic', 'rajesh.gupta@gmail.com'),
('Dr. Neha Singh', 'Pediatrician', 'neha.singh@gmail.com'),
('Dr. Ankit Jain', 'Neurologist', 'ankit.jain@gmail.com'),
('Dr. Pooja Mehta', 'Gynecologist', 'pooja.mehta@gmail.com'),
('Dr. Vikram Yadav', 'General Physician', 'vikram.yadav@gmail.com'),
('Dr. Sneha Kapoor', 'ENT Specialist', 'sneha.kapoor@gmail.com'),
('Dr. Rohit Agarwal', 'Oncologist', 'rohit.agarwal@gmail.com'),
('Dr. Kavita Mishra', 'Psychiatrist', 'kavita.mishra@gmail.com');

INSERT INTO appointment (local_date_time, reason, patient_id, doctor_id) VALUES
('2026-04-25 10:30:00', 'Regular checkup', 1, 1),
('2026-04-25 11:00:00', 'Skin allergy', 2, 2),
('2026-04-25 11:30:00', 'Knee pain', 1, 3),
('2026-04-25 12:00:00', 'Fever', 3, 1),
('2026-04-25 12:30:00', 'Follow-up', 1, 1);