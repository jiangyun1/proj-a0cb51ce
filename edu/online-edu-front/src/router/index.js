import {createRouter,createWebHistory} from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import MainView from '@/views/MainView.vue'
/**
 * 定义路由数组
 */
const routes=[
    {
        path:"/",
        name:'main',
        component:MainView,
        children:[
            {
                path:"",
                component:HomeView
            }
        ]
    },
    {
        path: '/login',
        component: () => import('@/views/login.vue')
      },
    {
        path: '/404',
        component: () => import('@/views/404'),
        hidden: true
      },
]
const router=createRouter({
    history: createWebHistory(),
    routes
})

export default router
