CREATE TABLE IF NOT EXISTS vehiculos (
  id INT AUTO_INCREMENT PRIMARY KEY,
  placa VARCHAR(20) NOT NULL,
  marca VARCHAR(60) NOT NULL,
  modelo VARCHAR(60) NOT NULL,
  anio INT NOT NULL,
  precio DECIMAL(12,2) NOT NULL,
  estado VARCHAR(30) DEFAULT 'DISPONIBLE'
);

INSERT INTO vehiculos (placa, marca, modelo, anio, precio, estado) VALUES
  ('PBC-1011', 'Toyota', 'Corolla', 2022, 21500.00, 'DISPONIBLE'),
  ('PBC-2022', 'Hyundai', 'Tucson', 2023, 27900.00, 'DISPONIBLE'),
  ('PBC-3033', 'Kia', 'Rio', 2021, 15800.00, 'VENDIDO'),
  ('PBC-4044', 'Chevrolet', 'Onix', 2024, 17400.00, 'DISPONIBLE'),
  ('PBC-5055', 'Mazda', 'CX-5', 2023, 31200.00, 'RESERVADO');