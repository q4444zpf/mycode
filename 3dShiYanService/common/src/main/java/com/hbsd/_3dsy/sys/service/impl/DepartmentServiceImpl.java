package com.hbsd._3dsy.sys.service.impl;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.Department;
import com.hbsd._3dsy.sys.mapper.DepartmentMapper;
import com.hbsd._3dsy.sys.service.DepartmentService;

import com.hbsd._3dsy.sys.vo.DepartmentTreeVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 部门接口实现
 *
 * @author Exrick
 */
@Slf4j
@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {

    @Resource
    private DepartmentMapper departmentMapper;


    @Autowired
    private SecurityUtil securityUtil;

    @Autowired
    private DepartmentService departmentService;


    @Override
    public IPage<Department> findPage(SearchVo searchVo, Pageable pageable) {

        // 1. 分页器对象 ----------
        IPage<Department> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<Department>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());
        //条件构造器对象
        QueryWrapper<Department> queryWrapper = new QueryWrapper<Department>();

        // 2. 条件-----------------
        if (StrUtil.isNotBlank(searchVo.getTitle())) {
            queryWrapper.likeRight("t.title", searchVo.getTitle());
        }

        if (StrUtil.isNotBlank(searchVo.getType())) {
            queryWrapper.eq("t.department_type", searchVo.getType());
        }

        if (StrUtil.isNotBlank(searchVo.getStartDate()) && StrUtil.isNotBlank(searchVo.getEndDate())) {
            Date start = DateUtil.parse(searchVo.getStartDate());
            Date end = DateUtil.parse(searchVo.getEndDate());
            queryWrapper.between("t.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.getStartDate())) {
            Date start = DateUtil.parse(searchVo.getStartDate());
            queryWrapper.gt("t.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.getEndDate())) {
            Date end = DateUtil.parse(searchVo.getEndDate());
            queryWrapper.lt("t.create_time", end);
        }

        // 排序
        queryWrapper.eq("t.deleted", 0);
        queryWrapper.orderByDesc("t.create_time");

        IPage<Department> athleteBOIPage = null;
        try {
            athleteBOIPage = departmentMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
            //            throw e;
        }
        return athleteBOIPage;
    }


    @Override
    public List<Department> findByParentIdOrderBySortOrder(String parentId, Boolean openDataFilter) {
        return departmentMapper.selectList(new QueryWrapper<Department>().eq("parent_id", parentId).orderByAsc("sort_order"));
    }

    @Override
    public List<Department> findByParentIdAndStatusOrderBySortOrder(String parentId, Integer status) {
        return departmentMapper.selectList(new QueryWrapper<Department>().eq("parent_id", parentId).eq("status", status).orderByAsc("sort_order"));
    }

    @Override
    public List<Department> findByTitleLikeOrderBySortOrder(String title, Boolean openDataFilter) {
        // 数据权限
        List<String> depIds = securityUtil.getDeparmentIds();
        if (depIds != null && depIds.size() > 0 && openDataFilter) {
            return departmentMapper.selectList(new QueryWrapper<Department>().like("title", title).in("id", depIds).orderByAsc("sort_order"));
        }
        return departmentMapper.selectList(new QueryWrapper<Department>().like("title", title).orderByAsc("sort_order"));
    }

    @Override
    public List<Department> findByDepartmentCodeLikeOrderBySortOrder(String departmentCode) {
        return departmentMapper.selectList(new QueryWrapper<Department>().like("department_code", departmentCode).orderByAsc("sort_order"));

        //        return departmentDao.findByDepartmentCodeLikeOrderBySortOrder(departmentCode);
    }

    @Override
    public List<Department> findByDepartmentCode(String departmentCode) {
        return departmentMapper.selectList(new QueryWrapper<Department>().eq("department_code", departmentCode).orderByAsc("sort_order"));

        //        return departmentDao.findByDepartmentCode(departmentCode);
    }

    /**
     * 查询当前code的下属code（仅一级）
     *
     * @param departmentCode
     * @return
     */
    @Override
    public List<Department> GetChildCodes(String departmentCode) {
        return departmentMapper.GetChildCodes(departmentCode);
    }


    /**
     * 反转数组
     *
     * @param array
     * @return
     */
    public static String[] reverseArray(String[] array) {
        String[] newArray = new String[array.length];
        for (int i = 0; i < newArray.length; i++) {
            newArray[i] = array[array.length - i - 1];
        }
        return newArray;
    }


    /**
     * 根据部门名称，精确查找部门信息
     *
     * @param title
     * @return
     */
    @Override
    public List<Department> GetByName(String title) {
        return departmentMapper.GetByName(title);
    }


    @Override
    public List<Department> GetList(String department_code) {
        return departmentMapper.GetList(department_code);
    }

    @Override
    public List<Department> GetByUser(String userid) {
        return departmentMapper.GetByUser(userid);
    }

    /**
     * 只查询部门
     *
     * @param code
     * @return
     */
    @Override
    public List<Department> GetDepartmentByCode(String code) {
        return departmentMapper.GetDepartmentByCode(code);
    }

    /**
     * 精确查找
     *
     * @param code
     * @return
     */
    @Override
    public Department GetByCode(String code) {
        return departmentMapper.GetByCode(code);
    }


    public String getFullTitle(String departmentCode) {
        return departmentMapper.GetDepartmentFullTitle(departmentCode);
    }

    @Override
    public String GetTitle(String code) {
        return departmentMapper.GetTitle(code);
    }

    @Override
    public List<Department> findByParentIdOrderWithParentBySortOrder(String parentId, Boolean openDataFilter) {
        List<Department> departments = new ArrayList<Department>() {
        };
        Department department = departmentMapper.selectById(parentId);
        departments.add(department);
        return departments;
    }

    @Override
    public String GetLevel2Title(String code) {
        return departmentMapper.GetLevel2TitleByCode(code);
    }

    @Override
    public List<Department> findByDepartmentCodeAndIdNot(String departmentCode, String id) {
        return departmentMapper.selectList(new QueryWrapper<Department>().eq("department_code", departmentCode).ne("id", id));
    }

    @Override
    public IPage<Department> SquadronAll(SearchVo searchVo, Pageable pageable) {
        //分页器对象
        IPage<Department> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<Department>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());
        //条件构造器对象
        QueryWrapper<Department> queryWrapper = new QueryWrapper<Department>();
        //部门搜素
        if (StrUtil.isNotBlank(searchVo.getDepartment())) {
            queryWrapper.likeRight("department_code", searchVo.getDepartment());
        }
        if ((searchVo.getStatus() != 0)) {
            queryWrapper.eq("department_type", searchVo.getStatus());
        }
        return departmentMapper.SquadronAll(page, queryWrapper);
    }

    @Override
    public List<Department> getLevel1DepartmentByParentCode(String departmentCode) {
        return departmentMapper.getLevel1DepartmentByParentCode(departmentCode);
    }


    @Override
    public List<Department> GetChildCodepaixu(String departmentCode) {
        return departmentMapper.GetChildCodepaixu(departmentCode);

    }


    @Override
    public List<Department> findByName(String title) {
        return departmentMapper.selectList(new QueryWrapper<Department>().eq("title", title));
    }

    @Override
    public List<DepartmentTreeVo> getDiJiShi() {

        return departmentMapper.getDiJiShi();
    }

    @Override
    public List<DepartmentTreeVo> getxianshi(String id) {
        return departmentMapper.getxianshi(id);
    }

    @Override
    public List<DepartmentTreeVo> getAllArea() {
        return departmentMapper.getAllArea();
    }


    // --------------------------------------------------------------
    @Override
    public List<DepartmentTreeVo> departmentTree() {
        return departmentTree("0");
    }

    @Override
    public List<DepartmentTreeVo> GetByCodeVo(String departmentCode, String parentId) {
        return departmentMapper.GetByCodeVo(departmentCode, parentId);
    }

    private List<DepartmentTreeVo> departmentTree(String parentId) {
        List<DepartmentTreeVo> list = new ArrayList<>();
        //获取所有顶级部门
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("parent_id", parentId);
        queryWrapper.orderByAsc("sort_order");
        List<Department> topList = departmentMapper.selectList(queryWrapper);
        topList.forEach(o -> {
            DepartmentTreeVo departmentTreeVo = new DepartmentTreeVo();
            departmentTreeVo.setCode(o.getDepartmentCode());
            departmentTreeVo.setTitle(o.getTitle());
            departmentTreeVo.setId(o.getId());
            departmentTreeVo.setChildren(departmentTree(o.getId()));
            list.add(departmentTreeVo);
        });
        return list;
    }
}

