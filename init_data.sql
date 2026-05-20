INSERT INTO medicos (nombre, especialidad, colegiado, turno) VALUES
('Dr. Carlos Ruiz', 'Cardiologia', 'COL-001', 'Manana'),
('Dra. Laura Martinez', 'Neurologia', 'COL-002', 'Tarde'),
('Dr. Miguel Torres', 'Traumatologia', 'COL-003', 'Noche');

INSERT INTO pacientes (nombre, fecha_nacimiento, diagnostico, fecha_ingreso, medico_id) VALUES
('Ana Garcia', '1985-03-12', 'Arritmia cardiaca', '2024-01-10', 1),
('Pedro Sanchez', '1990-07-25', 'Migraina cronica', '2024-02-15', 2),
('Maria Lopez', '1978-11-03', 'Fractura de tibia', '2024-03-20', 3);
