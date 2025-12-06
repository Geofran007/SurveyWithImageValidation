CREATE SCHEMA catalogo;
CREATE SCHEMA control;

create table catalogo.tipodocumento (
	id SERIAL PRIMARY KEY,
	descripcion VARCHAR(50) NOT NULL, 
	fechaingreso timestamp NOT NULL,
	flag boolean NOT NULL
);

insert into catalogo.tipodocumento(descripcion,fechaingreso,flag)
values('Cedula 2020',now(),true);
insert into catalogo.tipodocumento(descripcion,fechaingreso,flag)
values('Cedula 2010',now(),true);
insert into catalogo.tipodocumento(descripcion,fechaingreso,flag)
values('Cedula 2000',now(),true);


create table catalogo.estadoformulario (
	id SERIAL PRIMARY KEY,
	descripcion VARCHAR(50) NOT NULL, 
	fechaingreso timestamp NOT NULL,
	flag boolean NOT NULL
);

insert into catalogo.estadoformulario(descripcion,fechaingreso,flag)
values('Incompleto',now(),true);
insert into catalogo.estadoformulario(descripcion,fechaingreso,flag)
values('Completado',now(),true);
insert into catalogo.estadoformulario(descripcion,fechaingreso,flag)
values('Novedad',now(),true);

drop table control.formulario;
CREATE TABLE control.formulario (
    id SERIAL PRIMARY KEY,
    fechaencuesta DATE NOT NULL,
    observacion VARCHAR(50),
    iddestadoformulario BIGINT NOT NULL,
    CONSTRAINT fk_estadoformulario
        FOREIGN KEY (iddestadoformulario)
        REFERENCES catalogo.estadoformulario(id)
);



--DROP TABLE control.persona

CREATE TABLE control.persona (
	id SERIAL PRIMARY KEY,
	idformulario bigint NOT NULL,
	nombre VARCHAR(50) NOT NULL,
	genero VARCHAR(2) NOT NULL,
	edad INT NOT NULL,
	identificacion VARCHAR(10) UNIQUE NOT NULL,
	direccion VARCHAR(200) NOT NULL,
	telefono VARCHAR(10) NULL,
	idtipodocumento bigint not null,  
	    CONSTRAINT fk_tipoddocumento
        FOREIGN KEY (idtipodocumento)
        REFERENCES catalogo.tipodocumento(id),
		CONSTRAINT fk_formulario
        FOREIGN KEY (idformulario)
        REFERENCES control.formulario(id)
);



