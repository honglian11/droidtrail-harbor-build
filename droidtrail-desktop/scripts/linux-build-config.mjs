import path from 'node:path';
export function linuxBuildConfig(root, arch = 'x64') {
  if (!['x64', 'arm64'].includes(arch)) throw Error('Linux architecture must be x64 or arm64');
  return {
    extends: null, appId: 'com.droidtrail.desktop', productName: 'droidtrail-desktop',
    executableName: 'droidtrail-desktop', artifactName: '${productName}-${version}-linux-${arch}.${ext}',
    directories: {output: path.join(root, 'release', `linux-${arch}`)},
    afterPack:path.join(root,'scripts/verify-packaged-runtime-after-pack.cjs'),
    files: ['dist/**/*', 'electron/**/*', 'package.json'],
    extraResources: [
      {from: '../droidtrail-skill/scripts/harness/src', to: 'harness', filter: ['**/*.py', '**/resources/**', '!**/__pycache__/**']},
      {from: 'resources/droidtrail-recording', to: 'droidtrail-recording', filter: ['LICENSE.txt', 'NOTICE.md']},
      {from: 'resources/branding/droidtrail-desktop-app-icon.png', to: 'dock-icon.png'},
      {from: 'scripts/droidtrail-cli.mjs', to: 'cli/droidtrail-cli.mjs'},
      {from: 'build/packaged-cli', to: 'cli', filter: ['*.cjs','droidtrail-native-case.js','droidtrail-native-schema.js','runtime-build.json']},
      {from: 'resources/bin', to: 'bin'},
      {from: `resources/media-runtime/linux-${arch}`, to: `media-runtime/linux-${arch}`},
      {from: 'skills/droidtrail-desktop-cli', to: 'skills/droidtrail-desktop-cli', filter: ['**/*', '!**/.DS_Store']},
      {from: `resources/git-runtime/linux-${arch}`, to: `git-runtime/linux-${arch}`},
      {from: 'resources', to: 'resources', filter: ['**/*', '!bin{,/**}', '!media-runtime{,/**}', '!git-runtime{,/**}', '!quick-actions{,/**}', '!droidtrail-recording{,/**}', '!**/*.jar', '!.DS_Store']},
    ],
    linux: {icon:'resources/branding/droidtrail-desktop-app-icon.png',target: [{target: 'tar.gz', arch: [arch]}], category: 'Development', synopsis: 'droidtrail-desktop automation test workstation',
      desktop: {entry: {Name: 'droidtrail-desktop', Comment: 'Automation test workstation', Terminal: 'false'}}},
    deb: {depends: ['libgtk-3-0', 'libnss3', 'libxss1', 'libasound2', 'libgbm1', 'zlib1g'], maintainer: 'droidtrail-desktop'},
    publish: null,
  };
}
