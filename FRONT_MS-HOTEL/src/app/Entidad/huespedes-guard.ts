import { CanActivateFn } from "@angular/router";

export const HuespedesGuard: CanActivateFn =(route, state) => {
    return true;
}
