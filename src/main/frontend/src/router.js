import { createRouter, createWebHistory } from 'vue-router';
import HomePage from './views/Home.vue';

const routes = [
  {
    path: '/',
    name: 'HomePage',
    component: HomePage,
    children: [
      {
        path: 'objective/:id',
        name: 'ObjectiveDetail',
        component: () => import('./views/ObjectiveDetail.vue'),
        props: true
      }
    ]
  }
];

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL || '/'),
  routes
});

export default router;
