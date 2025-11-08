import {createRouter, createWebHistory} from 'vue-router';
import HomeView from '../views/HomeView.vue';

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: '/',
            name: 'home',
            component: HomeView
        },
        {
            path: '/profile',
            name: 'profile',
            // route level code-splitting
            // this generates a separate chunk (About.[hash].js) for this route
            // which is lazy-loaded when the route is visited.
            component: () => import('../views/ProfileView.vue')
        },
        {
            path: '/bounty',
            name: 'bounty',
            component: () => import('../views/BountyView.vue')
        },
        {
            path: '/shop',
            name: 'shop',
            component: () => import('../views/ShopView.vue')
        },
        {
            path: '/map',
            name: 'map',
            component: () => import('../modules/map/components/Map.vue')
        },
        {
            path: '/scan',
            name: 'scan',
            component: () => import('../views/ScanView.vue')
        }
    ]
});

export default router;
