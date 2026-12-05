package com.github.computerhuis.huishub.cdm.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.computerhuis.huishub.cdm.model.ProofOfIssue;

public interface ProofOfIssueRepository extends JpaRepository<ProofOfIssue, Long> {
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html

    List<ProofOfIssue> findByRecipientIdInOrderByIssueDateDesc(Collection<Long> recipientIds);
}
