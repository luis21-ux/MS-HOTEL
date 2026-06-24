
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { HuespedesResponse, HuespedRequest } from '../Entidad/huespedes';
import { HabitacionesRequestDTO, HabitacionesResponseDTO } from '../Entidad/habitaciones';
import { ReservacionesResponseDTO, ReservacionRequestDTO } from '../Entidad/reservaciones';

@Injectable({
  providedIn: 'root',
})
export class Servidor {

  constructor(private http: HttpClient){}

  url = 'http://localhost:9999/'

  //huespedes
  listarHuespedes(){
    return this.http.get<HuespedesResponse[]>(this.url + 'huespedes')
  }
  listarHuespedesActivos(){
    return this.http.get<HuespedesResponse[]>(this.url + 'huespedes/activos' )
  }
  guardarHuesped(huesped: HuespedRequest){
    return this.http.post<HuespedesResponse>(this.url + 'huespedes', huesped)
  }

  buscarHuesped(id: number){
    return this.http.get<HuespedesResponse>(this.url + 'huespedes/'+ id)
  }

  editarHuesped(id: number, huesped: HuespedRequest){
    return this.http.put<HuespedesResponse>(this.url +'huespedes/' + id , huesped)
  }

  eliminarHuesped(id: number){
    return this.http.delete<any>(this.url + 'huespedes/' + id )
  }

  ///habitaciones
  listarHabitacion(){
    return this.http.get<HabitacionesResponseDTO[]>(this.url + 'habitaciones')
  }
  guardarHabitacion(habitacion: HabitacionesRequestDTO){
    return this.http.post<HabitacionesResponseDTO>(this.url + 'habitaciones', habitacion)
  }

  buscarHabitacion(id: number){
    return this.http.get<HabitacionesResponseDTO>(this.url + 'habitaciones/'+ id)
  }

  editarHabitacion(id: number, habitacion: HabitacionesRequestDTO){
    return this.http.put<HabitacionesResponseDTO>(this.url + 'habitaciones/'+ id, habitacion)
  }

  ocupadaHabitacion(id: number){
    return this.http.put<any>(this.url + 'habitaciones/ocupada/' + id, {})
  }

  mantenimientoHabitacion(id: number){
    return this.http.put<any>(this.url + 'habitaciones/mantenimiento/' + id, {})
  }

  disponibleHabitacion(id: number){
    return this.http.put<any>(this.url + 'habitaciones/disponible/' + id, {})
  }

  //reservacion

  listarReservaciones(){
    return this.http.get<ReservacionesResponseDTO[]>(this.url + 'reservaciones')
  }
  crearReservacion(reservacion : ReservacionRequestDTO){
    return this.http.post<ReservacionesResponseDTO>(this.url + 'reservaciones', reservacion)
  }

  procesarReservacion(id: number){
    return this.http.put<any>(this.url + 'reservaciones/'+ id + '/procesar',{})
  }

  pagarReservacion(id: number){
    return this.http.put<any>(this.url + 'reservaciones/' + id + '/pagar',{})
  }

  cancelarReservacion(id: number){
    return this.http.put<any>(this.url + 'reservaciones/' + id + '/cancelar',{})
  }
}
