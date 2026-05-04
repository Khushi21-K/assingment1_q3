package com.example.postsapi.repository;

import com.example.postsapi.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    /**
     * Returns one page of posts.
     * The Sort embedded in Pageable controls the ORDER BY clause.
     *
     * @param pageable  Contains page index, page size, and sort direction
     * @return          Page object — includes rows + total count metadata
     */
    Page<Post> findAll(Pageable pageable);
}
