package com.hbsd._3dsy.sys.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.Department;
import com.hbsd._3dsy.sys.vo.DepartmentTreeVo;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 部门接口
 *
 * @author Exrick
 */
public interface DepartmentService extends IService<Department> {

    IPage<Department> findPage(SearchVo searchVo, Pageable pageable);

    /**
     * 通过父id获取 升序
     *
     * @param parentId
     * @param openDataFilter 是否开启数据权限
     * @return
     */
    List<Department> findByParentIdOrderBySortOrder(String parentId, Boolean openDataFilter);

    /**
     * 通过父id和状态获取
     *
     * @param parentId
     * @param status
     * @return
     */
    List<Department> findByParentIdAndStatusOrderBySortOrder(String parentId, Integer status);

    /**
     * 部门名模糊搜索 升序
     *
     * @param title
     * @param openDataFilter 是否开启数据权限
     * @return
     */
    List<Department> findByTitleLikeOrderBySortOrder(String title, Boolean openDataFilter);

    /**
     * 部门编号模糊搜索 升序
     *
     * @param departmentCode
     * @return
     */
    List<Department> findByDepartmentCodeLikeOrderBySortOrder(String departmentCode);



    /**
     * 精确查询code对应的实体
     *
     * @param departmentCode
     * @return
     */
    List<Department> findByDepartmentCode(String departmentCode);

    /**
     * 查询当前code的下属code
     *
     * @param departmentCode
     * @return
     */
    List<Department> GetChildCodes(String departmentCode);



    /**
     * 根据部门名称，精确查找部门信息
     *
     * @param title
     * @return
     */
    List<Department> GetByName(String title);

    List<Department> GetList(String department_code);

    List<Department> GetByUser(String userid);

    /**
     * 根据code，查询部门列表（只查询部门，不要班排）
     *
     * @param code
     * @return
     */
    List<Department> GetDepartmentByCode(String code);

    /**
     * 精确查找
     *
     * @param code
     * @return
     */
    Department GetByCode(String code);



    String getFullTitle(String departmentCode);

    String GetTitle(String code);

    List<Department> findByParentIdOrderWithParentBySortOrder(String parentId, Boolean openDataFilter);

    String GetLevel2Title(String code);

    List<Department> findByDepartmentCodeAndIdNot(String departmentCode, String id);

    IPage<Department> SquadronAll(SearchVo searchVo, Pageable pageable);

    List<Department> getLevel1DepartmentByParentCode(String departmentCode);




    List<Department> GetChildCodepaixu(String departmentCode);

    List<Department> findByName(String title);

    List<DepartmentTreeVo> getDiJiShi();

    List<DepartmentTreeVo> getxianshi(String id);

    List<DepartmentTreeVo> getAllArea();

    // -----------------------------------------------------------------------------
    List<DepartmentTreeVo> departmentTree();

    List<DepartmentTreeVo> GetByCodeVo(String departmentCode,String parentId);
}
