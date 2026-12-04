export interface Preferencias{nombre:string;correo:string;avisos:boolean;resumen:boolean;densidad:'normal'|'compacta'}
export const inicial:Preferencias={nombre:'Operador demo',correo:'demo@nexo.test',avisos:true,resumen:false,densidad:'normal'};
// JSON.parse no garantiza el tipo: comprobamos los valores recuperados.
export function leer(texto:string|null):Preferencias{
  try{
    const p=JSON.parse(texto??'null');
    if(p && typeof p.nombre==='string' && typeof p.correo==='string' &&
       typeof p.avisos==='boolean' && typeof p.resumen==='boolean' &&
       (p.densidad==='normal'||p.densidad==='compacta'))return p;
  }catch{}
  return {...inicial};
}
