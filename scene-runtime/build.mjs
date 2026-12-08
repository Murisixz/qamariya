// SPDX-License-Identifier: GPL-3.0-or-later
// Bundles the QScene runtime into a single offline file and copies it to the Android assets.
import { build } from 'esbuild';
import { copyFileSync, mkdirSync, readdirSync } from 'node:fs';

const outDirs = ['dist', '../android/app/src/main/assets/qscene'];
await build({
  entryPoints: ['src/main.js'],
  bundle: true,
  minify: true,
  format: 'iife',
  target: ['chrome80'],
  outfile: 'dist/qscene.js',
  legalComments: 'eof',
  logLevel: 'info',
});
for (const d of outDirs) {
  mkdirSync(d, { recursive: true });
  if (d !== 'dist') copyFileSync('dist/qscene.js', `${d}/qscene.js`);
  copyFileSync('src/index.html', `${d}/index.html`);
  copyFileSync('src/style.css', `${d}/qscene.css`);
  mkdirSync(`${d}/fonts`, { recursive: true });
  for (const f of readdirSync('src/fonts')) copyFileSync(`src/fonts/${f}`, `${d}/fonts/${f}`);
}
console.log('QScene runtime built →', outDirs.join(', '));
