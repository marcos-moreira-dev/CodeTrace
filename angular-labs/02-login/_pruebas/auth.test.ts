import {expect,it} from 'vitest';
import {accesoValido} from '../auth-demo';
it('acepta solo la pareja ficticia',()=>{expect(accesoValido(' DEMO@nexo.test ','Demo2026!')).toBe(true);expect(accesoValido('demo@nexo.test','incorrecta')).toBe(false)});
