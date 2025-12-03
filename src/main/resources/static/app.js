const messagesEl = document.getElementById('messages');
const inputEl = document.getElementById('input');
const sendBtn = document.getElementById('send');

function appendMessage(text, from='bot') {
  const div = document.createElement('div');
  div.className = from === 'user' ? 'msg user' : 'msg bot';
  div.innerText = text;
  messagesEl.appendChild(div);
  messagesEl.scrollTop = messagesEl.scrollHeight;
}

sendBtn.addEventListener('click', send);
inputEl.addEventListener('keydown', (e)=>{ if (e.key==='Enter') send(); });

function send(){
  const text = inputEl.value.trim();
  if (!text) return;
  appendMessage(text, 'user');
  inputEl.value = '';
  fetch('/api/message', {
    method: 'POST',
    headers: {'Content-Type':'application/json'},
    body: JSON.stringify({from: 'web-user', text})
  }).then(r=>r.text()).then(reply=>{
    appendMessage(reply, 'bot');
  }).catch(err=>{
    appendMessage('Error al conectar con backend', 'bot');
    console.error(err);
  });
}

// bienvenida
appendMessage('Hola, soy Durania. Escribe tu mensaje y te respondo aquí.', 'bot');
