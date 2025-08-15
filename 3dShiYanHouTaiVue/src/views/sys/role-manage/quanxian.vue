<template>
  <!-- 角色和权限管理 -->
  <div class="app-container">
    <!-- 搜索版块 -->
    <el-form ref="form" class="filter-container">
      <el-input v-model="listQuery.title" clearable style="width: 200px" class="filter-item"
        placeholder="角色名称"></el-input>
      <el-select v-model="listQuery.type" clearable placeholder="角色类型">
        <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value">
        </el-option>
      </el-select>
      <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      <el-button class="filter-item" style="margin-left: 10px" type="primary" icon="el-icon-edit"
        @click="handleCreate">添加</el-button>
    </el-form>

    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%">
      <el-table-column type="index" :index="indexMethod" align="center" />
      <el-table-column label="角色名称" align="center">
        <template slot-scope="scope">
          <span>{{ scope.row.name }}</span>
        </template>
      </el-table-column>
      <el-table-column label="角色类型" align="center">
        <template slot-scope="scope">
          <span>{{
            scope.row.dataType === "1"
              ? "平台用户"
              : scope.row.dataType === "2"
                ? "机构用户"
                : "社区用户"
          }}</span>
        </template>
      </el-table-column>

      <el-table-column label="角色描述" align="center">
        <template slot-scope="scope">
          <span>{{ scope.row.description }}</span>
        </template>
      </el-table-column>

      <el-table-column label="创建时间" width="180px" align="center" prop="createTime" />
      <!-- <el-table-column label="创建时间" align="center">
        <template slot-scope="scope">
          <span>{{ scope.row.createTime }}</span>
        </template>
      </el-table-column> -->
      <el-table-column label="操作" align="center" width="300px" class-name="small-padding fixed-width">
        <template slot-scope="{ row }">
          <el-button size="mini" type="primary" @click="handleCheck(row)">查看</el-button>
          <el-button size="mini" type="primary" @click="handleUpdate(row)">编辑</el-button>
          <el-button size="mini" type="primary" @click="handleRoot(row)">分配权限</el-button>
          <el-button v-if="row.name !== '超级管理员'" size="mini" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 翻页 -->
    <div class="pagination">
      <pagination v-show="total > 0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize"
        @pagination="getList" />
    </div>

    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="800px"
      :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" label-position="right" class="data-formline" :rules="rules">
        <el-form-item prop="name">
          <span slot="label">角色名称：</span>
          <el-input v-model="temp.name" maxlength="25" placeholder="角色名称" style="width: 310px" clearable />
        </el-form-item>
        <el-form-item prop="dataType">
          <span slot="label">角色类型：</span>
          <el-select v-model="temp.dataType" style="width: 310px" clearable placeholder="角色类型" @change="unitChange">
            <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <!-- <el-form-item prop="dataType">
          <span slot="label">是否是登录本系统权限：</span>
          <el-select v-model="temp.systemLogin" style="width:225px;" clearable placeholder="角色类型" @change="unitChange">
            <el-option v-for="item in Options" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="dataType">
          <span slot="label">是否是登录APP权限：</span>
          <el-select v-model="temp.appLogin" style="width:225px;" clearable placeholder="角色类型" @change="unitChange">
            <el-option v-for="item in Options" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="dataType">
          <span slot="label">是否是坐席话务权限：</span>
          <el-select v-model="temp.answerPhone" style="width:225px;" clearable placeholder="角色类型" @change="unitChange">
            <el-option v-for="item in Options" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item> -->
        <el-form-item>
          <span slot="label">角色描述：</span>
          <el-input v-model="temp.description" maxlength="125" type="textarea" :rows="4" placeholder="角色名称"
            style="width: 100%" clearable />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取消</el-button>
        <el-button type="primary" :loading="dialoding"
          @click="dialogStatus === 'create' ? createData() : updateData()">确定</el-button>
      </div>
    </el-dialog>

    <!-- 查看 -->
    <el-dialog v-drag title="查看" :visible.sync="dialogFormShowVisible" width="800px">
      <el-form ref="check" :model="templook" class="data-formline" label-position="right" label-width="180px">
        <el-row>
          <el-col :span="24">
            <el-form-item prop="content">
              <span slot="label">角色名称：</span>
              {{ templook.name }}
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="content">
              <span slot="label">角色类型：</span>
              {{
                templook.dataType === "1"
                  ? "平台用户"
                  : templook.dataType === "2"
                    ? "机构用户"
                    : "社区用户"
              }}
            </el-form-item>
          </el-col>
        </el-row>
        <!-- <el-row>
          <el-col :span="24">
            <el-form-item prop="content">
              <span slot="label">是否是登录本系统权限</span>
              {{  templook.appLogin===1?'是': '否'  }}
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="content">
              <span slot="label">是否是登录APP权限：</span>
              {{  templook.appLogin===1?'是': '否'  }}
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="content">
              <span slot="label">是否是坐席话务权限：</span>
              {{  templook.appLogin===1?'是': '否'  }}
            </el-form-item>
          </el-col>
        </el-row> -->
        <el-row>
          <el-col :span="24">
            <el-form-item prop="content">
              <span slot="label">添加时间：</span>
              {{ templook.createTime }}
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="content">
              <span slot="label">角色描述：</span>
              {{ templook.description }}
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>

    <!-- 菜单权限 -->
    <el-dialog :visible.sync="permModalVisible" :title="menuTitle" width="800px" :styles="{ top: '30px' }"
      class="permModal" :close-on-click-modal="false">
      <div style="width: 100%; height: 40px; text-align: right">
        <Select v-model="openLevel" style="width: 100px; text-align: left; margin-right: 10px" @on-change="changeOpen">
          <Option value="0">展开所是</Option>
          <Option value="1">收合所是</Option>
          <Option value="2">仅展开一级</Option>
          <Option value="3">仅展开两级</Option>
        </Select>
        <Button @click="selectTreeAll">全选/反选</Button>
      </div>
      <Tree ref="tree" :data="permData" multiple show-checkbox :render="renderContent" :check-strictly="false"></Tree>
      <Spin v-if="treeLoading" size="large"></Spin>
      <div slot="footer">
        <el-button @click="permModalVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitPermLoading" @click="submitPermEdit">提交</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import util from "@/utils/util.js";
import { mapGetters } from "vuex";
import {
  getRolePageList,
  getRole,
  addRole,
  editRole,
  delRoleByIds,
  Roleexist,
} from "@/api/sys/role";
import { fileUrl, getAllPermissionList, editRolePerm } from "@/api/sys/index";
import { parseDate, getFileType, parseTime } from "@/utils";
import Pagination from "@/components/Pagination";

export default {
  name: "Quanxian",
  components: { Pagination },
  computed: {
    ...mapGetters([
      "id",
      "roles",
      "rolesIds",
      "departmentId",
      "departmentCode",
    ]),
  },
  directives: {
    drag: {
      // 指令的定义
      bind: function (el) {
        const odiv = el; // 获取当前元素
        el.onmousedown = (e) => {
          // 算出鼠标相对元素的位置
          const disX = e.clientX - odiv.offsetLeft;
          const disY = e.clientY - odiv.offsetTop;
          let left = "";
          let top = "";
          document.onmousemove = (e) => {
            // 用鼠标的位置减去鼠标相对元素的位置，得到元素的位置
            left = e.clientX - disX;
            top = e.clientY - disY;
            // 绑定元素位置到positionX和positionY上面
            // 移动当前元素
            odiv.style.left = left + "px";
            odiv.style.top = top + "px";
          };
          document.onmouseup = (e) => {
            document.onmousemove = null;
            document.onmouseup = null;
          };
        };
      },
    },
    // 注册一个局部的自定义指令 v-focus
    focus: {
      // 指令的定义
      inserted: function (el) {
        // 聚焦元素
        el.querySelector("input").focus();
      },
    },
  },
  data() {
    return {
      // --按钮菜单-------
      menuState: {
        add: false, // 添加
        edit: false, // 编辑
        delete: false, // 删除
        view: false, // 查看
        audit: false, // 审核
        input: false, // 导入
        output: false, // 导出
        upload: false, // 同步
        release: false, // 下发
      },
      // ---列表查询-----
      tableKey: 0,
      list: null,
      dialoding: false,
      total: 0,
      listLoading: true,
      FormLoading: false, // 按钮加载
      listQuery: {
        pageNumber: 1,
        pageSize: 10,
        department: "", // 部门code
        startDate: "", // 时间
        endDate: "",
        title: "",
        name: "",
        status: -1,
      },
      selectDate: undefined,
      // ------对话框 和 自定义参数--------------------
      temp: {}, // 添加和修改
      templook: {}, // 查看实体
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: "", // 对话框状态
      textMap: {
        update: "编辑",
        create: "创建",
      },
      typeOptions: [
        {
          value: "1",
          label: "平台用户",
        },
        {
          value: "2",
          label: "机构用户",
        },
        {
          value: "3",
          label: "社区用户",
        },
      ],
      Options: [
        {
          value: 1,
          label: "是",
        },
        {
          value: 0,
          label: "否",
        },
      ],
      // ----------------菜单-----------------
      menuTitle: "菜单权限",
      AreaOptions: [],
      paichusuoOptions: [],
      typeIndex: "1",
      lastName: "",
      permModalVisible: false,
      permData: [],
      treeLoading: true,
      openLevel: "0",
      submitPermLoading: false,
      editRolePermId: "",
      rules: {
        dataType: [
          { required: true, message: "请选择角色类型", trigger: "change" },
        ],
        name: [
          { required: true, message: "请填写角色名称", trigger: "change" },
        ],
      },
    };
  },
  mounted() { },
  created() {
    // 绑定权限树
    this.getPermList();
    // 执行查询
    this.getList();
  },
  methods: {
    // 序号
    indexMethod(index) {
      var pagestart = (this.listQuery.pageNumber - 1) * this.listQuery.pageSize;
      var pageindex = index + 1 + pagestart;
      return pageindex;
    },
    // 查询列表信息
    getList() {
      this.listLoading = true;
      getRolePageList(this.listQuery).then((response) => {
        this.listLoading = false;
        if (
          response.code === 20000 &&
          response.data &&
          response.data.total > 0
        ) {
          this.list = response.data.records;
          this.total = response.data.total;
        } else {
          this.list = [];
          this.total = 0;
        }
      });
    },
    // 查询按钮
    handleFilter() {
      this.listQuery.pageNumber = 1;
      this.getList();
    },
    // ----------------------------------方法--------------------
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        name: "",
        dataType: "",
      };
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp();
      this.dialogStatus = "create";
      this.dialogFormVisible = true;
      // 清空验证
      this.$nextTick(() => {
        this.$refs["dataForm"].clearValidate();
      });
    },
    // 提交添加数据
    createData() {
      this.$refs["dataForm"].validate((valid) => {
        if (valid) {
          this.dialoding = true;
          //   console.log('temp:' + JSON.stringify(this.temp))
          this.FormLoading = true;
          Roleexist(this.temp)
            .then((res) => {
              this.FormLoading = false;
              if (res.code === 20000) {
                if (res.data === 1) {
                  this.$notify({
                    title: "提示",
                    message: "角色名称已存在，不允许重复添加",
                    type: "error",
                    duration: 2000,
                  });
                  this.dialoding = false;
                } else {
                  this.FormLoading = true;
                  addRole(this.temp)
                    .then((response) => {
                      this.FormLoading = false;
                      if (response.code === 20000) {
                        this.dialogFormVisible = false;
                        this.$notify({
                          title: "提示",
                          message: "添加成功",
                          type: "success",
                          duration: 2000,
                        });
                        this.getList();
                        this.dialoding = false;
                      } else {
                        this.$notify({
                          title: "提示",
                          message: "添加失败",
                          type: "error",
                          duration: 2000,
                        });
                        this.dialoding = false;
                      }
                    })
                    .catch((err) => {
                      this.dialoding = false;
                    });
                }
              }
            })
            .catch((err) => {
              this.dialoding = false;
            });
        }
      });
    },
    // 打开修改对话框
    handleUpdate(row) {
      // 修改前页面初始化
      this.resetTemp();
      const tempData = Object.assign({}, row); // copy obj
      this.FormLoading = true;
      getRole(tempData.id).then((response) => {
        this.FormLoading = false;
        if (response.code === 20000) {
          this.temp = response.data;
          this.lastName = this.temp.name;
          this.dialogStatus = "update";
          this.dialogFormVisible = true;
          this.$nextTick(() => {
            this.$refs["dataForm"].clearValidate();
          });
        } else {
          this.$notify({
            title: "失败",
            message: response.msg,
            type: "error",
          });
        }
      });
    },
    // 提交修改数据
    updateData() {
      this.$refs["dataForm"].validate((valid) => {
        if (valid) {
          if (this.lastName !== this.temp.name) {
            this.FormLoading = true;
            Roleexist(this.temp).then((res) => {
              this.FormLoading = false;
              if (res.code === 20000) {
                if (res.data === 1) {
                  this.$notify({
                    title: "提示",
                    message: "角色名称已存在，请重新选择或填写其他名称",
                    type: "error",
                    duration: 2000,
                  });
                } else {
                  // 转换撰写时间类型
                  this.FormLoading = true;
                  // console.log('提交信息：' + JSON.stringify(this.temp))
                  editRole(this.temp).then((response) => {
                    this.FormLoading = false;
                    if (response.code === 20000) {
                      this.getList();
                      this.dialogFormVisible = false;
                      this.$notify({
                        title: "提示",
                        message: "修改成功",
                        type: "success",
                        duration: 2000,
                      });
                    } else {
                      this.$notify({
                        title: "失败",
                        message: "修改失败",
                        type: "error",
                      });
                    }
                  });
                }
              }
            });
          } else {
            this.FormLoading = true;
            // console.log('提交信息：' + JSON.stringify(this.temp))
            editRole(this.temp).then((response) => {
              this.FormLoading = false;
              if (response.code === 20000) {
                this.getList();
                this.dialogFormVisible = false;
                this.$notify({
                  title: "提示",
                  message: "修改成功",
                  type: "success",
                  duration: 2000,
                });
              } else {
                this.$notify({
                  title: "失败",
                  message: "修改失败",
                  type: "error",
                });
              }
            });
          }
        }
      });
    },
    // 打开查看对话框
    handleCheck(row) {
      this.listLoading = true;
      const tempData = Object.assign({}, row); // copy obj
      getRole(tempData.id).then((response) => {
        this.listLoading = false;
        if (response.code === 20000) {
          // 1. 回显查看对话框
          this.templook = response.data;
          // 2. 打开查看对话框
          this.dialogFormShowVisible = true;
        }
      });
    },
    // 根据本行ID删除数据
    handleDelete(row) {
      this.$confirm("此操作将永久删除该行数据, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          this.listLoading = true;
          const tempData = Object.assign({}, row); // copy obj
          // console.log('测试删除ID' + JSON.stringify(tempData.id))
          delRoleByIds(tempData.id).then((response) => {
            this.listLoading = false;
            if (response.code === 20000) {
              // console.log('测试删除' + JSON.stringify(response))
              this.$notify({
                title: "提示",
                message: "删除成功",
                type: "success",
                duration: 2000,
              });
              this.getList();
            } else {
              this.$notify({
                title: "失败",
                message: response.msg,
                type: "error",
              });
            }
          });
        })
        .catch(() => {
          this.$message({
            type: "info",
            message: "已取消删除",
          });
        });
    },
    unitChange(e) {
      //   console.log('选择：' + JSON.stringify(e))
      this.typeIndex = e.toString();
    },
    // ---------------------------------------------------------------------分配权限-----------------------------------------------------
    // ------------------------------------加载
    // --1.1 加载权限树形图
    getPermList() {
      this.treeLoading = true;
      getAllPermissionList().then((res) => {
        this.treeLoading = false;
        if (res.success) {
          // 已禁用和已删除节点不分配
          this.deleteDisableNode(res.data);
          this.permData = res.data;
        }
      });
    },
    // 1.2 递归标记禁用节点
    deleteDisableNode(permData) {
      const that = this;
      permData.forEach(function (e) {
        if (e.status === -1) {
          e.title = "[已禁用] " + e.title;
          e.disabled = true;
        }
        if (e.children && e.children.length > 0) {
          that.deleteDisableNode(e.children);
        }
      });
    },
    // ------------------------------------事件
    // 打开分配权限页面
    handleRoot(v) {
      this.menuTitle = v.name + "--菜单权限设置";
      // console.log('打开权限：' + JSON.stringify(v))
      // 匹配勾选
      const rolePerms = v.permissions;
      // 递归判断子节点
      this.checkPermTree(this.permData, rolePerms);

      this.editRolePermId = v.id;
      this.permModalVisible = true;
    },
    // 递归判断子节点
    checkPermTree(permData, rolePerms) {
      const that = this;
      permData.forEach(function (p) {
        if (that.hasPerm(p, rolePerms) && p.status !== -1) {
          p.checked = true;
        } else {
          p.checked = false;
        }
        if (p.children && p.children.length > 0) {
          that.checkPermTree(p.children, rolePerms);
        }
      });
    },
    // 判断角色拥是的权限节点勾选
    hasPerm(p, rolePerms) {
      let flag = false;
      for (let i = 0; i < rolePerms.length; i++) {
        if (p.id == rolePerms[i].permissionId) {
          flag = true;
          break;
        }
      }
      if (flag) {
        return true;
      }
      return false;
    },
    // 关闭分配权限菜单
    cancelPermEdit() {
      this.permModalVisible = false;
    },
    // --- 单击树形图
    renderContent(h, { root, node, data }) {
      let icon = "";
      if (data.level == 0) {
        icon = "ios-navigate";
      } else if (data.level == 1) {
        icon = "md-list-box";
      } else if (data.level == 2) {
        icon = "md-list";
      } else if (data.level == 3) {
        icon = "md-radio-button-on";
      } else {
        icon = "md-radio-button-off";
      }
      return h(
        "span",
        {
          style: {
            display: "inline-block",
            cursor: "pointer",
          },
          on: {
            click: () => {
              data.checked = !data.checked;
            },
          },
        },
        [
          h("span", [
            h("Icon", {
              props: {
                type: icon,
                size: "16",
              },
              style: {
                "margin-right": "8px",
                "margin-bottom": "3px",
              },
            }),
            h("span", { class: "ivu-tree-title" }, data.title),
          ]),
        ]
      );
    },
    // 展开树形图情况（按钮）
    changeOpen(v) {
      if (v === "0") {
        this.permData.forEach((e) => {
          //   console.log('展开所是' + JSON.stringify(e))
          e.expand = true;
          if (e.children && e.children.length > 0) {
            e.children.forEach((c) => {
              c.expand = true;
              if (c.children && c.children.length > 0) {
                c.children.forEach(function (b) {
                  b.expand = true;
                });
              }
            });
          }
        });
      } else if (v === "1") {
        this.permData.forEach((e) => {
          e.expand = false;
          if (e.children && e.children.length > 0) {
            e.children.forEach((c) => {
              c.expand = false;
              if (c.children && c.children.length > 0) {
                c.children.forEach(function (b) {
                  b.expand = false;
                });
              }
            });
          }
        });
      } else if (v === "2") {
        this.permData.forEach((e) => {
          e.expand = true;
          if (e.children && e.children.length > 0) {
            e.children.forEach((c) => {
              c.expand = false;
              if (c.children && c.children.length > 0) {
                c.children.forEach(function (b) {
                  b.expand = false;
                });
              }
            });
          }
        });
      } else if (v == "3") {
        this.permData.forEach((e) => {
          e.expand = true;
          if (e.children && e.children.length > 0) {
            e.children.forEach((c) => {
              c.expand = true;
              if (c.children && c.children.length > 0) {
                c.children.forEach(function (b) {
                  b.expand = false;
                });
              }
            });
          }
        });
      }
    },
    // 全选反选（按钮）
    selectTreeAll() {
      this.selectAllFlag = !this.selectAllFlag;
      const select = this.selectAllFlag;
      this.selectedTreeAll(this.permData, select);
    },
    // 递归全选节点----》全选反选
    selectedTreeAll(permData, select) {
      const that = this;
      permData.forEach(function (e) {
        e.checked = select;
        if (e.children && e.children.length > 0) {
          that.selectedTreeAll(e.children, select);
        }
      });
    },
    // 提交菜单权限（按钮）
    submitPermEdit() {
      this.submitPermLoading = true;
      let permIds = "";

      //  @check="(click, checked)=>{handleCheckChange(click, checked)}"

      const selectedNodes = this.$refs.tree.getCheckedNodes();

      selectedNodes.forEach(function (e) {
        permIds += e.id + ",";
      });
      permIds = permIds.substring(0, permIds.length - 1);
      //   console.log('所是选中的权限id：', permIds)
      // --编辑角色权限按钮
      if (this.editRolePermId !== "") {
        editRolePerm({
          roleId: this.editRolePermId,
          permIds: permIds,
        }).then((res) => {
          this.submitPermLoading = false;
          if (res.success) {
            this.$Message.success("操作成功");
            // 标记重新获取菜单数据
            this.$store.commit("setAdded", false);
            util.initRouter(this);
            // 重新绑定角色列表
            this.getList();
            this.permModalVisible = false;
          }
        });
      }
    },
  },
};
</script>

<style scoped></style>
