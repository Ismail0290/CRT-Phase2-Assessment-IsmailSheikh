import './App.css'

export async function loadUsers() {
  const userList = document.getElementById('user-list')
  const errorMessage = document.getElementById('error')

  if (!userList || !errorMessage) {
    return
  }

  try {
    const response = await fetch('/api/users')

    if (!response.ok) {
      throw new Error('Failed to load users')
    }

    const users = await response.json()

    userList.replaceChildren()
    errorMessage.textContent = ''

    users.forEach((user) => {
      const listItem = document.createElement('li')
      listItem.textContent = user.name
      userList.appendChild(listItem)
    })
  } catch (error) {
    userList.replaceChildren()
    errorMessage.textContent =
      error instanceof Error ? error.message : 'Failed to load users'
  }
}

function App() {
  return (
    <main className="users-page">
      <section className="users-panel">
        <div className="users-header">
          <h1>Users</h1>
          <button type="button" onClick={loadUsers}>
            Load users
          </button>
        </div>

        <p id="error" className="error" role="alert"></p>
        <ul id="user-list" className="user-list"></ul>
      </section>
    </main>
  )
}

export default App
