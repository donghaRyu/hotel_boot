package com.alan.cms.resource.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.resource.vo.ResourceVo;

/**
 * @author 김태경
 * @return ResourceVo 또는 ArrayList<ResourceVo> 또는 업데이트 성공 실패 결과 리턴
 * @version 1.0
 * @description ResourceMapper.xml 에서 구현해야 하는 인터페이스
 */
public interface ResourceDao {
	public abstract int selectResourceListCount(ResourceVo resourceVo) throws SQLException;
	public abstract ArrayList<ResourceVo> selectResourceList(ResourceVo resourceVo) throws SQLException;
	public abstract ResourceVo selectResource(ResourceVo resourceVo) throws SQLException;
	public abstract int updateResource(ResourceVo resourceVo) throws SQLException;
	public abstract int deleteResource(ResourceVo resourceVo) throws SQLException;
	public abstract int insertResource(ResourceVo resourceVo) throws SQLException;
	public abstract int insertResourceList(ArrayList<ResourceVo> resourceVoList) throws SQLException;
	public abstract ArrayList<ResourceVo> selectResourceByTypeCodeId(ResourceVo resourceVo) throws SQLException;
	public abstract ArrayList<ResourceVo> selectResourceByTypeCode(ResourceVo resourceVo) throws SQLException;
	public abstract ResourceVo selectResourceTypeByTypeCode(ResourceVo resourceVo) throws SQLException;
}
