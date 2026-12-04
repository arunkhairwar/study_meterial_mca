const fs = require('fs'), path = require('path');
const N = __dirname, esc = s => s.replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;');
let h = fs.readFileSync(path.join(N, process.argv[2]), 'utf8');
h = h.replace(/\{\{svg:([\w-]+)\}\}/g, (_, n) => fs.readFileSync(path.join(N,'dots',n+'.svg'),'utf8').replace(/<\?xml[^>]*>|<!DOCTYPE[^>]*>|<!--[\s\S]*?-->/g,''));
h = h.replace(/\{\{code:([\w\/.-]+)\}\}/g, (_, f) => '<pre>' + esc(fs.readFileSync(path.join(N,'code',f),'utf8').trimEnd()) + '</pre>');
if (/\{\{/.test(h)) throw new Error('unreplaced placeholder');
fs.writeFileSync(path.join(N, process.argv[3]), h);
