package com.back.test.dao;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.back.test.modal.Media;

public interface MediaDao extends JpaRepository<Media, Long> {

    Optional<Media> findByName(String name);

    @Query("SELECT m FROM Media m WHERE m.mediaType='IMAGE'")
    Page<Media> findAllByMediaTypeImage(Pageable pageable);

    @Query("SELECT m FROM Media m WHERE m.mediaType='AUDIO'")
    Page<Media> findAllByMediaTypeAudio(Pageable pageable);

    @Query("SELECT m FROM Media m WHERE m.mediaType='VIDEO'")
    Page<Media> findAllByMediaTypeVideo(Pageable pageable);

}
