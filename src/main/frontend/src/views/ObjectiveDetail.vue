<template>
  <div v-if="objectiveId" class="objective-detail">
    <div v-if="loading" class="loading">Loading objective details...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="objective" class="objective-content">
      <h2>{{ objective.title }}</h2>
      <div class="two-column-layout">
        <div class="column left-column">
          <div class="description-section">
            <h3>Description</h3>
            <div v-html="formattedDescription" class="formatted-description"></div>
          </div>

          <div class="notes-section">
            <h3>Notes</h3>
            <notes-list 
              :objective-id="objectiveId" 
              :notes="notes"
            />
          </div>
        </div>

        <div class="column code-column">
          <h3>Example Code</h3>
          <div class="tabs-container" v-if="topics.length > 0">
            <div class="tabs">
              <button 
                v-for="topic in topics" 
                :key="topic.id" 
                :class="['tab-button', { active: currentTopic && currentTopic.id === topic.id }]"
                @click="selectTopic(topic)"
              >
                {{ topic.letter }}
              </button>
            </div>
            <div class="tab-content" v-if="currentTopic">
              <div class="topic-name">{{ currentTopic.name }}</div>
              <div v-if="isMarkdownFile(currentTopic.exampleFile)" class="markdown-content-wrapper">
                <div v-html="renderMarkdown(codeValue)" class="markdown-content"></div>
              </div>
              <div v-else class="code-editor-wrapper">
                <code-editor 
                  v-model="codeValue" 
                  :language="getLanguageFromFilename(currentTopic.exampleFile)"
                  @update:modelValue="updateCode"
                />
              </div>
            </div>
          </div>
          <div v-else class="no-topics">
            No topics available for this objective.
          </div>
        </div>
      </div>
    </div>
    <div v-else class="not-found">
      <h2>Objective Not Found</h2>
      <p>The requested objective could not be found.</p>
    </div>
  </div>
</template>

<script>
import { computed, onMounted, ref, watch } from 'vue';
import { useStore } from 'vuex';
import { useRoute } from 'vue-router';
import CodeEditor from '../components/CodeEditor.vue';
import NotesList from '../components/NotesList.vue';

export default {
  name: 'ObjectiveDetail',
  components: {
    CodeEditor,
    NotesList
  },
  props: {
    id: {
      type: [String, Number],
      required: true
    }
  },

  setup(props) {
    const store = useStore();
    const route = useRoute();

    const objectiveId = computed(() => parseInt(props.id));
    const codeValue = ref('');

    // Computed properties
    const objective = computed(() => store.state.currentObjective);
    const notes = computed(() => store.state.notes);
    const topics = computed(() => store.state.topics);
    const currentTopic = computed(() => store.state.currentTopic);
    const loading = computed(() => store.state.loading);
    const error = computed(() => store.state.error);

    // Format description with HTML elements for better readability
    const formattedDescription = computed(() => {
      if (!objective.value || !objective.value.description) return '';

      // Use a local variable to avoid modifying the original description
      let formatted = objective.value.description;

      // Convert markdown-like headings to HTML headings
      formatted = formatted.replace(/^##\s+(.+)$/gm, '<h4>$1</h4>');
      formatted = formatted.replace(/^###\s+(.+)$/gm, '<h5>$1</h5>');

      // Convert markdown-like bullet points to HTML lists

      // Convert both hyphen-style and letter-style bullet points to list items
      formatted = formatted.replace(/^[-*]\s+(.+)$/gm, '<li>$1</li>');
      formatted = formatted.replace(/^([A-Z])\.\s+(.+)$/gm, '<li><strong>$1.</strong> $2</li>');

      // Find consecutive list items and wrap them in <ul> tags
      let listItemRegex = /<li>.*?<\/li>/g;
      let listItems = formatted.match(listItemRegex);

      if (listItems) {
        // Replace each list item with a placeholder
        let tempFormatted = formatted;
        listItems.forEach((item, index) => {
          tempFormatted = tempFormatted.replace(item, `__LIST_ITEM_${index}__`);
        });

        // Find consecutive placeholders and wrap them in <ul> tags
        let placeholderRegex = /__LIST_ITEM_\d+__(\s*__LIST_ITEM_\d+__)*/g;
        tempFormatted = tempFormatted.replace(placeholderRegex, match => {
          // Extract the placeholders
          let placeholders = match.match(/__LIST_ITEM_\d+__/g);

          // Replace each placeholder with its corresponding list item
          let listHtml = placeholders.map(placeholder => {
            let index = parseInt(placeholder.match(/__LIST_ITEM_(\d+)__/)[1]);
            return listItems[index];
          }).join('');

          return `<ul>${listHtml}</ul>`;
        });

        formatted = tempFormatted;
      }

      // Highlight rules and important points
      formatted = formatted.replace(/(!+\s*Important\s*!+)(.+?)(!+\s*End\s*Important\s*!+)/gs, 
        '<div class="important-note"><strong>Important:</strong>$2</div>');
      formatted = formatted.replace(/(!+\s*Rule\s*!+)(.+?)(!+\s*End\s*Rule\s*!+)/gs, 
        '<div class="rule-note"><strong>Rule:</strong>$2</div>');

      // Convert line breaks to paragraphs
      formatted = formatted.replace(/\n\n/g, '</p><p>');
      formatted = '<p>' + formatted + '</p>';

      // Add topics list after the description
      if (topics.value && topics.value.length > 0) {
        formatted += '<div class="topics-list"><h4>Topics:</h4><ul>';
        topics.value.forEach(topic => {
          formatted += `<li><strong>${topic.letter}</strong> - ${topic.name}</li>`;
        });
        formatted += '</ul></div>';
      }

      return formatted;
    });

    // Methods
    const fetchObjectiveData = async () => {
      // Clear the code value before fetching to avoid showing previous code
      codeValue.value = '';

      await store.dispatch('fetchObjective', objectiveId.value);
      if (objective.value) {
        await store.dispatch('fetchNotes', objectiveId.value);
        await store.dispatch('fetchTopics', objectiveId.value);

        // If there's a current topic, set the code value to its example code
        if (currentTopic.value) {
          codeValue.value = currentTopic.value.exampleCode;
        }
      }
    };

    const updateCode = (newCode) => {
      if (currentTopic.value) {
        // Update the current topic's example code
        const updatedTopic = { ...currentTopic.value, exampleCode: newCode };
        store.dispatch('updateTopic', updatedTopic);
      }
    };

    const selectTopic = (topic) => {
      store.commit('SET_CURRENT_TOPIC', topic);

      // Check if the code already has a topic comment at the top
      let code = topic.exampleCode || '';

      // Only add the topic comment for Java files, not for Markdown or other files
      if (topic.exampleFile && topic.exampleFile.toLowerCase().endsWith('.java')) {
        const topicComment = `// Topic ${topic.letter}: ${topic.name}`;

        // If the code doesn't start with the topic comment, add it
        if (!code.trim().startsWith('// Topic')) {
          code = `${topicComment}\n\n${code}`;

          // Update the topic with the new code that includes the comment
          const updatedTopic = { ...topic, exampleCode: code };
          store.dispatch('updateTopic', updatedTopic);
        }
      }

      codeValue.value = code;
    };

    const getLanguageFromFilename = (filename) => {
      if (!filename) return 'java'; // Default to Java

      const extension = filename.split('.').pop().toLowerCase();

      // Map file extensions to Monaco Editor language identifiers
      const languageMap = {
        'java': 'java',
        'md': 'markdown',
        'txt': 'plaintext',
        'js': 'javascript',
        'html': 'html',
        'css': 'css',
        'json': 'json',
        'xml': 'xml',
        'sql': 'sql',
        'py': 'python',
        'sh': 'shell'
      };

      return languageMap[extension] || 'java'; // Default to Java if extension not recognized
    };

    const isMarkdownFile = (filename) => {
      if (!filename) return false;
      return filename.toLowerCase().endsWith('.md');
    };

    const renderMarkdown = (markdown) => {
      if (!markdown) return '';

      // Simple Markdown to HTML conversion
      let html = markdown;

      // Convert headers
      html = html.replace(/^# (.+)$/gm, '<h1>$1</h1>');
      html = html.replace(/^## (.+)$/gm, '<h2>$1</h2>');
      html = html.replace(/^### (.+)$/gm, '<h3>$1</h3>');
      html = html.replace(/^#### (.+)$/gm, '<h4>$1</h4>');
      html = html.replace(/^##### (.+)$/gm, '<h5>$1</h5>');
      html = html.replace(/^###### (.+)$/gm, '<h6>$1</h6>');

      // Convert code blocks
      html = html.replace(/```([a-z]*)\n([\s\S]*?)\n```/g, (match, language, code) => {
        // Remove extra newlines that might be added after each line, especially for indented code
        const cleanedCode = code.replace(/\n[ \t]*\n/g, '\n');
        return `\n<pre class="code-block ${language}"><code>${escapeHtml(cleanedCode)}</code></pre>\n`;
      });

      // Convert inline code
      html = html.replace(/`([^`]+)`/g, '<code>$1</code>');

      // Convert bold and italic
      html = html.replace(/\*\*([^*]+)\*\*/g, '<strong>$1</strong>');
      html = html.replace(/\*([^*]+)\*/g, '<em>$1</em>');

      // Convert lists
      html = html.replace(/^- (.+)$/gm, '<li>$1</li>');
      html = html.replace(/(<li>.*<\/li>\n)+/g, '<ul>$&</ul>');

      // Convert numbered lists
      html = html.replace(/^\d+\. (.+)$/gm, '<li>$1</li>');
      html = html.replace(/(<li>.*<\/li>\n)+/g, '<ol>$&</ol>');

      // Convert paragraphs
      html = html.replace(/^(?!<[a-z]).+$/gm, '<p>$&</p>');

      // Convert links
      html = html.replace(/\[([^\]]+)\]\(([^)]+)\)/g, '<a href="$2" target="_blank">$1</a>');

      return html;
    };

    const escapeHtml = (unsafe) => {
      return unsafe
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
    };

    // Watch for changes in the route or objectiveId
    watch([() => route.params.id, () => props.id], async ([newRouteId, newPropId]) => {
      const newId = newPropId || newRouteId;
      if (newId) {
        // Clear current objective data before fetching new data
        store.commit('SET_CURRENT_OBJECTIVE', null);
        await fetchObjectiveData();
      }
    });

    // Lifecycle hooks
    onMounted(async () => {
      await fetchObjectiveData();
    });

    return {
      objective,
      objectiveId,
      notes,
      topics,
      currentTopic,
      loading,
      error,
      codeValue,
      updateCode,
      selectTopic,
      formattedDescription,
      getLanguageFromFilename,
      isMarkdownFile,
      renderMarkdown
    };
  }
};
</script>

<style scoped>
.objective-detail {
  padding: 1rem;
}

.objective-content {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.two-column-layout {
  display: flex;
  gap: 1.5rem;
  height: calc(100vh - 200px);
}

.column {
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 1rem;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
}

.left-column {
  flex: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
}

.description-section {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow-y: auto;
  margin-bottom: 1rem;
}

.code-column {
  flex: 2;
  display: flex;
  flex-direction: column;
  height: 100%;
}

.notes-section {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow-y: auto;
}

.description-section h3, .code-column h3, .notes-section h3 {
  margin-bottom: 0.5rem;
  color: #2c3e50;
}

.code-editor-wrapper {
  flex: 1;
  min-height: 0; /* Important for Firefox */
  display: flex;
  flex-direction: column;
}

.loading, .error, .not-found {
  text-align: center;
  padding: 2rem;
}

.error {
  color: #dc3545;
}

/* Formatted description styles */
.formatted-description {
  line-height: 1.6;
}

.formatted-description h4 {
  margin-top: 1.5rem;
  margin-bottom: 0.75rem;
  font-size: 1.2rem;
  color: #2c3e50;
  border-bottom: 1px solid #eaecef;
  padding-bottom: 0.3rem;
}

.formatted-description h5 {
  margin-top: 1.2rem;
  margin-bottom: 0.5rem;
  font-size: 1.1rem;
  color: #2c3e50;
}

.formatted-description p {
  margin-bottom: 1rem;
}

.formatted-description ul {
  margin-bottom: 1rem;
  padding-left: 2.5rem;
}

.formatted-description li {
  margin-bottom: 0.5rem;
}

.formatted-description .important-note,
.formatted-description .rule-note {
  margin: 1rem 0;
  padding: 0.8rem 1rem;
  border-radius: 4px;
  border-left: 4px solid;
}

.formatted-description .important-note {
  background-color: #fff8e6;
  border-left-color: #f0ad4e;
}

.formatted-description .rule-note {
  background-color: #e6f7ff;
  border-left-color: #1890ff;
}

.formatted-description .topics-list {
  margin-top: 1.5rem;
  padding-top: 1rem;
  border-top: 1px solid #eaecef;
}

.formatted-description .topics-list h4 {
  margin-top: 0;
  margin-bottom: 0.75rem;
}

.formatted-description .topics-list ul {
  margin-bottom: 0;
}

.formatted-description .topics-list li {
  margin-bottom: 0.3rem;
}

.tabs-container {
  display: flex;
  flex-direction: column;
  height: 100%;
}

.tabs {
  display: flex;
  border-bottom: 1px solid #ddd;
  margin-bottom: 1rem;
}

.tab-button {
  padding: 0.5rem 1rem;
  border: 1px solid #ddd;
  border-bottom: none;
  background-color: #f8f9fa;
  cursor: pointer;
  margin-right: 0.25rem;
  border-top-left-radius: 4px;
  border-top-right-radius: 4px;
  color: navy;
}

.tab-button.active {
  background-color: #fff;
  border-bottom: 1px solid #fff;
  margin-bottom: -1px;
  font-weight: bold;
}

.tab-content {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.topic-name {
  font-weight: bold;
  margin-bottom: 0.5rem;
  padding: 0.5rem;
  background-color: #f8f9fa;
  border-radius: 4px;
}

.no-topics {
  text-align: center;
  padding: 1rem;
  color: #6c757d;
}

.markdown-content-wrapper {
  flex: 1;
  min-height: 0; /* Important for Firefox */
  display: flex;
  flex-direction: column;
  overflow-y: auto;
  background-color: white;
  padding: 1rem;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.markdown-content {
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
  line-height: 1.6;
  color: #333;
}

.markdown-content h1,
.markdown-content h2,
.markdown-content h3,
.markdown-content h4,
.markdown-content h5,
.markdown-content h6 {
  margin-top: 1.5rem;
  margin-bottom: 1rem;
  font-weight: 600;
  line-height: 1.25;
  color: #2c3e50;
}

.markdown-content h1 {
  font-size: 2rem;
  border-bottom: 1px solid #eaecef;
  padding-bottom: 0.3rem;
}

.markdown-content h2 {
  font-size: 1.5rem;
  border-bottom: 1px solid #eaecef;
  padding-bottom: 0.3rem;
}

.markdown-content h3 {
  font-size: 1.25rem;
}

.markdown-content h4 {
  font-size: 1rem;
}

.markdown-content p {
  margin-top: 0;
  margin-bottom: 1rem;
}

.markdown-content ul,
.markdown-content ol {
  margin-top: 0;
  margin-bottom: 1rem;
  padding-left: 3rem;
}

.markdown-content li {
  margin-bottom: 0.25rem;
  padding-left: 3rem;
}

.markdown-content code {
  font-family: "SFMono-Regular", Consolas, "Liberation Mono", Menlo, monospace;
  padding: 0.2em 0.4em;
  margin: 0;
  font-size: 85%;
  background-color: lightgray;
  border-radius: 3px;
}

.markdown-content pre {
  font-family: "SFMono-Regular", Consolas, "Liberation Mono", Menlo, monospace;
  padding: 1rem;
  overflow: auto;
  font-size: 85%;
  line-height: 1.45;
  background-color: lightgray;
  border-radius: 3px;
  margin-top: 0;
  margin-bottom: 1rem;
}

.markdown-content pre code {
  padding: 0;
  margin: 0;
  background-color: lightgray;
  border-radius: 0;
  white-space: pre;
}

.markdown-content a {
  color: #0366d6;
  text-decoration: none;
}

.markdown-content a:hover {
  text-decoration: underline;
}

.markdown-content blockquote {
  margin: 0 0 1rem;
  padding: 0 1rem;
  color: #6a737d;
  border-left: 0.25rem solid #dfe2e5;
}

.markdown-content img {
  max-width: 100%;
  height: auto;
}
</style>
