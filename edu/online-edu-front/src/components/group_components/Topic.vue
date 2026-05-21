<template>
  <div class="container">
    <div style="margin: 20px; border: 1px solid #ccc; background-color: white">
      <div class="userbox">
        <div style="display: inline-block">
          <el-avatar icon="el-icon-user-solid"></el-avatar>
        </div>
        <div class="info" style="display: inline-block">
          <div style="margin-top: 10px">{{ name }}</div>
          <div>{{ date }}来自Turing工作室</div>
          <div>{{ title }}</div>
        </div>
      </div>
      <div style="width: 400px; margin: 20px">
        <el-collapse>
          <el-collapse-item title="查看全部" style="border: ">
            <div>{{ description }}</div>
          </el-collapse-item>
        </el-collapse>
      </div>

      <div class="picturebox">
        <img :src="imgSrc" alt="" style="width: 400px; height: 300px; margin: 20px" />
      </div>
      <div>
        <el-tabs style="margin: 20px" @tab-click="hiddeTab">
          <el-tab-pane :label="likenum" name="first"></el-tab-pane>
          <el-tab-pane :label="commentnum" name="second">
            <el-input type="textarea" :rows="2" placeholder="请输入评论的内容" v-if="hidde" v-model="textarea"> </el-input>
            <div style="margin: 12px; text-align: right"><el-button type="primary" size="small" v-if="hidde" @click="realseComment">发表评论</el-button></div>
            <div v-if="hidde">
              <CommentCard v-for="comment in this.comments" :key="comment.commentId" :username="comment.username" :comment="comment.comment" :commentlikes="comment.likeCount"></CommentCard>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
      <div class="messagebox"></div>
    </div>
  </div>
</template>

<script>
import CommentCard from './CommentCard.vue'

import groupApi from '../../api/group/group.js'
export default {
  data() {
    return {
      likenum: '',
      commentnum: '',
      textarea: '',
      hidde: true,
      count: 0
    }
  },
  methods: {
    realseComment() {
      const message = {
        forumId: this.topicId,
        comment: this.textarea
      }
      groupApi.addComment(message)
      this.$message({
        showClose: true,
        message: '发送话题成功',
        type: 'success'
      })
      this.textarea = ''
      this.$emit('signStatusVerdict', true)
    },
    hiddeTab(tab, event) {
      if (tab.name === 'second') {
        if (this.count > 0) {
          this.hidde = !this.hidde
        }
        this.count = this.count + 1
      } else {
        if (this.count > 0) {
          this.hidde = false
        }
      }
    }
  },

  computed: {},
  watch: {},
  components: {
    CommentCard
  },
  props: {
    likecount: {
      type: Number,
      default: 0
    },
    name: {
      type: String,
      default: '廖莹子'
    },
    date: {
      type: String,
      default: '2022-3-23 11:47:42'
    },
    title: {
      type: String,
      default: '【雏英百人计划 成长·梦开始的地方】'
    },
    description: {
      type: String,
      default: ''
    },
    comments: {
      type: Array,
      default: []
    },
    topicId: {
      type: String,
      default: ''
    },
    imgSrc: {
      type: String,
      default: ''
    }
  },
  created() {
    this.likenum = '点赞 （' + this.likecount + '）'
    this.commentnum = '评论 （' + this.comments.length + '）'
  },
  mounted() {}
}
</script>

<style lang="less" scoped>
.container {
}
.el-avatar {
  margin: 10px;
}
/deep/ .el-collapse-item__header {
  border: 0px;
  color: #409eff;
}
/deep/ .el-collapse-item__content {
  color: #000;
}
/deep/ .el-tabs--border-card > .el-tabs__content {
  padding: 0px;
}
</style>