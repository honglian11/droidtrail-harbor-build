const path = require('node:path');
const PRODUCT_NAME = 'droidtrail-desktop';
const KEYCHAIN_APP_NAME = 'DroidTrail';
function defaultDataDirectory(appData) {
  return path.join(appData, PRODUCT_NAME);
}
module.exports = { PRODUCT_NAME, KEYCHAIN_APP_NAME, defaultDataDirectory };
