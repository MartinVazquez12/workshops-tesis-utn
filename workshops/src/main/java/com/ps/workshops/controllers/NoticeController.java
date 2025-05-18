package com.ps.workshops.controllers;

import com.ps.workshops.dtos.NoticesDtos.GetNoticeDto;
import com.ps.workshops.dtos.NoticesDtos.PostNoticeDto;
import com.ps.workshops.services.WorkshopNoticeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notice")
@CrossOrigin
public class NoticeController {

    private final WorkshopNoticeService noticeService;

    public NoticeController(WorkshopNoticeService noticeService) {
        this.noticeService = noticeService;
    }


    @PostMapping("/post")
    public ResponseEntity<GetNoticeDto> postNotice(@RequestBody PostNoticeDto notice) {
        GetNoticeDto response = noticeService.createWorkshopNotice(notice);
        if(response == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }


    @GetMapping("/get")
    public ResponseEntity<List<GetNoticeDto>> getNotice(@RequestParam(required = false) Long id,
                                                        @RequestParam(required = false) Long workshopId) {
        List<GetNoticeDto> notices = noticeService.getWorkshopNoticesByWorkshopIdOrNoticeId(id, workshopId);
        if(notices == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(notices);
    }


    @PutMapping("/put")
    public ResponseEntity<String> putState(@RequestParam Long id, @RequestParam Boolean status){
        noticeService.UpdateStatus(id,status);
        return ResponseEntity.ok("Actualizado Correctamente");
    }

}
