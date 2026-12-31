// Local Account: nur ein lokaler Name fuer Offline/Singleplayer.
// Kein Online-Login, keine Auth-Umgehung, kein Passwort, kein Token.
const KEY = 'craftcity.localAccount'

export interface LocalAccount {
  name: string
  createdAt: string
}

export function useLocalAccount() {
  const account = useState<LocalAccount | null>('localAccount', () => null)

  function load() {
    if (!import.meta.client) return
    try {
      const raw = localStorage.getItem(KEY)
      account.value = raw ? (JSON.parse(raw) as LocalAccount) : null
    } catch {
      account.value = null
    }
  }

  function create(name: string) {
    const clean = name.trim().slice(0, 16)
    if (!/^[A-Za-z0-9_]{3,16}$/.test(clean)) {
      throw new Error('Name: 3-16 Zeichen, nur Buchstaben, Zahlen und _')
    }
    account.value = { name: clean, createdAt: new Date().toISOString() }
    if (import.meta.client) localStorage.setItem(KEY, JSON.stringify(account.value))
    return account.value
  }

  function remove() {
    account.value = null
    if (import.meta.client) localStorage.removeItem(KEY)
  }

  return { account, load, create, remove }
}
