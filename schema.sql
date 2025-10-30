-- Example tables (MySQL)
CREATE TABLE students (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255),
  course VARCHAR(255),
  balance DOUBLE
);

CREATE TABLE fee_payments (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  student_id BIGINT,
  amount DOUBLE,
  date DATE,
  type VARCHAR(20),
  FOREIGN KEY (student_id) REFERENCES students(id)
);
