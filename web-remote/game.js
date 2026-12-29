// Input shared by the single game page and the hub.

/** Sends the pointer events of a canvas to url; the returned functions send keys and text there. */
function gameControl(canvas, url, onError) {
  let queue = [], sending = false;
  // one request at a time keeps the events in order
  async function send(line) {
    if (line.startsWith('move') && queue.length && queue[queue.length - 1].startsWith('move')) queue.pop();
    queue.push(line);
    if (sending) return;
    sending = true;
    while (queue.length) {
      const body = queue.join('\n');
      queue = [];
      try {
        const r = await fetch(url, { method: 'POST', headers: { 'X-Web-Remote': '1' }, body });
        if (!r.ok) throw new Error('HTTP ' + r.status);
      } catch (e) { onError('Không gửi được thao tác (' + e.message + ')'); }
    }
    sending = false;
  }
  function at(e) {  // object-fit: contain centres the picture, so remove the empty border first
    const b = canvas.getBoundingClientRect();
    const scale = Math.min(b.width / canvas.width, b.height / canvas.height);
    const x = (e.clientX - b.left - (b.width - canvas.width * scale) / 2) / scale;
    const y = (e.clientY - b.top - (b.height - canvas.height * scale) / 2) / scale;
    const clamp = (v, max) => Math.max(0, Math.min(max - 1, Math.floor(v)));
    return clamp(x, canvas.width) + ' ' + clamp(y, canvas.height);
  }
  canvas.addEventListener('pointerdown', e => { canvas.setPointerCapture(e.pointerId); send('down ' + at(e)); });
  canvas.addEventListener('pointermove', e => { if (canvas.hasPointerCapture(e.pointerId)) send('move ' + at(e)); });
  for (const end of ['pointerup', 'pointercancel']) canvas.addEventListener(end, e => send('up ' + at(e)));

  const held = new Map();  // physical key -> name: Shift released first would change e.key before keyup
  const release = id => { if (held.has(id)) { send('keyup ' + held.get(id)); held.delete(id); } };
  return {
    press(id, key) { if (!held.has(id)) { held.set(id, key); send('keydown ' + key); } },
    release,
    releaseAll() { [...held.keys()].forEach(release); },
    text(t) { send('text ' + t); },
  };
}

/** Fills #controls with the phone keys and the text box; target() is the control that gets them, or null. */
function gameKeys(target) {
  const KEYS = [['F1', 'Trái'], ['ArrowLeft', '◀', 'Sang trái'], ['ArrowUp', '▲', 'Lên'], ['Enter', 'OK'],
    ['ArrowDown', '▼', 'Xuống'], ['ArrowRight', '▶', 'Sang phải'], ['F2', 'Phải'], ['Backspace', 'Xóa']];
  const box = document.getElementById('controls');
  for (const [key, text, label] of KEYS) {
    const b = document.createElement('button');
    b.textContent = text;
    b.setAttribute('aria-label', label || text);
    b.onmousedown = e => e.preventDefault();  // keep the focus, or the keyboard stops reaching the game
    b.onpointerdown = () => target()?.press(b, key);
    b.onpointerup = b.onpointercancel = b.onpointerleave = () => target()?.release(b);
    b.onclick = e => { if (e.detail === 0) { target()?.press(b, key); target()?.release(b); } };  // keyboard activation
    box.append(b);
  }
  box.insertAdjacentHTML('beforeend', '<form><input name="t" maxlength="200" autocomplete="off" aria-label="Chữ cần gõ vào game" placeholder="Gõ chữ vào game"><button>Gửi</button></form>');
  box.querySelector('form').onsubmit = e => {
    e.preventDefault();
    const t = e.target.t;
    if (t.value && target()) { target().text(t.value); t.value = ''; }
  };
  const forGame = e => !['INPUT', 'BUTTON'].includes(e.target.tagName) && !e.ctrlKey && !e.metaKey && !e.altKey
    && (e.key.length === 1 || KEYS.some(([key]) => key === e.key));
  addEventListener('keydown', e => { if (forGame(e) && target()) { e.preventDefault(); target().press(e.code, e.key); } });
  addEventListener('keyup', e => target()?.release(e.code));
  addEventListener('blur', () => target()?.releaseAll());
}

/** Draws a PNG blob, resizing the canvas when the game screen changes size. */
async function gameDraw(canvas, blob) {
  const frame = await createImageBitmap(blob);
  if (canvas.width !== frame.width || canvas.height !== frame.height) { canvas.width = frame.width; canvas.height = frame.height; }
  canvas.getContext('2d').drawImage(frame, 0, 0);
  frame.close();
}

const wait = ms => new Promise(r => setTimeout(r, ms));
