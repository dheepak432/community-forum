package com.dheepak.community_forum.repository;

import com.dheepak.community_forum.entity.CommunityMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommunityMemberRepository extends JpaRepository<CommunityMember, Long>
{

}
