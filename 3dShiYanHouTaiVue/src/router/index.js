import Vue from 'vue'
import Router from 'vue-router'

Vue.use(Router)

/* Layout */
import Layout from '@/layout'

export const constantRoutes = [
  {
    path: '/',
    name: 'shouye',
    component: () => import('@/views/login/index'),
    hidden: true
  },
  {
    path: '/redirect',
    name: 'redirect',
    component: Layout,
    hidden: true,
    children: [
      {
        path: '/redirect/:path*',
        component: () => import('@/views/redirect/index')
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: () => import('@/views/login/index'),
    hidden: true
  },
  {
    path: '/auth-redirect',
    name: 'auth-redirect',
    component: () => import('@/views/login/auth-redirect'),
    hidden: true
  },
  {
    path: '/404',
    name: '404',
    component: () => import('@/views/error-page/404'),
    hidden: true
  },
  {
    path: '/401',
    name: '401',
    component: () => import('@/views/error-page/401'),
    hidden: true
  }
]

export const stateRoutes = [
  {
    // 1. 首页
    path: '/manager',
    component: Layout,
    name: 'manager',
    icon: 'el-icon-document',
    hidden: false,
    meta: {
      title: '管理系统'
    },
    children: [
      {
        path: '/manager/kanbanguanli',
        component: () => import('@/views/kanban/index'), // Parent router-view
        name: 'kanbanguanli',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '看板'
        },
        children: [
          // 5.1
          {
            path: '/manager/kanbanguanli/kanban',
            component: () => import('@/views/kanban/kanbanguanli/kanban'),
            name: 'kanban',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '看板'
            }
          }

        ]
      },

      // 3.教学功能
      {
        path: '/manager/xuesheng',
        component: () => import('@/views/xuesheng/index'), // Parent router-view
        name: 'xuesheng',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '学员管理'
        },
        children: [
          // 3.1
          {
            path: '/manager/xuesheng/xueshengguanli',
            component: () => import('@/views/xuesheng/xueshengguanli/xueshengguanli'),
            name: 'xueshengguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '学员管理'
            }
          }

        ]
      },

      // 7.习题管理
      {
        path: '/manager/xiti',
        component: () => import('@/views/xiti/index'), // Parent router-view
        name: 'xiti',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '习题管理'
        },
        children: [
          {
            path: '/manager/xiti/xitiguanli',
            component: () => import('@/views/xiti/xitiguanli/xitiguanli'),
            name: 'xitiguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '习题管理'
            }
          }

        ]
      },

      // 6.理论学习
      {
        path: '/manager/lilun',
        component: () => import('@/views/lilun/index'), // Parent router-view
        name: 'lilun',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '科普管理'
        },
        children: [
          {
            path: '/manager/lilun/lilunguanli',
            component: () => import('@/views/lilun/lilunguanli/lilunguanli'),
            name: 'lilunguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '科普管理'
            }
          },
          {
            path: '/manager/xitongziliao/wenzhangguanli',
            component: () => import('@/views/xitongziliao/wenzhangguanli/wenzhangguanli'),
            name: 'wenzhangguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '科普文章'
            }
          },
          {
            path: '/manager/xitongziliao/jiaoxueziyuan',
            component: () => import('@/views/xitongziliao/jiaoxueziyuan/jiaoxueziyuan'),
            name: 'jiaoxueziyuan',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '科普资料'
            }
          }

        ]
      },
      // 7.实训管理
      {
        path: '/manager/shiyan',
        component: () => import('@/views/shiyan/index'), // Parent router-view
        name: 'shiyan',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '实训管理'
        },
        children: [
          {
            path: '/manager/shiyan/shiyanguanli',
            component: () => import('@/views/shiyan/shiyanguanli/shiyanguanli'),
            name: 'shiyanguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训管理'
            }
          },
          {
            path: '/manager/shiyan/shiyanxinxi',
            component: () => import('@/views/shiyan/shiyanguanli/shiyanxinxi'),
            name: 'shiyanxinxi',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训信息'
            }
          },
          {
            path: '/manager/shiyan/shiyanleibie',
            component: () => import('@/views/shiyan/shiyanleibie/shiyanleibie'),
            name: 'shiyanleibie',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训类别'
            }
          },
          {
            path: '/manager/shiyan/shiyanlianxi',
            component: () => import('@/views/shiyan/shiyanlianxi/shiyanlianxi'),
            name: 'shiyanlianxi',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '学习记录'
            }
          },
          {
            path: '/manager/shiyan/cuotihuigu',
            component: () => import('@/views/shiyan/cuotihuigu/cuotilist'),
            name: 'kaohecuoti',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '考核错题'
            }
          },
          {
            path: '/manager/shiyan/shiyanguanmo',
            component: () => import('@/views/shiyan/shiyanguanmo/shiyanguanmo'),
            name: 'shiyanguanmo',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训观摩'
            }
          }

        ]
      },
      // 试卷管理
      {
        path: '/manager/shijuanguanli',
        component: () => import('@/views/shijuanguanli/index'), // Parent router-view
        name: 'shijuanguanli',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '试卷管理'
        },
        children: [
          {
            path: '/manager/shijuanguanli/shijuanguanli',
            component: () => import('@/views/shijuanguanli/shijuanguanli/shijuanguanli'),
            name: 'shijuanguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '试卷管理'
            }
          }
        ]
      },
      // 成绩展示
      {
        path: '/manager/scoreShow',
        component: () => import('@/views/scoreShow/index'), // Parent router-view
        name: 'scoreShow',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '成绩分析'
        },
        children: [
          {
            path: '/manager/scoreShow/scoreExperimentShow',
            component: () => import('@/views/scoreShow/scoreExperimentShowList'),
            name: 'scoreExperimentShowList',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训成绩'
            }
          },
          {
            path: '/manager/scoreShow/scoreTheoryShow',
            component: () => import('@/views/scoreShow/scoreTheoryShowList'),
            name: 'scoreTheoryShowList',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '理论成绩'
            }
          }
        ]
      },

      // // 考试管理
      {
        path: '/manager/kaoshiguanli',
        component: () => import('@/views/kaoshiguanli/index'), // Parent router-view
        name: 'kaoshiguanli',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '考试管理'
        },
        children: [
          // 5.1
          {
            path: '/manager/kaoshiguanli/kaoshianpai',
            component: () => import('@/views/kaoshiguanli/kaoshianpai/kaoshianpai'),
            name: 'kaoshianpai',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '考试安排'
            }
          },
          {
            path: '/manager/kaoshiguanli/shijuankaoshi',
            component: () => import('@/views/kaoshiguanli/shijuankaoshi/shijuankaoshi'),
            name: 'shijuankaoshi',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '试卷考试'
            }
          },
          {
            path: '/manager/kaoshiguanli/cuotihuigu',
            component: () => import('@/views/kaoshiguanli/cuotihuigu/cuotilist'),
            name: 'liluncuot',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '理论错题'
            }
          }

        ]
      },

      // 管理员设置
      {
        path: '/manager/guanliyuanshezhi',
        component: () => import('@/views/guanliyuanshezhi/index'), // Parent router-view
        name: 'guanliyuanshezhi',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '系统设置'
        },
        children: [

          {
            path: '/manager/guanliyuanshezhi/jigouguanli',
            component: () => import('@/views/guanliyuanshezhi/jigouguanli/jigouguanli'),
            name: 'jigouguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '机构管理'
            }
          },
          // 4.1.1 用户管理
          {
            path: '/xitong/shezhi/xitongyonghu',
            component: () => import('@/views/sys/user-manager/userManage'),
            name: 'xitongyonghu',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '用户管理'
            }
          },
          // 4.4.1 角色管理
          {
            path: '/xitong/shezhi/jiaose',
            component: () => import('@/views/sys/role-manage/quanxian'),
            name: 'jiaose',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '角色管理'
            }
          }
          //  4.4.2 菜单管理
          // {
          //   path: '/xitong/shezhi/caidan',
          //   component: () => import('@/views/sys/menu-manage/caidan'),
          //   name: 'caidan',
          //   icon: 'el-icon-document',
          //   hidden: false,
          //   meta: {
          //     title: '菜单管理'
          //   }
          // }

        ]
      }
      // 系统资料

    ]
  }
]

/**
 * asyncRoutes
 * the routes that need to be dynamically loaded based on user roles
 */
export const asyncRoutes = [
  // 404 page must be placed at the end !!!
  {
    path: '*',
    redirect: '/',
    hidden: true
  }
]

const createRouter = () =>
  new Router({
    scrollBehavior: () => ({
      y: 0
    }),
    routes: constantRoutes
  })

const router = createRouter()

export function resetRouter() {
  const newRouter = createRouter()
  router.matcher = newRouter.matcher // reset router
}

export default router
