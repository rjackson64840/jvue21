import { createStore } from 'vuex';
import axios from 'axios';

// Base URL for API requests
const API_URL = '/api';

export default createStore({
  state: {
    objectives: [],
    currentObjective: null,
    notes: [],
    topics: [],
    currentTopic: null,
    loading: false,
    error: null
  },

  getters: {
    getObjectiveById: (state) => (id) => {
      return state.objectives.find(objective => objective.id === id);
    }
  },

  mutations: {
    SET_OBJECTIVES(state, objectives) {
      state.objectives = objectives;
    },

    SET_CURRENT_OBJECTIVE(state, objective) {
      state.currentObjective = objective;
    },

    SET_NOTES(state, notes) {
      state.notes = notes;
    },

    ADD_NOTE(state, note) {
      state.notes.push(note);
    },

    UPDATE_NOTE(state, updatedNote) {
      const index = state.notes.findIndex(note => note.id === updatedNote.id);
      if (index !== -1) {
        state.notes.splice(index, 1, updatedNote);
      }
    },

    REMOVE_NOTE(state, noteId) {
      state.notes = state.notes.filter(note => note.id !== noteId);
    },

    UPDATE_OBJECTIVE(state, updatedObjective) {
      const index = state.objectives.findIndex(obj => obj.id === updatedObjective.id);
      if (index !== -1) {
        state.objectives.splice(index, 1, updatedObjective);
      }
      if (state.currentObjective && state.currentObjective.id === updatedObjective.id) {
        state.currentObjective = updatedObjective;
      }
    },

    SET_LOADING(state, isLoading) {
      state.loading = isLoading;
    },

    SET_ERROR(state, error) {
      state.error = error;
    },

    SET_TOPICS(state, topics) {
      state.topics = topics;
    },

    SET_CURRENT_TOPIC(state, topic) {
      state.currentTopic = topic;
    },

    ADD_TOPIC(state, topic) {
      state.topics.push(topic);
    },

    UPDATE_TOPIC(state, updatedTopic) {
      const index = state.topics.findIndex(topic => topic.id === updatedTopic.id);
      if (index !== -1) {
        state.topics.splice(index, 1, updatedTopic);
      }
    },

    REMOVE_TOPIC(state, topicId) {
      state.topics = state.topics.filter(topic => topic.id !== topicId);
    }
  },

  actions: {
    // Fetch all objectives
    async fetchObjectives({ commit }) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.get(`${API_URL}/objectives`);
        commit('SET_OBJECTIVES', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to fetch objectives');
        console.error('Error fetching objectives:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Fetch a specific objective by ID
    async fetchObjective({ commit }, objectiveId) {
      commit('SET_LOADING', true);
      // Clear current objective before fetching new one
      commit('SET_CURRENT_OBJECTIVE', null);
      try {
        const response = await axios.get(`${API_URL}/objectives/${objectiveId}`);
        commit('SET_CURRENT_OBJECTIVE', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to fetch objective');
        console.error('Error fetching objective:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Update an objective
    async updateObjective({ commit }, objective) {
      commit('SET_LOADING', true);
      try {
        // Make sure we're not sending exampleCode field
        const { id, title, description } = objective;
        const objectiveToUpdate = { id, title, description };

        const response = await axios.put(`${API_URL}/objectives/${objective.id}`, objectiveToUpdate);
        commit('UPDATE_OBJECTIVE', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to update objective');
        console.error('Error updating objective:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Fetch notes for an objective
    async fetchNotes({ commit }, objectiveId) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.get(`${API_URL}/objectives/${objectiveId}/notes`);
        commit('SET_NOTES', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to fetch notes');
        console.error('Error fetching notes:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Create a new note
    async createNote({ commit }, { objectiveId, note }) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.post(`${API_URL}/objectives/${objectiveId}/notes`, note);
        commit('ADD_NOTE', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to create note');
        console.error('Error creating note:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Update a note
    async updateNote({ commit }, note) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.put(`${API_URL}/notes/${note.id}`, note);
        commit('UPDATE_NOTE', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to update note');
        console.error('Error updating note:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Delete a note
    async deleteNote({ commit }, noteId) {
      commit('SET_LOADING', true);
      try {
        await axios.delete(`${API_URL}/notes/${noteId}`);
        commit('REMOVE_NOTE', noteId);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to delete note');
        console.error('Error deleting note:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Fetch topics for an objective
    async fetchTopics({ commit }, objectiveId) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.get(`${API_URL}/objectives/${objectiveId}/topics`);
        commit('SET_TOPICS', response.data);
        // Set the first topic as the current topic if there are any topics
        if (response.data.length > 0) {
          commit('SET_CURRENT_TOPIC', response.data[0]);
        } else {
          commit('SET_CURRENT_TOPIC', null);
        }
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to fetch topics');
        console.error('Error fetching topics:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Fetch a specific topic by ID
    async fetchTopic({ commit }, topicId) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.get(`${API_URL}/topics/${topicId}`);
        commit('SET_CURRENT_TOPIC', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to fetch topic');
        console.error('Error fetching topic:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Create a new topic
    async createTopic({ commit }, { objectiveId, topic }) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.post(`${API_URL}/objectives/${objectiveId}/topics`, topic);
        commit('ADD_TOPIC', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to create topic');
        console.error('Error creating topic:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Update a topic
    async updateTopic({ commit }, topic) {
      commit('SET_LOADING', true);
      try {
        const response = await axios.put(`${API_URL}/topics/${topic.id}`, topic);
        commit('UPDATE_TOPIC', response.data);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to update topic');
        console.error('Error updating topic:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    },

    // Delete a topic
    async deleteTopic({ commit }, topicId) {
      commit('SET_LOADING', true);
      try {
        await axios.delete(`${API_URL}/topics/${topicId}`);
        commit('REMOVE_TOPIC', topicId);
        commit('SET_ERROR', null);
      } catch (error) {
        commit('SET_ERROR', 'Failed to delete topic');
        console.error('Error deleting topic:', error);
      } finally {
        commit('SET_LOADING', false);
      }
    }
  }
});
