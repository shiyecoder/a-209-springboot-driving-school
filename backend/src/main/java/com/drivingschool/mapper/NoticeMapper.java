package com.drivingschool.mapper;

import com.drivingschool.entity.Notice;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface NoticeMapper {
    Notice selectById(Integer noticeId);
    List<Notice> selectAll();
    List<Notice> selectPage(@Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    int count();
    int insert(Notice notice);
    int update(Notice notice);
    int delete(Integer noticeId);
}






