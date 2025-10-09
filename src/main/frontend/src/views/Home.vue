<template>
  <div class="home-container">
    <div class="sidebar">
      <h2>Java 21 Objectives</h2>
      <div v-if="loading" class="loading">Loading objectives...</div>
      <div v-else-if="error" class="error">{{ error }}</div>
      <ul v-else class="objectives-list">
        <li 
          v-for="objective in objectives" 
          :key="objective.id"
          :class="{ active: currentObjectiveId === objective.id }"
          @click="selectObjective(objective.id)"
        >
          {{ objective.title }}
        </li>
      </ul>
    </div>

    <div class="main-content">
      <div v-if="!currentObjective" class="welcome">
        <h2>Welcome to Java 21 Exam Objectives</h2>
        <p>Select an objective from the list to view its details, example code, and add your notes.</p>
      </div>
      <router-view />
    </div>
  </div>
</template>

<script>
import { computed, onMounted, ref } from 'vue';
import { useStore } from 'vuex';
import { useRouter, useRoute } from 'vue-router';

export default {
  name: 'HomePage',

  setup() {
    const store = useStore();
    const router = useRouter();
    const route = useRoute();

    const currentObjectiveId = ref(null);

    // Computed properties
    const objectives = computed(() => store.state.objectives);
    const currentObjective = computed(() => store.state.currentObjective);
    const loading = computed(() => store.state.loading);
    const error = computed(() => store.state.error);

    // Methods
    const selectObjective = (id) => {
      currentObjectiveId.value = id;
      router.push({ name: 'ObjectiveDetail', params: { id } });
    };

    // Lifecycle hooks
    onMounted(async () => {
      await store.dispatch('fetchObjectives');

      // If we have an ID in the route, select that objective
      if (route.params.id) {
        currentObjectiveId.value = parseInt(route.params.id);
        // Also fetch the objective data
        await store.dispatch('fetchObjective', currentObjectiveId.value);
      }
    });

    return {
      objectives,
      currentObjective,
      currentObjectiveId,
      loading,
      error,
      selectObjective
    };
  }
};
</script>

<style scoped>
.home-container {
  display: flex;
  height: calc(100vh - 80px); /* Adjust based on header height */
}

.sidebar {
  width: 300px;
  background-color: #f8f9fa;
  border-right: 1px solid #dee2e6;
  padding: 1rem;
  overflow-y: auto;
}

.main-content {
  flex: 1;
  padding: 1rem;
  overflow-y: auto;
}

.objectives-list {
  list-style: none;
  padding: 0;
}

.objectives-list li {
  padding: 0.75rem 1rem;
  border-bottom: 1px solid #dee2e6;
  cursor: pointer;
  transition: background-color 0.2s;
}

.objectives-list li:hover {
  background-color: #e9ecef;
}

.objectives-list li.active {
  background-color: #007bff;
  color: white;
}

.welcome {
  text-align: center;
  margin-top: 2rem;
}

.loading, .error {
  padding: 1rem;
  text-align: center;
}

.error {
  color: #dc3545;
}
</style>
