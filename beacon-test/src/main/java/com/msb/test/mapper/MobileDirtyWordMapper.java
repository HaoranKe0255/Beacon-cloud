package com.msb.test.mapper;

import com.msb.test.entity.MobileArea;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MobileDirtyWordMapper {

    @Select("select dirtyword from mobile_dirtyword")
    List<String> findDirtyWord();
}
