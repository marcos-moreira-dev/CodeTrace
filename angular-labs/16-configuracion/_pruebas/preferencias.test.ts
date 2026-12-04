import {expect,it} from 'vitest';
import {inicial,leer} from '../preferencias';
it('restaura valores válidos y rechaza JSON inválido',()=>{expect(leer('{')).toEqual(inicial);expect(leer('{"nombre":"X"}')).toEqual(inicial);expect(leer(JSON.stringify({...inicial,avisos:false})).avisos).toBe(false)});
