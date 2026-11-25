package com.drivingschool.controller;

import com.drivingschool.common.PageResult;
import com.drivingschool.common.Result;
import com.drivingschool.entity.Notice;
import com.drivingschool.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notice")
public class NoticeController {
    @Autowired
    private NoticeService noticeService;

    @GetMapping("/list")
    public Result<List<Notice>> getAllNotices() {
        List<Notice> list = noticeService.getAllNotices();
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Notice>> getNoticePage(@RequestParam(defaultValue = "1") Integer pageNum,
                                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Notice> pageResult = noticeService.getNoticePage(pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{noticeId}")
    public Result<Notice> getNoticeById(@PathVariable Integer noticeId) {
        Notice notice = noticeService.getNoticeById(noticeId);
        return Result.success(notice);
    }

    @PostMapping("/add")
    public Result<String> addNotice(@RequestBody Notice notice) {
        noticeService.addNotice(notice);
        return Result.success("发布成功", null);
    }

    @PutMapping("/update")
    public Result<String> updateNotice(@RequestBody Notice notice) {
        noticeService.updateNotice(notice);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{noticeId}")
    public Result<String> deleteNotice(@PathVariable Integer noticeId) {
        noticeService.deleteNotice(noticeId);
        return Result.success("删除成功", null);
    }
}






