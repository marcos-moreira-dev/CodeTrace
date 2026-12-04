export interface Proyecto {id:string;titulo:string;categoria:'Web'|'Sistemas';descripcion:string;detalle:string;color:string}
export const proyectos:Proyecto[]=[
  {id:'optica',titulo:'Gestión óptica',categoria:'Sistemas',descripcion:'Órdenes de laboratorio y seguimiento.',detalle:'Propuesta conceptual para simplificar recepción, laboratorio y entrega.',color:'azul'},
  {id:'obrador',titulo:'Almendra',categoria:'Web',descripcion:'Presencia comercial de un obrador.',detalle:'Catálogo y composición adaptable a dispositivos.',color:'arena'},
  {id:'taller',titulo:'Mesa técnica',categoria:'Sistemas',descripcion:'Registro de reparaciones y estados.',detalle:'Una vista maestro-detalle comunica el avance de cada orden.',color:'verde'}
];
export function filtrar(categoria:string):Proyecto[]{return categoria==='Todos'?proyectos:proyectos.filter(p=>p.categoria===categoria);}
