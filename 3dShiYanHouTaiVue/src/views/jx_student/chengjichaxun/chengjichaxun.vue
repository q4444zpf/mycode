<template>
  <div class="assemble">
    <el-form ref="form" class="filter-container">
      <el-input class="filter-item" style="width: 200px" placeholder="关键词"></el-input>
      <el-button type="primary" class="btnmgleft">查询</el-button>
      <!-- <el-button type="success" class="btnmg">新增</el-button> -->
    </el-form>
    <el-table :data="tableData" style="width: 100%">
      <el-table-column prop="chuangjianren" align="center" label="创建人"></el-table-column>
      <el-table-column prop="date" align="center" label="创建日期"></el-table-column>
      <el-table-column prop="look" align="center" label="信息状态"></el-table-column>
      <el-table-column prop="name" align="center" label="学期名称"></el-table-column>
      <el-table-column prop="address" align="center" label="选课时间"></el-table-column>
      <el-table-column prop="titme" align="center" label="上课时间"></el-table-column>
      <el-table-column prop="xueqishijian" align="center" label="学期时间"></el-table-column>
      <el-table-column prop="xueqishuoming" align="center" label="学期说明"></el-table-column>
      <el-table-column prop="beizhu" align="center" label="备注"></el-table-column>
      <el-table-column align="center" label="操作" width="250">
        <template>
          <el-button size="mini" type="primary" class="btnmgb">查看</el-button>
          <el-button size="mini" type="success" class="btnmgb">编辑</el-button>
          <el-button size="mini" type="danger" class="btnmgb">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
  export default {
    name: "chengjichaxun",
    data() {
      return {
        tableData: [{
          chuangjianren: '王老师',
          date: "2016-05-02",
          look: "未查看",
          name: "大二上学期",
          address: "整学期",
          titme: "2021-09-23-2022-01-30",
          xueqishijian: "2022",
          xueqishuoming: "大二课程",
          beizhu: '好好学习',
        }, ],
      };
    },
  };
</script>

<style scoped>
  .assemble {
    margin-top: 40px;
  }
</style>
