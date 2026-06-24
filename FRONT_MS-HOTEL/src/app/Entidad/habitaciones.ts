export interface HabitacionesRequestDTO {
    tipo: string;
    piso: number
}

export interface HabitacionesResponseDTO {
    id: number;
    tipo: string;
    precioNoche: number;
    capacidad: number;
    estado: string;
    piso: number;
    descripcion:string;
}

export enum Tipo{
    SIMPLE = 'SIMPLE',
	DOBLE= 'DOBLE',
	SUITE= 'SUITE'
}

export enum Estado{
    DISPONIBLE='DISPONIBLE',
	OCUPADA= 'OCUPADA',
	MANTENIMIENTO='MANTENIMIENTO'
}