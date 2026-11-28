CREATE DATABASE IF NOT EXISTS SistemaDefuncion;
USE SistemaDefuncion;

CREATE TABLE Persona (
    dni CHAR(8) PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL
);

CREATE TABLE Medico (
    dni_medico CHAR(8) PRIMARY KEY,
    colegiatura CHAR(6) NOT NULL UNIQUE,
    especialidad VARCHAR(100) NOT NULL,

    FOREIGN KEY (dni_medico)
        REFERENCES Persona(dni)
);

CREATE TABLE Fallecido (
    dni_fallecido CHAR(8) PRIMARY KEY,

    fecha_nacimiento DATE NOT NULL,
    fecha_fallecimiento DATE NOT NULL,
    hora_deceso TIME NOT NULL,

    sexo VARCHAR(30) NOT NULL DEFAULT 'No especificado',
    nacionalidad VARCHAR(60) NOT NULL DEFAULT 'No especificada',

    departamento VARCHAR(100) NOT NULL DEFAULT 'No especificado',
    provincia VARCHAR(100) NOT NULL DEFAULT 'No especificada',
    distrito VARCHAR(100) NOT NULL DEFAULT 'No especificado',

    sitio_ocurrencia VARCHAR(150) NOT NULL DEFAULT 'No especificado',
    direccion VARCHAR(250) NOT NULL DEFAULT '',

    FOREIGN KEY (dni_fallecido)
        REFERENCES Persona(dni)
);

CREATE TABLE Usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    correo_electronico VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    dni_medico CHAR(8) NOT NULL UNIQUE,

    FOREIGN KEY (dni_medico)
        REFERENCES Medico(dni_medico)
);

CREATE TABLE CertificadoMedico (
    id_certificado INT AUTO_INCREMENT PRIMARY KEY,
    fecha_emision DATE NOT NULL,
    causa_muerte VARCHAR(250) NOT NULL,

    dni_medico CHAR(8) NOT NULL,
    dni_fallecido CHAR(8) NOT NULL UNIQUE,

    FOREIGN KEY (dni_medico)
        REFERENCES Medico(dni_medico),

    FOREIGN KEY (dni_fallecido)
        REFERENCES Fallecido(dni_fallecido)
);
