<template>
  <div
    :class="{ fullscreen: fullscreen }"
    class="tinymce-container"
    :style="{ width: containerWidth }"
  >
    <Editor
      :id="tinymceId"
      :key="tinymceId"
      v-model="value"
      :init="tinymceInit"
      @input="$emit('input', value)"
    ></Editor>
  </div>
</template>

<script>
import plugins from "./plugins";
import toolbar from "./toolbar";
import load from "./dynamicLoadScript";
import tinymce from "tinymce/tinymce";
import "tinymce/themes/silver/theme";
import Editor from "@tinymce/tinymce-vue";
import "tinymce/icons/default/icons.min.js";
import "tinymce/plugins/textcolor";
import "tinymce/plugins/advlist";
import "tinymce/plugins/table";
import "tinymce/plugins/lists";
import "tinymce/plugins/paste";
import "tinymce/plugins/preview";
import "tinymce/plugins/fullscreen";
import "tinymce/plugins/imagetools";
import "tinymce/plugins/image";
import "tinymce/plugins/code";
import { fileUrl,miniUrl, uploadFilebase64 } from "@/api/sys/index";

export default {
  name: "Tinymce",
  components: { Editor },
  props: {
    tinymceId: {
      type: String,
      default: function () {
        return (
          "vue-tinymce-" +
          +new Date() +
          ((Math.random() * 1000).toFixed(0) + "")
        );
      },
    },
    value: {
      type: String,
      default: "",
    },
    toolbar: {
      type: Array,
      required: false,
      default() {
        return [];
      },
    },
    menubar: {
      type: String,
      default: "file edit insert view format table",
    },
    height: {
      type: [Number, String],
      required: false,
      default: 360,
    },
    width: {
      type: [Number, String],
      required: false,
      default: "auto",
    },
  },
  data() {
    return {
      tinymceInit: {
        skin_url: "/tinymce/skins/ui/oxide",
        language_url: "/tinymce/langs/zh_CN.js",
        language: "zh_CN",
        height: this.height,
        browser_spellcheck: true, // 拼写检查
        branding: false, // 去水印
        // elementpath: false,  //禁用编辑器底部的状态栏
        statusbar: false, // 隐藏编辑器底部的状态栏
        paste_data_images: true, // 允许粘贴图像
        menubar: true, // 隐藏最上方menu
        plugins:
          "print preview fullpage powerpaste casechange importcss tinydrive searchreplace autolink autosave save directionality code visualblocks visualchars fullscreen image link media mediaembed template codesample table charmap hr pagebreak nonbreaking anchor toc insertdatetime advlist lists checklist wordcount tinymcespellchecker a11ychecker imagetools textpattern noneditable help formatpainter permanentpen pageembed charmap tinycomments mentions quickbars linkchecker emoticons",
        toolbar:
          "undo redo | bold italic underline strikethrough | fontselect fontsizeselect formatselect | alignleft aligncenter alignright alignjustify | outdent indent |  numlist bullist checklist | forecolor backcolor casechange permanentpen formatpainter removeformat | pagebreak | charmap emoticons | fullscreen  preview save print | insertfile image media pageembed template link anchor codesample | a11ycheck ltr rtl | showcomments addcomment | advcode", // 如需ajax上传可参考https://www.tiny.cloud/docs/configure/file-image-upload/#images_upload_handler
        imagetools_cors_hosts: ["picsum.photos"],
        content_style:
          "img {max-width:500px;height:auto;vertical-align:top}",
        // 1. 选择上传
        images_upload_handler(blobInfo, success, failure, progress) {
          //   console.log('执行上传')
          progress(0);
          var param = {
            base64: blobInfo.base64(),
            bucketName: "abc",
          };
          uploadFilebase64(param)
            .then((response) => {
              //   console.log('文件上成功111：' + JSON.stringify(response))
              var url = miniUrl + response.data;
              // console.log('url:' + url)
              success(url);
              // const img = 'data:image/jpeg;base64,' + blobInfo.base64()
              // success(img)
              progress(100);
            })
            .catch((err) => {
              failure("出现未知问题，刷新页面，或者联系程序员");
              console.log(err);
            });
        },
        // 2. 粘贴到文本框内上传(因为目前刷新三次，所以没有进行实现)
        images_dataimg_filter(img) {
          //   console.log('整合七牛上传:', img)
          //   setTimeout(() => {
          //     const $image = $(img)
          //     $image.removeAttr('width')
          //     $image.removeAttr('height')
          //     if ($image[0].height && $image[0].width) {
          //       $image.attr('data-wscntype', 'image')
          //       $image.attr('data-wscnh', $image[0].height)
          //       $image.attr('data-wscnw', $image[0].width)
          //       $image.addClass('wscnph')
          //     }
          //   }, 0)
          return img;
        },
        // 3. 普通上传
        file_picker_callback: function (callback, value, meta) {
          //   console.log('提交：', value)
          if (value) {
            /* Provide file and text for the link dialog */
            if (meta.filetype === "file") {
              callback("https://www.google.com/logos/google.jpg", {
                text: "My text",
              });
            }

            /* Provide image and alt text for the image dialog */
            // 手动提交图片
            if (meta.filetype === "image") {
              var param = {
                base64: value,
                bucketName: "abc",
              };
              uploadFilebase64(param)
                .then((response) => {
                  var url = miniUrl + response.data;
                  callback(url, {
                    alt: "My alt text",
                  });
                })
                .catch((err) => {
                  failure("出现未知问题，刷新页面，或者联系程序员");
                  console.log(err);
                });
            }

            /* Provide alternative source and posted for the media dialog */
            if (meta.filetype === "media") {
              callback("movie.mp4", {
                source2: "alt.ogg",
                poster: "https://www.google.com/logos/google.jpg",
              });
            }
          } else {
            callback("", {
              alt: "请先选择您要上传的文件",
            });
          }
          console.log(callback);
        },
      },
      fullscreen: "",
      fileUrl: fileUrl,
    };
  },
  computed: {
    containerWidth() {
      const width = this.width;
      if (/^[\d]+(\.[\d]+)?$/.test(width)) {
        // matches `100`, `'100'`
        return `${width}px`;
      }
      return width;
    },
  },
  watch: {
    value(val) {
      if (!this.hasChange && this.hasInit) {
        this.$nextTick(() =>
          window.tinymce.get(this.tinymceId).setContent(val || "")
        );
      }
    },
  },
  mounted() {
    tinymce.remove(`#${tinymceId}`);
    this.init();
  },
  activated() {
    if (window.tinymce) {
      this.initTinymce();
    }
  },
  deactivated() {
    this.destroyTinymce();
  },
  destroyed() {
    this.destroyTinymce();
  },
  methods: {
    init() {
      // dynamic load tinymce from cdn
      load(tinymce, (err) => {
        if (err) {
          this.$message.error(err.message);
          return;
        }
        this.initTinymce();
      });
    },
    initTinymce() {
      const _this = this;
      window.tinymce.init({
        selector: `#${this.tinymceId}`,
        // language: this.languageTypeList['zh'],
        language: "zh_CN",
        height: this.height,
        body_class: "panel-body ",
        object_resizing: false,
        toolbar: this.toolbar.length > 0 ? this.toolbar : toolbar,
        menubar: this.menubar,
        plugins: plugins,
        end_container_on_empty_block: true,
        powerpaste_word_import: "clean",
        code_dialog_height: 450,
        code_dialog_width: 1000,
        advlist_bullet_styles: "square",
        advlist_number_styles: "default",
        imagetools_cors_hosts: ["www.tinymce.com", "codepen.io"],
        default_link_target: "_blank",
        link_title: false,
        nonbreaking_force_tab: true, // inserting nonbreaking space &nbsp; need Nonbreaking Space Plugin
        init_instance_callback: (editor) => {
          if (_this.value) {
            editor.setContent(_this.value);
          }
          _this.hasInit = true;
          editor.on("NodeChange Change KeyUp SetContent", () => {
            this.hasChange = true;
            this.$emit("input", editor.getContent());
          });
        },
        setup(editor) {
          editor.on("FullscreenStateChanged", (e) => {
            _this.fullscreen = e.state;
          });
        },
      });
    },
    destroyTinymce() {
      const tinymce = window.tinymce.get(this.tinymceId);
      if (this.fullscreen) {
        tinymce.execCommand("mceFullScreen");
      }

      if (tinymce) {
        tinymce.destroy();
      }
    },
    setContent(value) {
      window.tinymce.get(this.tinymceId).setContent(value);
    },
    getContent() {
      window.tinymce.get(this.tinymceId).getContent();
    },
    imageSuccessCBK(arr) {
      const _this = this;
      arr.forEach((v) => {
        window.tinymce
          .get(_this.tinymceId)
          .insertContent(`<img class="wscnph" src="${v.url}" >`);
      });
    },
  },
};
</script>

<style scoped>
.tinymce-container {
  position: relative;
  line-height: normal;
}
.tinymce-container >>> .mce-fullscreen {
  z-index: 10000;
}
.tinymce-textarea {
  visibility: hidden;
  z-index: -1;
}
.editor-custom-btn-container {
  position: absolute;
  right: 4px;
  top: 4px;
  /*z-index: 2005;*/
}
.fullscreen .editor-custom-btn-container {
  z-index: 10000;
  position: fixed;
}
.editor-upload-btn {
  display: inline-block;
}
</style>
