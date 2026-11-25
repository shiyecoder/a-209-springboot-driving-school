package com.drivingschool.service.impl;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Notice;
import com.drivingschool.mapper.NoticeMapper;
import com.drivingschool.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {
    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public List<Notice> getAllNotices() {
        return noticeMapper.selectAll();
    }

    @Override
    public PageResult<Notice> getNoticePage(Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<Notice> records = noticeMapper.selectPage(offset, pageSize);
        Long total = (long) noticeMapper.count();
        return new PageResult<>(total, records);
    }

    @Override
    public Notice getNoticeById(Integer noticeId) {
        return noticeMapper.selectById(noticeId);
    }

    @Override
    public int addNotice(Notice notice) {
        notice.setStatus("已发布");
        return noticeMapper.insert(notice);
    }

    @Override
    public int updateNotice(Notice notice) {
        return noticeMapper.update(notice);
    }

    @Override
    public int deleteNotice(Integer noticeId) {
        return noticeMapper.delete(noticeId);
    }
}






