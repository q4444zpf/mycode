
<template>
  <div class="search">
    <Card>
      <!-- 按钮 -->
      <Row class="operation">
        <Button v-has="'add'" type="primary" class="filter-item" icon="md-add" @click="addMenu">添加子页面</Button>
        <Button v-has="'add'" type="primary" class="filter-item" icon="md-add" @click="addButton">添加按钮</Button>
        <Button v-has="'add'" icon="md-add" class="filter-item" @click="addRootMenu">添加顶部菜单</Button>
        <Button icon="md-trash" @click="delAll" class="filter-item">批量删除</Button>
        <Dropdown @on-click="handleDropdown">
          <Button class="filter-item">
            更多操作
            <Icon type="md-arrow-dropdown"></Icon>
          </Button>
          <DropdownMenu slot="list">
            <DropdownItem name="refresh">刷新</DropdownItem>
            <DropdownItem name="expandOne">收合所有</DropdownItem>
            <DropdownItem name="expandTwo">仅展开一级</DropdownItem>
            <DropdownItem name="expandThree">仅展开两级</DropdownItem>
            <DropdownItem name="expandAll">展开所有</DropdownItem>
          </DropdownMenu>
        </Dropdown>
        <i-switch v-model="strict" size="large" style="margin-left:5px">
          <span slot="open">级联</span>
          <span slot="close">单选</span>
        </i-switch>
      </Row>
      <!-- 页面 -->
      <Row type="flex" justify="start" class="code-row-bg">
        <!-- 左侧树形列表 -->
        <Col span="6">
        <Alert show-icon>
          当前选择编辑：
          <span class="select-title">{{ editTitle }}</span>
          <a v-if="menuForm.id" class="select-clear" @click="cancelEdit">取消选择</a>
        </Alert>
        <Input v-model="searchKey" suffix="ios-search" placeholder="输入菜单名搜索" clearable @on-change="search" />
        <div class="tree-bar" :style="{maxHeight: maxHeight}">
          <Tree ref="tree" :data="data" show-checkbox :render="renderContent" :check-strictly="!strict" @on-check-change="changeSelect"></Tree>
        </div>
        <Spin v-if="loading" size="large" fix></Spin>
        </Col>

        <!-- 右侧修改 -->
        <Col span="9" style="margin-left:10px">
        <Form ref="menuForm" :model="menuForm" :label-width="100" :rules="menuFormValidate">
          <!-- 1. 类型 -->
          <FormItem label="类型" prop="type">
            <div v-show="menuForm.type===-1">
              <Icon type="ios-navigate-outline" size="16" style="margin:0 5px 3px 0;"></Icon>
              <span>顶部菜单</span>
            </div>
            <div v-show="menuForm.type===0">
              <Icon type="ios-list-box-outline" size="16" style="margin:0 5px 3px 0;"></Icon>
              <span>页面菜单</span>
            </div>
            <div v-show="menuForm.type===1">
              <Icon type="md-radio-button-on" size="16" style="margin:0 5px 3px 0;"></Icon>
              <span>操作按钮</span>
            </div>
          </FormItem>
          <!-- 2.1 标题名称 type==0 菜单-->
          <FormItem v-if="menuForm.type===-1||menuForm.type===0" label="名称" prop="title">
            <Input v-model="menuForm.title" />
          </FormItem>
          <!-- 2.2 按钮名称 type==1 按钮-->
          <FormItem v-if="menuForm.type===1" label="名称" prop="title">
            <Tooltip placement="right" content="操作按钮名称不得重复">
              <Input v-model="menuForm.title" />
            </Tooltip>
          </FormItem>
          <!-- 4. 请求路径 菜单和按钮公用-->
          <FormItem label="请求路径" prop="path">
            <Tooltip placement="right" :max-width="230" transfer content="填写后台请求URL，后台将作权限拦截，若无可填写'无'或其他">
              <Input v-model="menuForm.path" style="width:550px" />
            </Tooltip>
          </FormItem>
          <!-- 5. 按钮权限类型 type==1 按钮 -->
          <FormItem v-if="menuForm.type===1" label="按钮权限类型" prop="buttonType">
            <Select v-model="menuForm.buttonType" placeholder="请选择或输入搜索" filterable clearable>
              <Option v-for="(item, i) in dictPermissions" :key="i" :value="item.value">{{ item.title }}</Option>
            </Select>
          </FormItem>
          <!-- 6.1 菜单英文名称 type==0 菜单  -->
          <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="路由英文名" prop="name">
            <Tooltip placement="right" content="需唯一">
              <Input v-model="menuForm.name" />
            </Tooltip>
          </FormItem>
          <!-- 6.2 按钮英文名称 type==1 按钮 -->
          <FormItem v-if="menuForm.type===1" label="英文名" prop="name">
            <Tooltip placement="right" content="需唯一">
              <Input v-model="menuForm.name" />
            </Tooltip>
          </FormItem>
          <!-- 7. 图标 菜单和按钮公用 -->
          <FormItem v-if="menuForm.type===-1||menuForm.type===0" label="图标" prop="icon">
            <icon-choose v-model="menuForm.icon"></icon-choose>
          </FormItem>
          <!-- 8. 前端组件路径  type==0 菜单-->
          <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="前端组件" prop="component">
            <Input v-model="menuForm.component" />
          </FormItem>
          <!-- 9.  第三方网页链接 相当于a链接 -->
          <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="第三方网页链接" prop="url">
            <Tooltip placement="right" content="前端组件需为 sys/monitor/monitor 时生效">
              <Input v-model="menuForm.url" placeholder="http://" />
            </Tooltip>
          </FormItem>
          <!-- 10.本地页面跳转 跳转到其他路由 -->
          <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="默认页面">
            <Tooltip placement="right" content="需唯一">
              <Input v-model="menuForm.redirect" style="width:500px" />
            </Tooltip>
          </FormItem>
          <!-- 11. 设置菜单前后排序 -->
          <FormItem label="排序值" prop="sortOrder">
            <InputNumber v-model="menuForm.sortOrder" :max="1000" :min="0"></InputNumber>
            <span style="margin-left:5px">值越小越靠前，支持小数</span>
          </FormItem>
          <!-- 12 设置菜单是否始终显示 -->
          <FormItem v-if="menuForm.level===1" label="始终显示" prop="showAlways">
            <i-switch v-model="menuForm.showAlways" size="large">
              <span slot="open">启用</span>
              <span slot="close">禁用</span>
            </i-switch>
            <Tooltip content="当设为不始终显示时，一级菜单下仅有一个子级菜单只会显示该子级菜单，避免用户多次点击" placement="right" transfer max-width="280" style="display: inline-block !important;">
              <Icon type="md-help-circle" size="20" color="#c5c5c5" style="margin-left:10px;cursor:pointer;" />
            </Tooltip>
          </FormItem>
          <!-- 13 设置菜单是否启用 -->
          <FormItem label="是否启用" prop="status">
            <i-switch v-model="menuForm.status" size="large" :true-value="0" :false-value="-1">
              <span slot="open">启用</span>
              <span slot="close">禁用</span>
            </i-switch>
          </FormItem>
          <!-- 14 是否隐藏 -->
          <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="是否隐藏" prop="status">
            <i-switch v-model="menuForm.hidden" size="large">
              <span slot="open">隐藏</span>
              <span slot="close">显示</span>
            </i-switch>
          </FormItem>
          <!-- 15 保持按钮 -->
          <Form-item>
            <Button style="margin-right:5px" :loading="submitLoading" type="primary" icon="ios-create-outline" @click="submitEdit">修改并保存</Button>
            <Button @click="handleReset">重置</Button>
          </Form-item>
        </Form>
        </Col>
      </Row>
    </Card>

    <!-- 添加和修改对话框 -->
    <Modal v-model="menuModalVisible" draggable :title="modalTitle" :mask-closable="false" :width="800" :styles="{top: '30px'}">
      <Form ref="menuFormAdd" :model="menuFormAdd" :label-width="100" :rules="menuFormValidate">
        <!-- 1. 菜单类型 -->
        <!-- 1.1 顶级节点 -->
        <div v-if="showParent">
          <FormItem label="上级节点：">{{ parentTitle }}</FormItem>
        </div>
        <!-- 1.2 子节点 -->
        <FormItem label="类型" prop="type">
          <div v-show="menuFormAdd.type===-1">
            <Icon type="ios-navigate-outline" size="16" style="margin:0 5px 3px 0;"></Icon>
            <span>顶部菜单</span>
          </div>
          <div v-show="menuFormAdd.type===0">
            <Icon type="ios-list-box-outline" size="16" style="margin:0 5px 3px 0;"></Icon>
            <span>页面菜单</span>
          </div>
          <div v-show="menuFormAdd.type===1">
            <Icon type="md-radio-button-on" size="16" style="margin:0 5px 3px 0;"></Icon>
            <span>操作按钮</span>
          </div>
        </FormItem>
        <!-- 2. 名称 -->
        <!-- 2.1 菜单名称 -->
        <FormItem v-if="menuFormAdd.type===-1||menuFormAdd.type===0" label="名称" prop="title">
          <Input v-model="menuFormAdd.title" />
        </FormItem>
        <!-- 2.2 按钮名称 -->
        <FormItem v-if="menuFormAdd.type===1" label="名称" prop="title">
          <Tooltip placement="right" content="操作按钮名称不得重复">
            <Input v-model="menuFormAdd.title" style="width:368px" />
          </Tooltip>
        </FormItem>
        <!-- 3.1 菜单路径 -->
        <FormItem v-if="menuFormAdd.type===-1||menuFormAdd.type===0" label="请求路径" prop="path">
          <Tooltip placement="right" :max-width="230" transfer content="填写后台请求URL，后台将作权限拦截，若无可填写'无'或其他">
            <Input v-model="menuFormAdd.path" style="width:368px" />
          </Tooltip>
        </FormItem>
        <!-- 4. 按钮类型 -->
        <FormItem v-if="menuFormAdd.type===1" label="按钮权限类型" prop="buttonType">
          <Select v-model="menuFormAdd.buttonType" placeholder="请选择或输入搜索" filterable clearable>
            <Option v-for="(item, i) in dictPermissions" :key="i" :value="item.value">{{ item.title }}</Option>
          </Select>
        </FormItem>
        <!-- 5. 英文名称 菜单英文名名称-->
        <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="英文名" prop="name">
          <Tooltip placement="right" content="需唯一">
            <Input v-model="menuFormAdd.name" style="width:368px" />
          </Tooltip>
        </FormItem>
        <!-- 6. 图标 -->
        <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="图标" prop="icon">
          <icon-choose v-model="menuFormAdd.icon"></icon-choose>
        </FormItem>
        <!-- 7. 前端组件路径 -->
        <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="前端组件" prop="component">
          <Input v-model="menuFormAdd.component" />
        </FormItem>
        <!-- 8. 第三方网页链接 -->
        <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="第三方网页链接" prop="url">
          <Tooltip placement="right" content="前端组件需为 sys/monitor/monitor 时生效">
            <Input v-model="menuFormAdd.url" placeholder="http://" style="width:368px" />
          </Tooltip>
        </FormItem>
        <!-- 9. 页面跳转，跳转子页面 -->
        <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="默认页面">
          <Tooltip placement="right" content="需唯一">
            <Input v-model="menuForm.redirect" style="width:368px" />
          </Tooltip>
        </FormItem>
        <!-- 10. 排序值 -->
        <FormItem label="排序值" prop="sortOrder">
          <InputNumber v-model="menuFormAdd.sortOrder" :max="1000" :min="0"></InputNumber>
          <span style="margin-left:5px">值越小越靠前，支持小数</span>
        </FormItem>
        <!-- 11. 始终显示 -->
        <FormItem v-if="menuFormAdd.level===1" label="始终显示" prop="showAlways">
          <i-switch v-model="menuFormAdd.showAlways" size="large">
            <span slot="open">启用</span>
            <span slot="close">禁用</span>
          </i-switch>
          <Tooltip content="当设为不始终显示时，一级菜单下仅有一个子级菜单只会显示该子级菜单，避免用户多次点击" placement="right" transfer max-width="280" style="display: inline-block !important;">
            <Icon type="md-help-circle" size="20" color="#c5c5c5" style="margin-left:10px;cursor:pointer;" />
          </Tooltip>
        </FormItem>
        <!-- 12. 是否启用 -->
        <FormItem label="是否启用" prop="status">
          <i-switch v-model="menuFormAdd.status" size="large" :true-value="0" :false-value="-1">
            <span slot="open">启用</span>
            <span slot="close">禁用</span>
          </i-switch>
        </FormItem>
        <!-- 13. 是否隐藏 -->
        <FormItem v-if="menuFormAdd.type===0||menuFormAdd.type===-1" label="是否隐藏" prop="status">
          <i-switch v-model="menuForm.hidden" size="large">
            <span slot="open">隐藏</span>
            <span slot="close">显示</span>
          </i-switch>
        </FormItem>
      </Form>
      <div slot="footer">
        <Button type="text" @click="cancelAdd">取消</Button>
        <Button type="primary" :loading="submitLoading" @click="submitAdd">提交</Button>
      </div>
    </Modal>
  </div>
</template>

<script>
Vue.use(iView)
import {
  getAllPermissionList,
  addPermission,
  editPermission,
  deletePermission,
  searchPermission
} from '@/api/sys/menu'
import { get_Permission } from './permission'
import Vue from 'vue'
import iView from 'iview'
import IconChoose from '@/views/my-components/icon-choose'
import util from '@/utils/util.js'
import 'iview/dist/styles/iview.css'
export default {
  name: 'MenuManage',
  components: {
    IconChoose
  },
  data() {
    return {
      loading: true,
      strict: true,
      maxHeight: '500px',
      expandLevel: 1,
      menuModalVisible: false,
      iconModalVisible: false,
      selectList: [],
      selectCount: 0,
      showParent: false,
      searchKey: '',
      parentTitle: '',
      editTitle: '',
      modalTitle: '',
      menuForm: {
        id: '',
        title: '',
        name: '',
        icon: '',
        path: '',
        component: '',
        parentId: '',
        buttonType: '',
        type: 0,
        sortOrder: 0,
        level: null,
        status: 0,
        url: '',
        showAlways: true,
        redirect: '',
        hidden: false
      },
      menuFormAdd: {
        id: '',
        title: '',
        name: '',
        icon: '',
        path: '',
        component: '',
        parentId: '',
        buttonType: '',
        type: 0,
        sortOrder: 0,
        level: null,
        status: 0,
        url: '',
        showAlways: true,
        redirect: '',
        hidden: false
      },
      menuFormValidate: {
        title: [{ required: true, message: '名称不能为空', trigger: 'blur' }],
        name: [
          { required: true, message: '路由英文名不能为空', trigger: 'blur' }
        ],
        icon: [{ required: true, message: '图标不能为空', trigger: 'click' }],
        path: [{ required: true, message: '路径不能为空', trigger: 'blur' }],
        component: [
          { required: true, message: '前端组件不能为空', trigger: 'blur' }
        ]
      },
      submitLoading: false,
      data: [],
      dictPermissions: []
    }
  },
  mounted() {
    // 计算高度
    const height = document.documentElement.clientHeight
    this.maxHeight = Number(height - 287) + 'px'
    this.init()
  },
  methods: {
    init() {
      // 绑定按钮类型
      this.dictPermissions = get_Permission()
      this.getAllList()
    },
    // 加载树形图
    getAllList() {
      this.loading = true
      this.getRequest('/sys/permission/getAllList').then(res => {
        // console.log('res:' + JSON.stringify(res.data))
        this.loading = false
        if (res.success) {
          // 仅展开指定级数 默认后台已展开所有
          const expandLevel = this.expandLevel
          res.data.forEach(function(e) {
            if (expandLevel === 1) {
              if (e.level === 0) {
                e.expand = false
              }
              if (e.children && e.children.length > 0) {
                e.children.forEach(function(c) {
                  if (c.level === 1) {
                    c.expand = false
                  }
                  if (c.children && c.children.length > 0) {
                    c.children.forEach(function(b) {
                      if (b.level === 2) {
                        b.expand = false
                      }
                    })
                  }
                })
              }
            } else if (expandLevel === 2) {
              if (e.level === 0) {
                e.expand = true
              }
              if (e.children && e.children.length > 0) {
                e.children.forEach(function(c) {
                  if (c.level === 1) {
                    c.expand = false
                  }
                  if (c.children && c.children.length > 0) {
                    c.children.forEach(function(b) {
                      if (b.level === 2) {
                        b.expand = false
                      }
                    })
                  }
                })
              }
            } else if (expandLevel === 3) {
              if (e.level === 0) {
                e.expand = true
              }
              if (e.children && e.children.length > 0) {
                e.children.forEach(function(c) {
                  if (c.level === 1) {
                    c.expand = true
                  }
                  if (c.children && c.children.length > 0) {
                    c.children.forEach(function(b) {
                      if (b.level === 2) {
                        b.expand = false
                      }
                    })
                  }
                })
              }
            } else if (expandLevel === 4) {
              if (e.level === 0) {
                e.expand = true
              }
              if (e.children && e.children.length > 0) {
                e.children.forEach(function(c) {
                  if (c.level === 1) {
                    c.expand = true
                  }
                  if (c.children && c.children.length > 0) {
                    c.children.forEach(function(b) {
                      if (b.level === 2) {
                        b.expand = false
                      }
                    })
                  }
                })
              }
            }
          })
          this.data = res.data
        }
      })
    },
    // 树形图单击
    renderContent(h, { root, node, data }) {
      let icon = ''
      if (data.type === -1) {
        icon = 'ios-navigate'
      } else if (data.type === 0) {
        icon = 'md-list-box'
      } else if (data.type === 1) {
        icon = 'md-radio-button-on'
      } else {
        icon = 'md-radio-button-off'
      }
      return h(
        'span',
        {
          style: {
            display: 'inline-block',
            cursor: 'pointer'
          },
          on: {
            click: () => {
              this.selectTree(data)
            }
          }
        },
        [
          h('span', [
            h('Icon', {
              props: {
                type: icon,
                size: '16'
              },
              style: {
                'margin-right': '8px',
                'margin-bottom': '3px'
              }
            }),
            h(
              'span',
              {
                class: {
                  'ivu-tree-title': true,
                  'ivu-tree-title-selected': data.id === this.menuForm.id
                }
              },
              data.title
            )
          ])
        ]
      )
    },
    // 批量删除
    handleDropdown(name) {
      if (name === 'expandOne') {
        this.expandLevel = 1
        this.getAllList()
      } else if (name === 'expandTwo') {
        this.expandLevel = 2
        this.getAllList()
      } else if (name === 'expandThree') {
        this.expandLevel = 3
        this.getAllList()
      }
      if (name === 'expandAll') {
        this.expandLevel = 4
        this.getAllList()
      } else if (name === 'refresh') {
        this.getAllList()
      }
    },
    search() {
      if (this.searchKey) {
        this.loading = true
        searchPermission({ title: this.searchKey }).then(res => {
          this.loading = false
          if (res.success) {
            this.data = res.data
          }
        })
      } else {
        this.getAllList()
      }
    },
    cancelEdit() {
      const data = this.$refs.tree.getSelectedNodes()[0]
      if (data) {
        data.selected = false
      }
      this.$refs.menuForm.resetFields()
      this.menuForm.id = ''
      delete this.menuForm.id
      this.editTitle = ''
    },
    cancelAdd() {
      this.menuModalVisible = false
    },
    handleReset() {
      const type = this.menuForm.type
      this.$refs.menuForm.resetFields()
      this.menuForm.icon = ''
      this.menuForm.component = ''
      this.menuForm.type = type
    },
    submitEdit() {
      this.$refs.menuForm.validate(valid => {
        if (valid) {
          if (!this.menuForm.id) {
            this.$Message.warning('请先点击选择要修改的菜单节点')
            return
          }
          this.submitLoading = true
          if (this.menuForm.sortOrder === null) {
            this.menuForm.sortOrder = ''
          }
          if (this.menuForm.buttonType === null) {
            this.menuForm.buttonType = ''
          }
          if (this.menuForm.type === 1) {
            this.menuForm.name = ''
            this.menuForm.icon = ''
            this.menuForm.component = ''
          }
          if (this.menuForm.permTypes === '') {
            var permTypes = ['']
            this.menuForm.permTypes = permTypes
          }
          //   console.log('修改的提交信息：' + JSON.stringify(this.menuForm))
          editPermission(this.menuForm).then(res => {
            console.log('提交结果：' + JSON.stringify(res))
            this.submitLoading = false
            if (res.success) {
              this.$Message.success('编辑成功')
              // 标记重新获取菜单数据
              //   this.$store.commit('setAdded', false)
              util.initRouter(this)
              this.init()
              this.menuModalVisible = false
            } else {
              this.$Message.success('编辑失败：' + res.msgg)
            }
          })
        }
      })
    },
    submitAdd() {
      this.$refs.menuFormAdd.validate(valid => {
        if (valid) {
          this.submitLoading = true
          if (this.menuFormAdd.type === 1) {
            this.menuFormAdd.name = ''
            this.menuFormAdd.icon = ''
            this.menuFormAdd.component = ''
          }
          addPermission(this.menuFormAdd).then(res => {
            this.submitLoading = false
            if (res.success) {
              this.$Message.success('添加成功')
              // 标记重新获取菜单数据
              //   this.$store.commit('setAdded', false)
              util.initRouter(this)
              this.init()
              this.menuModalVisible = false
            }
          })
        }
      })
    },
    addMenu() {
      if (this.menuForm.id === '' || this.menuForm.id === null) {
        this.$Message.warning('请先点击选择一个菜单权限节点')
        return
      }
      if (this.menuForm.type === 1) {
        this.$Message.warning('请选择页面')
        return
      }
      this.parentTitle = this.menuForm.title
      this.modalTitle = '添加子节点(可拖动)'
      this.showParent = true
      const type = 0
      const component = ''
      this.menuFormAdd = {
        icon: '',
        type: type,
        parentId: this.menuForm.id,
        level: Number(this.menuForm.level) + 1,
        sortOrder: 0,
        buttonType: '',
        status: 0,
        showAlways: true,
        redirect: ''
      }
      if (this.menuForm.level === 0) {
        this.menuFormAdd.path = '/'
        this.menuFormAdd.component = 'Main'
      }
      this.menuModalVisible = true
    },
    addButton() {
      if (this.menuForm.id === '' || this.menuForm.id === null) {
        this.$Message.warning('请先点击选择一个菜单权限节点')
        return
      }
      if (this.menuForm.type === 1) {
        this.$Message.warning('请选择页面')
        return
      }
      this.parentTitle = this.menuForm.title
      this.modalTitle = '添加子节点(可拖动)'
      this.showParent = true
      const type = 1
      this.menuFormAdd = {
        icon: '',
        type: type,
        parentId: this.menuForm.id,
        level: Number(this.menuForm.level) + 1,
        sortOrder: 0,
        buttonType: '',
        status: 0,
        showAlways: true
      }
      if (this.menuForm.level === 0) {
        this.menuFormAdd.path = '/'
        this.menuFormAdd.component = 'Main'
      }
      this.menuModalVisible = true
    },
    addRootMenu() {
      this.modalTitle = '添加顶部菜单(可拖动)'
      this.showParent = false
      this.menuFormAdd = {
        type: -1,
        level: 0,
        sortOrder: 0,
        status: 0
      }
      this.menuModalVisible = true
    },
    // 树形单击操作
    selectTree(v) {
      //   console.log('您选择了：' + JSON.stringify(v))
      this.menuFormAdd.type === v.type
      if (v && v.id !== this.menuForm.id) {
        // 转换null为""
        for (const attr in v) {
          if (v[attr] === null) {
            v[attr] = ''
          }
        }
        const str = JSON.stringify(v)
        const menu = JSON.parse(str)
        this.menuForm = menu
        this.editTitle = menu.title
      } else {
        this.cancelEdit()
      }
    },
    // 树形check选中
    changeSelect(v) {
      // console.log('您选择了：' + JSON.stringify(v))
      this.selectCount = v.length
      this.selectList = v
    },
    delAll() {
      if (this.selectCount <= 0) {
        this.$Message.warning('您还未勾选要删除的数据')
        return
      }
      this.$Modal.confirm({
        title: '确认删除',
        content: '您确认要删除所选的 ' + this.selectCount + ' 条数据?',
        onOk: () => {
          let ids = ''
          this.selectList.forEach(function(e) {
            ids += e.id + ','
          })
          ids = ids.substring(0, ids.length - 1)
          //   console.log('删除ID：' + ids)
          deletePermission(ids).then(res => {
            if (res.success) {
              this.$Message.success('删除成功')
              // 标记重新获取菜单数据
              //   this.$store.commit('setAdded', false)
              util.initRouter(this)
              this.selectList = []
              this.selectCount = 0
              this.cancelEdit()
              this.init()
            } else {
              this.$notify({
                title: '提示',
                message: res.msg,
                type: 'error',
                duration: 2000
              })
            }
          })
        }
      })
    }
  }
}
</script>
<style scoped>
.filter-item {
  display: inline-block;
  vertical-align: top;
  margin-bottom: 10px;
  margin-left: 2px;
  margin-right: 2px;
}
</style>
