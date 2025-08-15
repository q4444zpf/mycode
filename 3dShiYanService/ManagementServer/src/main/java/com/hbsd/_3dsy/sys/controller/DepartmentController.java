package com.hbsd._3dsy.sys.controller;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.Department;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.service.DepartmentService;
import com.hbsd._3dsy.sys.vo.DepartmentTreeVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@RestController
@RequestMapping("/sys/department")
@Api(tags = {"部门设置"})
public class DepartmentController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private SecurityUtil securityUtil;

    @Autowired
    private DepartmentService departmentService;

    // 列表查询
    @RequestMapping(value = "/getPage", method = RequestMethod.GET)
    @ApiOperation(value = "连表多条件分页查询")
    @LogRecord(name = "部门设置--查看分页", type = "")
    public ReturnData<IPage> getDepartmentPage(@ModelAttribute SearchVo searchVo,
                                               @ModelAttribute PageVo pageVo) {
        IPage<Department> ipage = departmentService.findPage(searchVo, PageUtil.initPage(pageVo));
        return new ReturnData<IPage>().ok(ipage);
    }

    // --根据id,获取信息
    @RequestMapping(value = "/get/{id}", method = RequestMethod.GET)
    @ApiOperation(value = "通过id获取")
    public ReturnData<Department> getDepartment(@PathVariable String id) {
        Department department = departmentService.getById(id);
        return new ReturnData<Department>().ok(department);
    }

    @RequestMapping(value = "/add", method = RequestMethod.POST)
    @ApiOperation(value = "添加")
    @LogRecord(name = "部门设置--添加", type = "")
    public ReturnData<Object> addDepartment(@ModelAttribute Department department) {
        try {
            // 判断添加不允许重复
            List<Department> departmentList = departmentService.findByName(department.getTitle());
            if (departmentList.size() == 0) {
                // 更新上级部门
                Department shangji_bumen = departmentService.getById(department.getParentId());
                if (shangji_bumen != null) {
                    shangji_bumen.setIsParent(true);
                    departmentService.updateById(shangji_bumen);
                }
                // 更新当前部门
                departmentService.save(department);
                return new ReturnData<Object>().ok("添加成功");
            } else {
                return new ReturnData<Object>().error(department.getTitle() + "已存在，不需要重复添加！");
            }
        } catch (Exception e) {
            return new ReturnData<Object>().error("添加失败");
        }
    }

    //选择区域
    @RequestMapping(value = "/getAllArea", method = RequestMethod.POST)
    @ApiOperation(value = "选择区域")
    @LogRecord(name = "部门设置--选择区域", type = "")
    public ReturnData<Object> getAllArea() {
        try {
            //取出所有事数据
            List<DepartmentTreeVo> departmentServiceAllArea = departmentService.getAllArea();
            //获取所有地级市
            List<DepartmentTreeVo> departmentTreeVos = departmentService.getDiJiShi();
            if (departmentTreeVos.size() > 0) {
                for (DepartmentTreeVo department : departmentTreeVos) {
                    //根据id获取下面子集
                    List<DepartmentTreeVo> departmentTreeVoList = departmentService.getxianshi(department.getId());
                    if (departmentTreeVoList.size() > 0) {
                        for (DepartmentTreeVo d : departmentTreeVoList) {
                            //创建一个新的合集
                            ArrayList<DepartmentTreeVo> vos = new ArrayList<>();
                            for (DepartmentTreeVo de : departmentServiceAllArea) {
                                //用取出来的所有的数据跟循环数据对比
                                if (d.getId().equals(de.getParentId())) {
                                    vos.add(de);
                                }
                            }
                            d.setChildren(vos);
                        }
                    }
                    department.setChildren(departmentTreeVoList);
                }
            }
            return new ReturnData<Object>().ok(departmentTreeVos);
        } catch (Exception e) {
            return new ReturnData<Object>().error("查找失败");
        }
    }

    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ApiOperation(value = "编辑")
    @LogRecord(name = "部门设置--编辑", type = "")
    public ReturnData<Object> editDepartment(@ModelAttribute Department department) {
        try {
            Department department1 = departmentService.getById(department.getId());
            if (!department1.getTitle().equals(department.getTitle())) {
                // 判断传入进来的名称是否已经被使用
                List<Department> departmentList = departmentService.findByName(department.getTitle());
                if (departmentList.size() > 0) {
                    return new ReturnData<Object>().error(department.getTitle() + "已经存在！");
                }
            }
            departmentService.updateById(department);
            return new ReturnData<Object>().ok("编辑成功");
        } catch (Exception e) {
            return new ReturnData<Object>().error("编辑失败");
        }
    }

    @RequestMapping(value = "/delByIds/{ids}", method = RequestMethod.DELETE)
    @ApiOperation(value = "批量通过id删除")
    @LogRecord(name = "部门设置--删除单个", type = "")
    public ReturnData<Object> delByIdsDepartment(@PathVariable String[] ids) {
        try {
            for (String id : ids) {
                // 查询上级部门
                Department shangji_bumen = departmentService.getById(id);
                // 查询与要删的部门，同属的所有部门，如果只有一个，说明当前为最后一个部门，上级菜单变更为非父菜单
                List<Department> dList = departmentService.findByParentIdOrderBySortOrder(shangji_bumen.getParentId(), true);
                if (dList.size() == 1) {
                    shangji_bumen.setIsParent(false);
                    departmentService.updateById(shangji_bumen);
                }
                // 删除当前部门
                departmentService.removeById(id);
            }
            return new ReturnData<Object>().ok("删除成功");
        } catch (Exception e) {
            return new ReturnData<Object>().error("删除失败");
        }
    }

    @RequestMapping(value = "/exist", method = RequestMethod.POST)
    @ApiOperation(value = "是否存在")
    @LogRecord(name = "部门设置--是否存在", type = "")
    public ReturnData<Object> existDepartment(@ModelAttribute Department department) {
        try {
            if (StrUtil.isNotBlank(department.getTitle())) {
                List<Department> list = departmentService.GetByName(department.getTitle());
                if (list.size() > 0) {
                    return new ReturnData<Object>().ok("1");
                }
            }
            return new ReturnData<Object>().ok("0");
        } catch (Exception e) {
            return new ReturnData<Object>().error("编辑失败");
        }
    }

    @RequestMapping(value = "/getlist", method = RequestMethod.POST)
    @ApiOperation(value = "查询部门列表")
    public ReturnData<Object> getListDepartment() {
        try {
            List<Department> list = departmentService.GetList(null);
            return new ReturnData<Object>().ok(list);
        } catch (Exception e) {
            return new ReturnData<Object>().error("查询失败");
        }
    }


    @RequestMapping(value = "/getlistSys", method = RequestMethod.POST)
    @ApiOperation(value = "通过department_code获取当前用户权限下所有部门")
    public ReturnData<Object> getListDepartmentSys(@ApiParam("部门编号") @RequestParam String department_code) {
        try {
            String department_code_new = department_code;
            if (!StrUtil.isNotBlank(department_code)) {
                department_code_new = "";
            }
            //取出当前用户相同的部门(省)
            List<DepartmentTreeVo> list = departmentService.GetByCodeVo(department_code_new, null);
            for (int i = 0; i < list.size(); i++) {
                // 判断下属部门(市)
                List<DepartmentTreeVo> departmentTreeVoList = departmentService.GetByCodeVo(null, list.get(i).getId());
                if (departmentTreeVoList.size() > 0) {
                    for (DepartmentTreeVo d : departmentTreeVoList) {

                        // 判断下属部门(县)
                        List<DepartmentTreeVo> departmentTreeVoList_2 = departmentService.GetByCodeVo(null, d.getId());
                        if (departmentTreeVoList_2.size() > 0) {
                            for (DepartmentTreeVo d2 : departmentTreeVoList_2) {

                                // 判断下属部门(乡)
                                List<DepartmentTreeVo> departmentTreeVoList_3 = departmentService.GetByCodeVo(null, d2.getId());
                                if (departmentTreeVoList_3.size() > 0) {
                                    for (DepartmentTreeVo d3 : departmentTreeVoList_3) {
                                        // 判断下属部门(站点)
                                        List<DepartmentTreeVo> departmentTreeVoList_4 = departmentService.GetByCodeVo(null, d3.getId());
                                        if (departmentTreeVoList_4.size() > 0) {
                                            d3.setChildren(departmentTreeVoList_4);
                                        }
                                    }
                                }
                                if (departmentTreeVoList_3.size() > 0) {
                                    d2.setChildren(departmentTreeVoList_3);
                                }
                            }
                        }
                        if (departmentTreeVoList_2.size() > 0) {
                            d.setChildren(departmentTreeVoList_2);
                        }
                    }
                }
                if (departmentTreeVoList.size() > 0) {
                    list.get(i).setChildren(departmentTreeVoList);
                }
            }
            return new ReturnData<Object>().ok(list);
        } catch (Exception e) {
            return new ReturnData<Object>().error("查询失败");
        }
    }


    @RequestMapping(value = "/getParentlist", method = RequestMethod.POST)
    @ApiOperation(value = "查询父级部门列表")
    public ReturnData<Object> getParentlist(@RequestParam String department_code) {
        try {
            User u = securityUtil.getCurrUser();
            String codes = u.getDepartmentCode();
            // 如果当前用户的code与传入的一样，则原样返回
            if (codes.equals(department_code)) {
                return new ReturnData<Object>().ok(department_code);
            }
            // 如果不一样，则说明传入的code有父级别项
            else {
                // 找到当前编号的部门
                List<DepartmentTreeVo> list = departmentService.GetByCodeVo(department_code, null);
                if (list.size() > 0) {
                    // 找到当前部门的父级别部门
                    Department parent_1 = departmentService.getById(list.get(0).getParentId());
                    // 判断父基本部门的code是否与当前用户code一样
                    if (!u.getDepartmentCode().equals(parent_1.getDepartmentCode())) {
                        // 找到当前部门的父级别部门
                        Department parent_2 = departmentService.getById(parent_1.getParentId());
                        if (!u.getDepartmentCode().equals(parent_2.getDepartmentCode())) {

                            // 找到当前部门的父级别部门
                            Department parent_3 = departmentService.getById(parent_2.getParentId());
                            if (!u.getDepartmentCode().equals(parent_3.getDepartmentCode())) {

                                // 找到当前部门的父级别部门
                                Department parent_4 = departmentService.getById(parent_3.getParentId());
                                if (!u.getDepartmentCode().equals(parent_4.getDepartmentCode())) {

                                    // 找到当前部门的父级别部门
                                    Department parent_5 = departmentService.getById(parent_4.getParentId());
                                    if (!u.getDepartmentCode().equals(parent_5.getDepartmentCode())) {
                                        // 应该到不了这里
                                    } else {
                                        // 一样，则到底了
                                        String depCode = parent_1.getDepartmentCode() + "," + parent_2.getDepartmentCode() + "," + parent_3.getDepartmentCode() + "," + parent_4.getDepartmentCode() + "," + parent_5.getDepartmentCode() + "," + department_code;
                                        return new ReturnData<Object>().ok(depCode);
                                    }

                                } else {
                                    // 一样，则到底了
                                    String depCode = parent_1.getDepartmentCode() + "," + parent_2.getDepartmentCode() + "," + parent_3.getDepartmentCode() + "," + parent_4.getDepartmentCode() + "," + department_code;
                                    return new ReturnData<Object>().ok(depCode);
                                }

                            } else {
                                // 一样，则到底了
                                String depCode = parent_1.getDepartmentCode() + "," + parent_2.getDepartmentCode() + "," + parent_3.getDepartmentCode() + "," + department_code;
                                return new ReturnData<Object>().ok(depCode);
                            }

                        } else {
                            // 一样，则到底了
                            String depCode = parent_1.getDepartmentCode() + "," + parent_2.getDepartmentCode() + "," + department_code;
                            return new ReturnData<Object>().ok(depCode);
                        }
                    } else {
                        // 一样，则到底了
                        String depCode = parent_1.getDepartmentCode() + "," + department_code;
                        return new ReturnData<Object>().ok(depCode);
                    }
                }
                return new ReturnData<Object>().ok(department_code);
            }
        } catch (Exception e) {
            return new ReturnData<Object>().error("查询失败");
        }
    }

    // -----------------------------------------------------------------------------------------------------------

    @RequestMapping(value = "/getDepartmentTree", method = RequestMethod.GET)
    @ApiOperation(value = "单位目录树")
    public ReturnData<List<DepartmentTreeVo>> getDepartmentTree() {
        List<DepartmentTreeVo> list = departmentService.departmentTree();
        return new ReturnData<List<DepartmentTreeVo>>().ok(list);
    }


    @RequestMapping(value = "/initDepartmentById/{parentId}", method = RequestMethod.GET)
    @ApiOperation(value = "通过parentId获取")
    public ReturnData<List<Department>> initDepartmentById(@PathVariable String parentId,
                                                           @ApiParam("是否开始数据权限过滤") @RequestParam(required = false, defaultValue = "true") Boolean openDataFilter) {
        List<Department> list = new ArrayList<>();
        list = departmentService.findByParentIdOrderWithParentBySortOrder(parentId, openDataFilter);
        list = setInfo(list);
        return new ReturnData<List<Department>>().ok(list);
    }

    @RequestMapping(value = "/getByParentId/{parentId}", method = RequestMethod.GET)
    @ApiOperation(value = "通过parentId获取")
    public ReturnData<List<Department>> getByParentId(@PathVariable String parentId,
                                                      @ApiParam("是否开始数据权限过滤") @RequestParam(required = false, defaultValue = "true") Boolean openDataFilter) {
        List<Department> list = new ArrayList<>();
        User u = securityUtil.getCurrUser();
        list = departmentService.findByParentIdOrderBySortOrder(parentId, openDataFilter);
        list = setInfo(list);
        return new ReturnData<List<Department>>().ok(list);
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    @ApiOperation(value = "部门名模糊搜索")
    public ReturnData<List<Department>> searchByTitle(@RequestParam String title,
                                                      @ApiParam("是否开始数据权限过滤") @RequestParam(required = false, defaultValue = "true") Boolean openDataFilter) {
        List<Department> list = departmentService.findByTitleLikeOrderBySortOrder("%" + title + "%", openDataFilter);
        list = setInfo(list);
        return new ReturnData<List<Department>>().ok(list);
    }

    public List<Department> setInfo(List<Department> list) {
        // lambda表达式
        list.forEach(item -> {
            if (!CommonConstant.PARENT_ID.equals(item.getParentId())) {
                Department parent = departmentService.getById(item.getParentId());
                item.setParentTitle(parent.getTitle());
                item.setParentCode(parent.getDepartmentCode());
            } else {
                item.setParentTitle("一级部门");
                item.setParentCode("");
            }
        });
        return list;
    }

}
