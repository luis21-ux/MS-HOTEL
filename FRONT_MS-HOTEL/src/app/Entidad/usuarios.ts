export interface Usuarios {

    username: string;
    password: string;
    role: Rol;
}

export enum Rol {
    ADMIN = 'ADMIN',
    USER = 'USER'
}
