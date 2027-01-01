<script setup lang="ts">
// Local Account im Backend-Account-System: startet offline im offiziellen Demo-Modus.
const accounts = useAccountsStore()
const { account: legacy, load: loadLegacy, remove: removeLegacy } = useLocalAccount()
const name = ref('')
const error = ref('')
const local = computed(() => accounts.items.find((a) => a.kind === 'local') ?? null)
onMounted(async () => {
  loadLegacy()
  await accounts.load().catch(() => {})
  // Bestehenden Local Account (z. B. "Test") aus localStorage ins Backend übernehmen.
  if (!local.value && legacy.value) {
    await accounts.createLocal(legacy.value.name).catch((e) => (error.value = errorMessage(e)))
    if (local.value) removeLegacy()
  }
})
async function submit() {
  error.value = ''
  try { await accounts.createLocal(name.value); removeLegacy() }
  catch (e) { error.value = errorMessage(e) }
}
async function remove() {
  if (local.value) await accounts.remove(local.value.id).catch((e) => (error.value = errorMessage(e)))
  removeLegacy()
}
</script>

<template>
  <section class="local-account">
    <h3>Local Account</h3>
    <p>Nur offline / Singleplayer im offiziellen Demo-Modus. Für Vollversion und Online-Server Microsoft-Konto nötig. Kein Passwort.</p>
    <div v-if="local">
      <p>Angemeldet als <strong>{{ local.name }}</strong> (lokal{{ local.active ? ', aktiv' : '' }})</p>
      <button v-if="!local.active" type="button" @click="accounts.setActive(local.id)">Local Account benutzen</button>
      <button type="button" @click="remove">Local Account entfernen</button>
    </div>
    <form v-else @submit.prevent="submit">
      <input v-model="name" maxlength="16" placeholder="Name wählen" autocomplete="off">
      <button type="submit">Local Account erstellen</button>
    </form>
    <p v-if="error" role="alert">{{ error }}</p>
  </section>
</template>
