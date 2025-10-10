<template>
  <div class="code-editor-container">
    <div ref="editorContainer" class="monaco-editor"></div>
  </div>
</template>

<script>
import { ref, onMounted, onBeforeUnmount, watch } from 'vue';
import * as monaco from 'monaco-editor';

export default {
  name: 'CodeEditor',
  props: {
    modelValue: {
      type: String,
      default: ''
    },
    language: {
      type: String,
      default: 'java'
    },
    theme: {
      type: String,
      default: 'vs-dark'
    }
  },

  emits: ['update:modelValue'],

  setup(props, { emit }) {
    const editorContainer = ref(null);
    let editor = null;

    // Initialize the editor
    const initializeEditor = () => {
      if (editorContainer.value) {
        editor = monaco.editor.create(editorContainer.value, {
          value: props.modelValue,
          language: props.language,
          theme: props.theme,
          automaticLayout: true,
          minimap: {
            enabled: true
          },
          scrollBeyondLastLine: false,
          fontSize: 14,
          lineNumbers: 'on',
          renderLineHighlight: 'all',
          roundedSelection: true,
          selectOnLineNumbers: true,
          wordWrap: 'on'
        });

        // Update the model value when the content changes
        editor.onDidChangeModelContent(() => {
          const value = editor.getValue();
          emit('update:modelValue', value);
        });
      }
    };

    // Update the editor content when the model value changes
    watch(() => props.modelValue, (newValue) => {
      if (editor && newValue !== editor.getValue()) {
        editor.setValue(newValue);
      }
    });

    // Lifecycle hooks
    onMounted(() => {
      initializeEditor();
    });

    onBeforeUnmount(() => {
      if (editor) {
        editor.dispose();
      }
    });

    return {
      editorContainer
    };
  }
};
</script>

<style scoped>
.code-editor-container {
  width: 100%;
  height: 100%;
  border: 1px solid #ddd;
  border-radius: 4px;
  overflow: hidden;
}

.monaco-editor {
  width: 100%;
  height: 100%;
}
</style>
