package com.dheepak.community_forum.repository;

import com.dheepak.community_forum.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PostRepository extends JpaRepository<Post, Long>
{

}
