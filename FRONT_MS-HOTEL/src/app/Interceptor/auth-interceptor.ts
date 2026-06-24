import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('auth');
  console.log("dentro de interceptor");
  if(req.url.includes('login/registro')){
  return next(req);
  }

  if(token){
    console.log("dentro del if");
    req = req.clone({
      setHeaders: {
        Authorization: 'Basic ' + token
      }
    });
  }

  return next(req);
};
