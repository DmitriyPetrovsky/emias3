import '@vaadin/polymer-legacy-adapter/style-modules.js';
import '@vaadin/combo-box/src/vaadin-combo-box.js';
import 'Frontend/generated/jar-resources/flow-component-renderer.js';
import 'Frontend/generated/jar-resources/comboBoxConnector.js';
import '@vaadin/tooltip/src/vaadin-tooltip.js';
import '@vaadin/context-menu/src/vaadin-context-menu.js';
import 'Frontend/generated/jar-resources/contextMenuConnector.js';
import 'Frontend/generated/jar-resources/contextMenuTargetConnector.js';
import '@vaadin/multi-select-combo-box/src/vaadin-multi-select-combo-box.js';
import '@vaadin/button/src/vaadin-button.js';
import 'Frontend/generated/jar-resources/buttonFunctions.js';
import 'Frontend/generated/jar-resources/menubarConnector.js';
import '@vaadin/menu-bar/src/vaadin-menu-bar.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/notification/src/vaadin-notification.js';
import '@vaadin/vaadin-lumo-styles/color-global.js';
import '@vaadin/vaadin-lumo-styles/typography-global.js';
import '@vaadin/vaadin-lumo-styles/sizing.js';
import '@vaadin/vaadin-lumo-styles/spacing.js';
import '@vaadin/vaadin-lumo-styles/style.js';
import '@vaadin/vaadin-lumo-styles/vaadin-iconset.js';
import '@vaadin/common-frontend/ConnectionIndicator.js';

const loadOnDemand = (key) => {
  const pending = [];
  if (key === '806c9fd88d66486ade1969f7983cfa803ec6f111f657b334059be464b1153572') {
    pending.push(import('./chunks/chunk-bb82d57b93bb1634f572cc2485207e2e19a9182f56df455bde17ea98a81e2839.js'));
  }
  if (key === '49997c265b0092cb416f4fd4d7140a1f66ada0e1bce66eff2dee7167dc3642fc') {
    pending.push(import('./chunks/chunk-b98a526ff74855eba73c6910d8a9695377abaea6c8f643304f62853f85067cce.js'));
  }
  if (key === '63dbec81f2e2b8fbb246094294f6e1ba1a8cd606246ed34ce368a547a80c11ef') {
    pending.push(import('./chunks/chunk-b98a526ff74855eba73c6910d8a9695377abaea6c8f643304f62853f85067cce.js'));
  }
  if (key === '773d288e830974c42c309eb3681f3b7d374f9a21dbf9bfa4e74524e291d5148c') {
    pending.push(import('./chunks/chunk-bef51e51f0dea9aab11d5660c629c76e01e5e49083ad14fa8ccd1f9fa85ba038.js'));
  }
  if (key === '2127a03f2ecc5b40e4b4747a4a7ffe5a616d18d89a89584fd2d547c685144900') {
    pending.push(import('./chunks/chunk-9d3e077e8249d08052019684641161fa280e6239c65773e940ad34fb979a9d39.js'));
  }
  if (key === '6a9845940a227a63f29ec910c87c1900562c846f33e289b719311ecf49bb2b30') {
    pending.push(import('./chunks/chunk-b98a526ff74855eba73c6910d8a9695377abaea6c8f643304f62853f85067cce.js'));
  }
  if (key === '27cad6702c958eef669b5a5e1ef1150a0a50896489297244a82ebb624a8199a8') {
    pending.push(import('./chunks/chunk-eb421d9bc52af189c84810f14a5940d9cb9a6460ac576b2a604ff19b3d441688.js'));
  }
  return Promise.all(pending);
}

window.Vaadin = window.Vaadin || {};
window.Vaadin.Flow = window.Vaadin.Flow || {};
window.Vaadin.Flow.loadOnDemand = loadOnDemand;
window.Vaadin.Flow.resetFocus = () => {
 let ae=document.activeElement;
 while(ae&&ae.shadowRoot) ae = ae.shadowRoot.activeElement;
 return !ae || ae.blur() || ae.focus() || true;
}