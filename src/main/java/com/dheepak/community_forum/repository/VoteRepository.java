package com.dheepak.community_forum.repository;

import com.dheepak.community_forum.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository <Vote, Long>
{

}
