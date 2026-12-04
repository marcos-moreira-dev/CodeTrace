import {expect,it} from 'vitest';
import {filtrar} from '../proyectos';
it('filtra las familias de proyecto',()=>{expect(filtrar('Todos')).toHaveLength(3);expect(filtrar('Web').map(p=>p.id)).toEqual(['obrador']);expect(filtrar('Sistemas')).toHaveLength(2)});
