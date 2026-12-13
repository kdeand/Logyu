package org.dean.heapeck.repositories;

import org.dean.heapeck.entities.Entry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryRepository extends JpaRepository<Entry, Long> {
    long countByProject_Id(Long projectId);
}
