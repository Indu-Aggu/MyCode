package org.example.Exports.Repository;

import org.example.Exports.Entity.ExpoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpoRepository extends JpaRepository<ExpoEntity,Integer> {
}
