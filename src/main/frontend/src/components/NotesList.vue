<template>
  <div class="notes-list">
    <div v-if="loading" class="loading">Loading notes...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else>
      <!-- Add new note form -->
      <div class="add-note-form">
        <textarea 
          v-model="newNoteContent" 
          placeholder="Add a new note..." 
          rows="3"
        ></textarea>
        <button @click="addNote" :disabled="!newNoteContent.trim()">Add Note</button>
      </div>

      <!-- Notes list -->
      <div v-if="notes.length === 0" class="no-notes">
        No notes yet. Add your first note above.
      </div>
      <div v-else class="notes-container">
        <div v-for="note in sortedNotes" :key="note.id" class="note-card">
          <div class="note-header">
            <div class="note-date">
              {{ formatDate(note.updatedAt) }}
            </div>
            <div class="note-actions">
              <button v-if="editingNoteId !== note.id" @click="startEditing(note)" class="edit-btn">Edit</button>
              <button v-if="editingNoteId === note.id" @click="saveNote" class="save-btn">Save</button>
              <button v-if="editingNoteId === note.id" @click="cancelEditing" class="cancel-btn">Cancel</button>
              <button @click="deleteNote(note.id)" class="delete-btn">Delete</button>
            </div>
          </div>
          <div class="note-content">
            <textarea 
              v-if="editingNoteId === note.id" 
              v-model="editedNoteContent" 
              rows="5"
            ></textarea>
            <div v-else>{{ note.content }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, computed, watch } from 'vue';
import { useStore } from 'vuex';

export default {
  name: 'NotesList',
  props: {
    objectiveId: {
      type: Number,
      required: true
    },
    notes: {
      type: Array,
      default: () => []
    }
  },

  setup(props) {
    const store = useStore();

    const newNoteContent = ref('');
    const editingNoteId = ref(null);
    const editedNoteContent = ref('');

    // Computed properties
    const loading = computed(() => store.state.loading);
    const error = computed(() => store.state.error);
    const sortedNotes = computed(() => {
      return [...props.notes].sort((a, b) => {
        // Parse dates using ISO format from backend
        const parseDate = (dateString) => {
          if (!dateString) return new Date(0); // Default to epoch time if no date

          try {
            // Parse ISO-8601 format date string
            const date = new Date(dateString);
            if (!isNaN(date.getTime())) return date;

            // If parsing fails, log error and return epoch time
            console.error('Failed to parse date for sorting:', dateString);
            return new Date(0);
          } catch (e) {
            console.error('Error parsing date for sorting:', e, 'for string:', dateString);
            return new Date(0);
          }
        };

        // Sort by parsed dates
        return parseDate(b.updatedAt).getTime() - parseDate(a.updatedAt).getTime();
      });
    });

    // Methods
    const formatDate = (dateString) => {
      if (!dateString) return 'Unknown date';

      try {
        // Parse ISO-8601 format date string from backend
        const date = new Date(dateString);

        // Check if date is valid
        if (!isNaN(date.getTime())) {
          return date.toLocaleString();
        }

        // If parsing fails, log error and return original string
        console.error('Failed to parse date:', dateString);
        return dateString;
      } catch (e) {
        console.error('Error formatting date:', e, 'for string:', dateString);
        return dateString;
      }
    };

    const addNote = async () => {
      if (newNoteContent.value.trim()) {
        const note = {
          objectiveId: props.objectiveId,
          content: newNoteContent.value.trim()
        };

        await store.dispatch('createNote', {
          objectiveId: props.objectiveId,
          note
        });

        newNoteContent.value = '';
      }
    };

    const startEditing = (note) => {
      editingNoteId.value = note.id;
      editedNoteContent.value = note.content;
    };

    const saveNote = async () => {
      if (editingNoteId.value && editedNoteContent.value.trim()) {
        const note = props.notes.find(n => n.id === editingNoteId.value);
        if (note) {
          const updatedNote = { ...note, content: editedNoteContent.value.trim() };
          await store.dispatch('updateNote', updatedNote);
          editingNoteId.value = null;
          editedNoteContent.value = '';
        }
      }
    };

    const cancelEditing = () => {
      editingNoteId.value = null;
      editedNoteContent.value = '';
    };

    const deleteNote = async (noteId) => {
      if (confirm('Are you sure you want to delete this note?')) {
        await store.dispatch('deleteNote', noteId);
      }
    };

    // Watch for changes in objectiveId
    watch(() => props.objectiveId, async (newId) => {
      if (newId) {
        await store.dispatch('fetchNotes', newId);
      }
    });

    return {
      newNoteContent,
      editingNoteId,
      editedNoteContent,
      loading,
      error,
      sortedNotes,
      formatDate,
      addNote,
      startEditing,
      saveNote,
      cancelEditing,
      deleteNote
    };
  }
};
</script>

<style scoped>
.notes-list {
  width: 100%;
}

.add-note-form {
  margin-bottom: 1rem;
  display: flex;
  flex-direction: column;
}

.add-note-form textarea {
  margin-bottom: 0.5rem;
  resize: vertical;
}

.add-note-form button {
  align-self: flex-end;
}

.notes-container {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.note-card {
  background-color: #f8f9fa;
  border: 1px solid #dee2e6;
  border-radius: 4px;
  padding: 1rem;
}

.note-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 0.5rem;
}

.note-date {
  font-size: 0.85rem;
  color: #6c757d;
}

.note-actions {
  display: flex;
  gap: 0.5rem;
}

.note-actions button {
  padding: 0.25rem 0.5rem;
  font-size: 0.85rem;
}

.edit-btn, .save-btn {
  background-color: #28a745;
}

.cancel-btn {
  background-color: #6c757d;
}

.delete-btn {
  background-color: #dc3545;
}

.note-content {
  white-space: pre-wrap;
}

.note-content textarea {
  width: 100%;
  resize: vertical;
}

.no-notes {
  text-align: center;
  padding: 1rem;
  color: #6c757d;
}

.loading, .error {
  text-align: center;
  padding: 1rem;
}

.error {
  color: #dc3545;
}
</style>
