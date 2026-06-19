package com.dheepak.community_forum.repository;

import com.dheepak.community_forum.entity.Community;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommunityRepository extends JpaRepository <Community, Long>
{

}
