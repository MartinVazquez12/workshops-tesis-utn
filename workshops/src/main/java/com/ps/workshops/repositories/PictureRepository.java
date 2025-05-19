package com.ps.workshops.repositories;

import com.ps.workshops.entities.Picture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PictureRepository extends JpaRepository<Picture, Long> {
    List<Picture> findByWorkshop_Id(Long workshopId);
    List<Picture> findByNotice_Id(Long noticeId);
}
