package com.drivingschool.service;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Notice;
import java.util.List;

public interface NoticeService {
    List<Notice> getAllNotices();
    PageResult<Notice> getNoticePage(Integer pageNum, Integer pageSize);
    Notice getNoticeById(Integer noticeId);
    int addNotice(Notice notice);
    int updateNotice(Notice notice);
    int deleteNotice(Integer noticeId);
}






