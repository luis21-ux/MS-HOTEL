export interface HuespedesResponse {
    id: number;
    nombre: string;
    email: string;
    edad: number;
    telefono: string;
    fechaRegistro: string;
    tipoIdentificacion: string;
    estatus: string;
}

export interface HuespedRequest {
    nombre: string;
    email: string;
    edad: number;
    telefono: string;
    tipoIdentificacion:string;
}

export enum TipoIdentificacion{
    INE = 'INE',
    PASAPORTE = 'PASAPORTE'
}

export enum EstatusHuesped {
    ACTIVO = 'ACTIVO',
    INACTIVO = 'INACTIVO'
}
