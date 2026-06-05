DROP TABLE IF EXISTS imprumuturi;
DROP TABLE IF EXISTS carti_digitale;
DROP TABLE IF EXISTS carti_fizice;
DROP TABLE IF EXISTS carti;
DROP TABLE IF EXISTS cititori;
DROP TABLE IF EXISTS autori;

CREATE TABLE autori (
                        nume VARCHAR(100) PRIMARY KEY
);

CREATE TABLE cititori (
                          nume VARCHAR(100) PRIMARY KEY
);

CREATE TABLE carti (
                       isbn VARCHAR(50) PRIMARY KEY,
                       titlu VARCHAR(150) NOT NULL,
                       autor_nume VARCHAR(100) NOT NULL,
                       disponibil BOOLEAN DEFAULT TRUE,
                       FOREIGN KEY (autor_nume) REFERENCES autori(nume) ON DELETE CASCADE
);

CREATE TABLE carti_fizice (
                              isbn VARCHAR(50) PRIMARY KEY,
                              raft INT NOT NULL,
                              FOREIGN KEY (isbn) REFERENCES carti(isbn) ON DELETE CASCADE
);

CREATE TABLE carti_digitale (
                                isbn VARCHAR(50) PRIMARY KEY,
                                dimensiune_mb DOUBLE NOT NULL,
                                FOREIGN KEY (isbn) REFERENCES carti(isbn) ON DELETE CASCADE
);

CREATE TABLE imprumuturi (
                             id INT AUTO_INCREMENT PRIMARY KEY,
                             cititor_nume VARCHAR(100) NOT NULL,
                             carte_isbn VARCHAR(50) NOT NULL,
                             data_imprumut VARCHAR(50) NOT NULL,
                             FOREIGN KEY (cititor_nume) REFERENCES cititori(nume) ON DELETE CASCADE,
                             FOREIGN KEY (carte_isbn) REFERENCES carti(isbn) ON DELETE CASCADE
);