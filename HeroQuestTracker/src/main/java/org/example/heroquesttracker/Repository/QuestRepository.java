package org.example.heroquesttracker.Repository;

import org.example.heroquesttracker.model.Quest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestRepository extends JpaRepository<Quest, Long> {}
