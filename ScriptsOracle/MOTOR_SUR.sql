-- Generado por Oracle SQL Developer Data Modeler 24.3.1.351.0831
--   en:        2026-12-12 20:36:08 CLST
--   sitio:      Oracle Database 21c
--   tipo:      Oracle Database 21c



CREATE TABLE AUTO 
    ( 
     VEHICULO_patente VARCHAR2 (6)  NOT NULL , 
     cantidad_puertas NUMBER (1)  NOT NULL , 
     combustible      VARCHAR2 (10)  NOT NULL 
    ) 
;

ALTER TABLE AUTO 
    ADD CONSTRAINT CK_AUTO_PUERTAS 
    CHECK (cantidad_puertas BETWEEN 2 and 5)
;


ALTER TABLE AUTO 
    ADD CONSTRAINT CK_AUTO_COMBUSTIBLE 
    CHECK (combustible in('GASOLINA', 'DIESEL', 'ELECTRICO'))
;
ALTER TABLE AUTO 
    ADD CONSTRAINT AUTO_PK PRIMARY KEY ( VEHICULO_patente ) ;

CREATE TABLE CAMION 
    ( 
     VEHICULO_patente VARCHAR2 (6)  NOT NULL , 
     capacidad_carga  NUMBER (5,2)  NOT NULL , 
     cantidad_ejes    NUMBER (2)  NOT NULL 
    ) 
;

ALTER TABLE CAMION 
    ADD CONSTRAINT CK_CAMION_CARGA 
    CHECK (capacidad_carga > 0 AND capacidad_carga <= 45)
;


ALTER TABLE CAMION 
    ADD CONSTRAINT CK_CAMION_EJES 
    CHECK (cantidad_ejes BETWEEN 2 AND 9)
;
ALTER TABLE CAMION 
    ADD CONSTRAINT CAMION_PK PRIMARY KEY ( VEHICULO_patente ) ;

CREATE TABLE MOTOCICLETA 
    ( 
     VEHICULO_patente VARCHAR2 (6)  NOT NULL , 
     cilindrada       NUMBER (4)  NOT NULL , 
     tipo_uso         VARCHAR2 (15)  NOT NULL 
    ) 
;

ALTER TABLE MOTOCICLETA 
    ADD CONSTRAINT CK_MOTO_CILINDRADA 
    CHECK (cilindrada BETWEEN 50 AND 2000)
;


ALTER TABLE MOTOCICLETA 
    ADD CONSTRAINT CK__MOTO_TIPO_USO 
    CHECK (tipo_uso IN ('URBANO', 'DEPORTIVO', 'TODO_TERRENO'))
;
ALTER TABLE MOTOCICLETA 
    ADD CONSTRAINT MOTOCICLETA_PK PRIMARY KEY ( VEHICULO_patente ) ;

CREATE TABLE PROPIETARIO 
    ( 
     rut             VARCHAR2 (10)  NOT NULL , 
     nombre_completo VARCHAR2 (50)  NOT NULL , 
     numero_telefono VARCHAR2 (9)  NOT NULL 
    ) 
;

ALTER TABLE PROPIETARIO 
    ADD CONSTRAINT PROPIETARIO_PK PRIMARY KEY ( rut ) ;

CREATE TABLE VEHICULO 
    ( 
     patente           VARCHAR2 (6)  NOT NULL , 
     marca             VARCHAR2 (30)  NOT NULL , 
     modelo            VARCHAR2 (30)  NOT NULL , 
     anio_fabricacion  NUMBER (4)  NOT NULL , 
     kilometraje       NUMBER (10)  NOT NULL , 
     estado_mantencion VARCHAR2 (20)  NOT NULL , 
     PROPIETARIO_rut   VARCHAR2 (10)  NOT NULL 
    ) 
;

ALTER TABLE VEHICULO 
    ADD CONSTRAINT CK_VEHICULO_ANIO 
    CHECK (anio_fabricacion >= 1980)
;


ALTER TABLE VEHICULO 
    ADD CONSTRAINT CK_VEHICULO_KILOMETRAJE 
    CHECK (kilometraje >= 0)
;
ALTER TABLE VEHICULO 
    ADD CONSTRAINT VEHICULO_PK PRIMARY KEY ( patente ) ;

ALTER TABLE AUTO 
    ADD CONSTRAINT AUTO_VEHICULO_FK FOREIGN KEY 
    ( 
     VEHICULO_patente
    ) 
    REFERENCES VEHICULO 
    ( 
     patente
    ) 
;

ALTER TABLE CAMION 
    ADD CONSTRAINT CAMION_VEHICULO_FK FOREIGN KEY 
    ( 
     VEHICULO_patente
    ) 
    REFERENCES VEHICULO 
    ( 
     patente
    ) 
;

ALTER TABLE MOTOCICLETA 
    ADD CONSTRAINT MOTOCICLETA_VEHICULO_FK FOREIGN KEY 
    ( 
     VEHICULO_patente
    ) 
    REFERENCES VEHICULO 
    ( 
     patente
    ) 
;

ALTER TABLE VEHICULO 
    ADD CONSTRAINT VEHICULO_PROPIETARIO_FK FOREIGN KEY 
    ( 
     PROPIETARIO_rut
    ) 
    REFERENCES PROPIETARIO 
    ( 
     rut
    ) 
;

