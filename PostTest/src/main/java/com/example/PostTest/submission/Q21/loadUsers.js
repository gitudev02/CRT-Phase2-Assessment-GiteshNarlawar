async function loadUsers() {
  const list = document.getElementById('user-list');
  const error = document.getElementById('error');

  list.innerHTML = '';
  error.textContent = '';

  try {
    const response = await fetch('/api/users');
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}`);
    }

    const users = await response.json();

    for (const u of users) {
      const li = document.createElement('li');
      li.textContent = u.name;
      list.appendChild(li);
    }
  } catch (e) {
    error.textContent = 'Failed to load users.';
  }
}

