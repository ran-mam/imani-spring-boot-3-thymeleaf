package com.back.test.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.back.test.modal.PostType;

@Repository
public interface PostTypeDao extends JpaRepository<PostType, Long> {

    List<PostType> findAllByAcceuilTrue();

    Page<PostType> findAllByAcceuilTrue(Pageable pageable);

    @Query("SELECT p FROM PostType p "
            + "WHERE p.id NOT IN(SELECT postType.id FROM Menu)")
    Page<PostType> findAllByNonAcceuiAndNonSelectedPaginate(Pageable pageable);

    @Query("SELECT p FROM PostType p "
            + "WHERE p.id NOT IN(SELECT postType.id FROM Menu)")
    List<PostType> findAllByNonAcceuiAndNonSelected();

}
