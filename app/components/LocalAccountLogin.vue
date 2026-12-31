<script setup lang="ts">
// Beim Login neben Microsoft-Account anzeigen.
// TODO: An Account-Store/Launch-Logik anschliessen, nur Offline-Launch erlauben.
const { account, load, create, remove } = useLocalAccount()
const name = ref('')
const error = ref('')
onMounted(load)

function submit() {
  error.value = ''
  try {
    create(name.value)
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'Ungueltiger Name'
  }
}
</script>

<template>
  <section class="local-account">
    <h3>Local Account</h3>
    <p>Nur offline / Singleplayer. Kein Online-Server, kein Passwort.</p>
    <div v-if="account">
      <p>Angemeldet als <strong>{{ account.name }}</strong> (lokal)</p>
      <button type="button" @click="remove">Local Account entfernen</button>
    </div>
    <form v-else @submit.prevent="submit">
      <input v-model="name" maxlength="16" placeholder="Name waehlen" autocomplete="off">
      <button type="submit">Local Account erstellen</button>
      <p v-if="error" role="alert">{{ error }}</p>
    </form>
  </section>
</template>
