<template>
  <div class="station-container">
    <div class="toolbar">
      <el-button type="primary" @click="handleAdd">
        新增充电站
      </el-button>
      <el-input
        v-model="search"
        placeholder="请输入充电站名称"
        style="width: 200px; margin-left: 10px">
      </el-input>
    </div>

    <el-table :data="stationList" border style="margin-top: 20px">
      <el-table-column prop="stationName" label="充电站名称"></el-table-column>
      <el-table-column prop="address" label="地址"></el-table-column>
      <el-table-column prop="parkingCount" label="停车位数量"></el-table-column>
      <el-table-column prop="fastCount" label="快充数量"></el-table-column>
      <el-table-column prop="slowCount" label="慢充数量"></el-table-column>
      <el-table-column prop="status" label="状态">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
            {{ scope.row.status === 1 ? '运营中' : '已关闭' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button type="link" @click="handleEdit(scope.row)">编辑</el-button>
          <el-button type="link" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      :current-page="page"
      :page-sizes="[10, 20, 50]"
      :page-size="size"
      layout="total, sizes, prev, pager, next"
      :total="total">
    </el-pagination>

    <el-dialog 
      :title="dialogTitle" 
      v-model="dialogVisible"
      width="500px">
      <el-form 
        :model="stationForm" 
        :rules="rules" 
        ref="stationForm" 
        label-width="100px">
        <el-form-item label="充电站名称" prop="stationName">
          <el-input v-model="stationForm.stationName"></el-input>
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="stationForm.address"></el-input>
        </el-form-item>
        <el-form-item label="停车位数量" prop="parkingCount">
          <el-input-number v-model="stationForm.parkingCount" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="快充数量" prop="fastCount">
          <el-input-number v-model="stationForm.fastCount" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="慢充数量" prop="slowCount">
          <el-input-number v-model="stationForm.slowCount" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-switch
            v-model="stationForm.status"
            :active-value="1"
            :inactive-value="0">
          </el-switch>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { getStationList, addStation, updateStation, deleteStation } from '@/api/station'

export default {
  name: 'StationList',
  data() {
    return {
      search: '',
      stationList: [],
      page: 1,
      size: 10,
      total: 0,
      loading: false,
      dialogVisible: false,
      dialogTitle: '',
      stationForm: {
        id: null,
        stationName: '',
        address: '',
        parkingCount: 0,
        fastCount: 0,
        slowCount: 0,
        status: 1
      },
      rules: {
        stationName: [{ required: true, message: '请输入充电站名称', trigger: 'blur' }],
        address: [{ required: true, message: '请输入地址', trigger: 'blur' }],
        parkingCount: [{ required: true, message: '请输入停车位数量', trigger: 'blur' }],
        fastCount: [{ required: true, message: '请输入快充数量', trigger: 'blur' }],
        slowCount: [{ required: true, message: '请输入慢充数量', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getStationList()
  },
  methods: {
    getStationList() {
      this.loading = true
      getStationList({
        page: this.page,
        size: this.size,
        name: this.search
      })
        .then(data => {
          this.stationList = data.data // 根据接口返回的数据结构调整
          this.total = data.total
        })
        .catch(() => {
          this.$message.error('获取充电站列表失败')
        })
        .finally(() => {
          this.loading = false
        })
    },
    handleAdd() {
      this.dialogTitle = '新增充电站'
      this.stationForm = {
        id: null,
        stationName: '',
        address: '',
        parkingCount: 0,
        fastCount: 0,
        slowCount: 0,
        status: 1
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑充电站'
      this.stationForm = { ...row }
      this.dialogVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该充电站?', '提示', {
        type: 'warning'
      }).then(() => {
        deleteStation(row.id)
          .then(() => {
            this.$message.success('删除成功')
            this.getStationList()
          })
          .catch(() => {
            this.$message.error('删除失败')
          })
      })
    },
    handleSubmit() {
      this.$refs.stationForm.validate(valid => {
        if (valid) {
          const action = this.stationForm.id ? updateStation : addStation
          const message = this.stationForm.id ? '编辑' : '新增'
          
          action(this.stationForm)
            .then(() => {
              this.$message.success(`${message}成功`)
              this.dialogVisible = false
              this.getStationList()
            })
            .catch(() => {
              this.$message.error(`${message}失败`)
            })
        }
      })
    },
    handleSizeChange(val) {
      this.size = val
      this.getStationList()
    },
    handleCurrentChange(val) {
      this.page = val
      this.getStationList()
    }
  }
}
</script>

<style scoped>
.station-container {
  padding: 20px;
}
.toolbar {
  display: flex;
  align-items: center;
}
</style> 