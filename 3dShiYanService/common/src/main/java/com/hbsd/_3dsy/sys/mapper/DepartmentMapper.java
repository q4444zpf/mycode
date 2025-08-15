package com.hbsd._3dsy.sys.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.sys.entity.Department;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbsd._3dsy.sys.vo.DepartmentTreeVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 部门 Mapper 接口
 * </p>
 *
 * @author q4444zpf
 * @since 2019-09-15
 */
public interface DepartmentMapper extends BaseMapper<Department> {

    /*
     * 翻页*/
    IPage<Department> findPage(IPage<Department> page,
                               @Param("ew") QueryWrapper<Department> queryWrapper)
            throws Exception;

    /**
     * 查询当前code的下属code
     *
     * @param departmentCode
     * @return
     */
    List<Department> GetChildCodes(@Param("departmentCode") String departmentCode);

    String GetLevel2TitleByCode(String code);

    /**
     * 根据部门名称，精确查找部门信息
     *
     * @param title
     * @return
     */
    List<Department> GetByName(@Param("title") String title);

    /**
     * 获取所有部门
     *
     * @return
     */
    List<Department> GetList(@Param("department_code") String department_code);

    /**
     * 根据用户权限，查询部门列表
     *
     * @param userid
     * @return
     */
    List<Department> GetByUser(@Param("userid") String userid);

    /**
     * 根据code，查询部门列表(只查询中队及以上)
     *
     * @param code
     * @return
     */
    List<Department> GetDepartmentByCode(@Param("code") String code);


    /**
     * 根据code精确查找
     *
     * @param code
     * @return
     */
    Department GetByCode(@Param("code") String code);

    List<DepartmentTreeVo> GetByCodeVo(@Param("departmentCode") String departmentCode, @Param("parentId") String parentId);


    String GetDepartmentFullTitle(@Param("departmentCode") String departmentCode);

    String GetTitle(@Param("code") String code);

    IPage<Department> SquadronAll(IPage<Department> page, @Param("ew") QueryWrapper<Department> queryWrapper);

    List<Department> getLevel1DepartmentByParentCode(String departmentCode);


    List<Department> GetChildCodepaixu(@Param("departmentCode") String departmentCode);

    List<DepartmentTreeVo> getDiJiShi();


    List<DepartmentTreeVo> getxianshi(@Param("id") String id);

    List<DepartmentTreeVo> getAllArea();


}
