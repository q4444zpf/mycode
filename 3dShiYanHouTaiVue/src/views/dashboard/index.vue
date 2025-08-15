<template>
  <div>
    111111物业看板页面
  </div>
</template>

<script>
import 'echarts-gl'
import { mapGetters } from 'vuex'
import { fileUrl } from '@/api/sys/index'
import { parseDate } from '@/utils'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import echarts from 'echarts'

export default {
  // name: "Dashboard",
  components: { Pagination },
  computed: {
    ...mapGetters([
      'id',
      'departmentCode',
      'department',
      'departmentLevel',
      'departmentType',
      'token'
    ])
  },
  data() {
    return {
      tableKey: 0,
      list: null,
      total: 0,
      listLoading: true,
      listQuery: {
        pageNumber: 1,
        pageSize: 20,
        department: '',
        startDate: '',
        endDate: '',
        title: ''
      }
    }
  },
  mounted() {},
  beforeDestroy() {},
  created() {},
  methods: {
    indexMethod(index) {
      var pagestart =
        (this.listQueryPerson.pageNumber - 1) * this.listQueryPerson.pageSize
      var pageindex = index + 1 + pagestart
      return pageindex
    }
  }
}
</script>
<style lang="scss" scoped>
</style>
