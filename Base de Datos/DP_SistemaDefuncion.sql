USE sistemadefuncion;

INSERT INTO Persona (dni, nombres, apellidos) VALUES 
('70476196', 'Carlos', 'Suarez'),
('45891234', 'Ana Maria', 'Torres'),
('70476166', 'Alberco', 'Cortez'),
('10254896', 'Luis Alberto', 'Mendoza');

INSERT INTO Medico (dni_medico, colegiatura, especialidad) VALUES 
('70476196', '123456', 'Odontología Forense'),
('45891234', '654321', 'Medicina Legal y Forense');


INSERT INTO Usuario (correo_electronico, password, dni_medico) VALUES 
('carlos@gmail.com', '123456', '70476196'),
('ana.torres@minsa.gob.pe', 'admin123', '45891234');

INSERT INTO Fallecido (dni_fallecido, fecha_nacimiento, fecha_fallecimiento, hora_deceso, sexo, nacionalidad, departamento, provincia, distrito, sitio_ocurrencia, direccion) VALUES 
('70476166', '2001-11-16', '2026-11-20', '12:00:00', 'Masculino', 'Peruana', 'Lima', 'Lima', 'San Juan de Lurigancho', 'Domicilio', 'Mz C6 Lt 12'),
('10254896', '1965-05-10', '2026-11-25', '08:30:00', 'Masculino', 'Peruana', 'Lima', 'Lima', 'Jesús María', 'Hospital', 'Av. Salaverry 801');

INSERT INTO CertificadoMedico (fecha_emision, causa_muerte, dni_medico, dni_fallecido) VALUES 
('2026-11-27', 'Accidente', '70476196', '70476166'),
('2026-11-27', 'Paro cardiorrespiratorio', '45891234', '10254896');
