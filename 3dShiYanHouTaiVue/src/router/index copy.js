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
    redirect: '/manager/dashboard/kanbanguanli',
    icon: 'el-icon-document',
    hidden: true,
    meta: {
      title: '管理系统'
    },
    children: [
      // 1.
      {
        path: '/manager/dashboard',
        component: () => import('@/views/manager/index'), // Parent router-view
        name: 'dashboard',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '统计分析'
        },
        children: [
          // 1.1 看板
          {
            path: '/manager/dashboard/kanbanguanli',
            component: () => import('@/views/manager/dashboard/kanban'),
            name: 'kanbanguanli',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '看板'
            }
          }

        ]
      },
      // 2.教务功能
      {
        path: '/manager/jiaowu',
        component: () => import('@/views/jiaowu/index'), // Parent router-view
        name: 'jiaowu',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '教务功能'
        },
        children: [
          // 2.1
          {
            path: '/manager/jiaowu/xueqilist',
            component: () => import('@/views/jiaowu/xueqilist/xueqilist'),
            name: 'xueqilist',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '学期配置'
            }
          },
          // 2.2
          {
            path: '/manager/jiaowu/kecheng',
            component: () => import('@/views/jiaowu/kecheng/kecheng'),
            name: 'kecheng',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '课程管理'
            }
          },
          // 2.3
          {
            path: '/manager/jiaowu/kanke',
            component: () => import('@/views/jiaowu/kanke/kanke'),
            name: 'kanke',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '开课管理'
            }
          },
          // 2.4
          {
            path: '/manager/jiaowu/kebiao',
            component: () => import('@/views/jiaowu/kebiao/kebiao'),
            name: 'kebiao',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '课表查看'
            }
          }

        ]
      },
      // 3.教学功能
      {
        path: '/manager/jiaoxue',
        component: () => import('@/views/jiaoxue/index'), // Parent router-view
        name: 'jiaoxue',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '教学功能'
        },
        children: [
          // 3.1
          {
            path: '/manager/jiaoxue/lilunzhishi',
            component: () => import('@/views/jiaoxue/lilunzhishi/lilunzhishi'),
            name: 'lilunzhishi',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '理论知识'
            }
          },
          // 3.2
          {
            path: '/manager/jiaoxue/xiti',
            component: () => import('@/views/jiaoxue/xiti/xiti'),
            name: 'xiti',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '习题编辑'
            }
          },
          // 3.3
          {
            path: '/manager/jiaoxue/shijuan',
            component: () => import('@/views/jiaoxue/shijuan/shijuan'),
            name: 'shijuan',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '试卷'
            }
          },
          // 3.4
          {
            path: '/manager/jiaoxue/shiyanjiaoxue',
            component: () => import('@/views/jiaoxue/shiyanjiaoxue/shiyanjiaoxue'),
            name: 'shiyanjiaoxue',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训教学'
            }
          },
          // 3.4
          {
            path: '/manager/jiaoxue/shiyanjieguo',
            component: () => import('@/views/jiaoxue/shiyanjieguo/shiyanjieguo'),
            name: 'shiyanjieguo',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训结果'
            }
          },
          // 3.4
          {
            path: '/manager/jiaoxue/shiyanxiangmu',
            component: () => import('@/views/jiaoxue/shiyanxiangmu/shiyanxiangmu'),
            name: 'shiyanxiangmu',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训项目'
            }
          },
          // 3.4
          // {
          //   path: '/manager/jiaoxue/shiyanchengji',
          //   component: () => import('@/views/jiaoxue/shiyanchengji/shiyanchengji'),
          //   name: 'shiyanchengji',
          //   icon: 'el-icon-document',
          //   hidden: false,
          //   meta: {
          //     title: '实训成绩统计'
          //   }
          // },
          // 3.4
          {
            path: '/manager/jiaoxue/jiaoxueziyuan',
            component: () => import('@/views/jiaoxue/jiaoxueziyuan/jiaoxueziyuan'),
            name: 'jiaoxueziyuan',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '教学资源管理'
            }
          }

        ]
      },
      // 4.虚拟实训
      {
        path: '/manager/xunishiyan',
        component: () => import('@/views/xunishiyan/index'), // Parent router-view
        name: 'xunishiyan',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '虚拟实训'
        },
        children: [
          // 4.1
          {
            path: '/manager/xunishiyan/shiyanleixing',
            component: () => import('@/views/xunishiyan/shiyanleixing/shiyanleixing'),
            name: 'shiyanleixing',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '实训类型'
            }
          },
          // 4.2
          {
            path: '/manager/xunishiyan/lilunzhishixuexi',
            component: () => import('@/views/xunishiyan/lilunzhishixuexi/lilunzhishixuexi'),
            name: 'lilunzhishixuexi',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '理论知识学习'
            }
          }

        ]
      },
      // 5.用户功能
      {
        path: '/manager/yonghu',
        component: () => import('@/views/yonghu/index'), // Parent router-view
        name: 'yonghu',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '用户功能'
        },
        children: [
          // 5.1
          {
            path: '/manager/yonghu/xueshengxuanke',
            component: () => import('@/views/yonghu/xueshengxuanke/xueshengxuanke'),
            name: 'xueshengxuanke',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '学员选课'
            }
          },
          {
            path: '/manager/yonghu/xueshengxuanke',
            component: () => import('@/views/yonghu/xueshengxuanke/xueshengxuanke'),
            name: 'xueshengxuanke',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '学员选课'
            }
          }

        ]
      },
      // 6.共享展示
      {
        path: '/manager/gongxiang',
        component: () => import('@/views/gongxiang/index'), // Parent router-view
        name: 'gongxiang',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '共享展示'
        },
        children: [
        // 5.1
          {
            path: '/manager/gongxiang/xiangmuzhanshi',
            component: () => import('@/views/gongxiang/xiangmuzhanshi/xiangmuzhanshi'),
            name: 'xiangmuzhanshi',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '项目展示'
            }
          },
          {
            path: '/manager/gongxiang/xiangmuzhanshi',
            component: () => import('@/views/gongxiang/xiangmuzhanshi/xiangmuzhanshi'),
            name: 'xiangmuzhanshi',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '项目展示'
            }
          }

        ]
      },
      // 7.系统功能
      {
        path: '/manager/xitong',
        component: () => import('@/views/xitong/index'), // Parent router-view
        name: 'xitong',
        icon: 'el-icon-menu',
        hidden: false,
        meta: {
          title: '系统功能'
        },
        children: [
        // 5.1
          {
            path: '/manager/xitong/zuzhijiagou',
            component: () => import('@/views/xitong/zuzhijiagou/zuzhijiagou'),
            name: 'zuzhijiagou',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '组织架构'
            }
          },
          {
            path: '/manager/xitong/zuzhijiagou',
            component: () => import('@/views/xitong/zuzhijiagou/zuzhijiagou'),
            name: 'zuzhijiagou',
            icon: 'el-icon-document',
            hidden: false,
            meta: {
              title: '组织架构'
            }
          }

        ]
      }

      // {
      //   path: '/chongzhimima',
      //   component: () => import('@/views/xitong/chongzhimima/chongzhimima'),
      //   name: 'chongzhimima',
      //   icon: 'el-icon-document',
      //   hidden: true,
      //   meta: {
      //     title: '修改密码'
      //   }
      // }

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
