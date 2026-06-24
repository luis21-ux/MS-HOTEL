export interface ReservacionesResponseDTO {
    id:number;
    reservacion: string;
    fechaCreacion: string;
    detalles: DetallesReservacion[];
    huesped: HuespedesDTO;
    total:number;

}

export interface DetallesReservacion {

    id:number;
    fechaInicio:string;
    fechaFinal: string;
    totalCalculado: number;
    habitacion: HabitacionesDTO;
}

 export interface ReservacionRequestDTO{

    huespedId:number;
    habitacionId:number[];
    fechaInicio: string;
    fechaFinal:string;

 }

 export interface HabitacionesDTO{

    id: number;
    tipo: string;
    precioNoche:number;
    capacidad:number;
    estado: string;
    piso: number;
    descripcion: string;
 }

 export interface HuespedesDTO{

    id:number;
    nombre: string;
    email: string;
    edad: number;
    telefono: string;
    fechaRegistro: string;
    estatus:string;
 }

